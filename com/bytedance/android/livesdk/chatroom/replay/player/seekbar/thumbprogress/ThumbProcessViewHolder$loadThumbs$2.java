package com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress;

import X.C1830306zS;
import X.RunnableC1830706zW;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ThumbProcessViewHolder$loadThumbs$2 implements Observer<C1830306zS> {
    public Disposable a;
    public Disposable b;
    public final /* synthetic */ ThumbProcessViewHolder c;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public ThumbProcessViewHolder$loadThumbs$2(ThumbProcessViewHolder thumbProcessViewHolder) {
        this.c = thumbProcessViewHolder;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.c.LJJ--;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(e.getMessage());
        sb.append("now runningCount:");
        sb.append(this.c.LJJ);
        ALogger.e("ThumbProcessViewHolder", StringBuilderCache.release(sb));
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.a = d;
        this.b = Observable.timer(2000L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, this.c, 48), 185));
    }

    @Override // io.reactivex.Observer
    public final void onNext(C1830306zS c1830306zS) {
        C1830306zS it = c1830306zS;
        Intrinsics.checkNotNullParameter(it, "it");
        this.c.LJJ--;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ONNext,now runningCount:");
        sb.append(this.c.LJJ);
        ALogger.d("ThumbProcessViewHolder", StringBuilderCache.release(sb));
        int i = it.LIZ;
        if (i != 1000) {
            if (i == 1001) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadThumbs:receive Loading for index:[");
                sb2.append(it.LIZJ);
                sb2.append(']');
                ALogger.d("ThumbProcessViewHolder", StringBuilderCache.release(sb2));
                View view = (View) this.c.LJIIIZ.getValue();
                if (view == null || view.getVisibility() != 0) {
                    ThumbProcessViewHolder thumbProcessViewHolder = this.c;
                    View view2 = (View) thumbProcessViewHolder.LJIIIZ.getValue();
                    if (view2 != null) {
                        TimonTransmit.android_view_View_post(view2, new RunnableC1830706zW(thumbProcessViewHolder, true));
                    }
                }
            }
        } else if (it.LIZIZ != null) {
            ThumbProcessViewHolder thumbProcessViewHolder2 = this.c;
            View view3 = (View) thumbProcessViewHolder2.LJIIIZ.getValue();
            if (view3 != null) {
                TimonTransmit.android_view_View_post(view3, new RunnableC1830706zW(thumbProcessViewHolder2, false));
            }
            ImageView imageView = (ImageView) this.c.LJIIIIZZ.getValue();
            if (imageView != null) {
                imageView.setImageDrawable(it.LIZIZ);
            }
            this.c.LJIJ = System.currentTimeMillis();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("loadThumbs:receive success for:");
            sb3.append(this.c.LIZLLL());
            sb3.append(" index:[");
            sb3.append(it.LIZJ);
            sb3.append(",cost:");
            sb3.append(this.c.LJIJ - it.LIZLLL);
            sb3.append(']');
            ALogger.d("ThumbProcessViewHolder", StringBuilderCache.release(sb3));
            ThumbProcessViewHolder thumbProcessViewHolder3 = this.c;
            if (thumbProcessViewHolder3.LJIJJ == 0) {
                thumbProcessViewHolder3.LJIJJ = System.currentTimeMillis();
            }
        }
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }
}
