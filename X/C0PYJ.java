package X;

import Y.AConsumerS102S0100000_15;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvListenerLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvSingAndListenerLyricViewV2;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PYJ implements Observer<C0PYK> {
    public final C0PYO a;
    public final Function1<Long, Unit> b;
    public final C0PYI c;
    public final KtvListenerLyricPresenter d;
    public final View e;
    public final CompositeDisposable f;
    public boolean g;
    public boolean h;

    public final void LIZIZ() {
        AFLambdaS369S0000000_15.get$arr$(194).invoke(this.a.getDisplayConfig());
        this.a.onConfigComplete();
        this.h = true;
    }

    public final Function1<LyricsDisplayConfig, Unit> LIZ() {
        AFLambdaS369S0000000_15 aFLambdaS369S0000000_15;
        C0PYO c0pyo;
        LyricsDisplayConfig displayConfig;
        if (this.g) {
            this.c.getClass();
            aFLambdaS369S0000000_15 = AFLambdaS369S0000000_15.get$arr$(199);
        } else {
            this.d.getClass();
            aFLambdaS369S0000000_15 = AFLambdaS369S0000000_15.get$arr$(188);
        }
        KeyEvent.Callback callback = this.e;
        if ((callback instanceof C0PYO) && (c0pyo = (C0PYO) callback) != null && (displayConfig = c0pyo.getDisplayConfig()) != null) {
            aFLambdaS369S0000000_15.invoke(displayConfig);
            ((C0PYO) this.e).onConfigComplete();
        }
        return aFLambdaS369S0000000_15;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C0PYK c0pyk = (C0PYK) obj;
        if (c0pyk != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLyricsChange current Is Singer:");
            sb.append(this.g);
            sb.append("， songid：");
            sb.append(c0pyk.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C269880Ab9.LIZIZ());
            sb2.append("-lyric");
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", invoke class :");
            sb3.append(C0PYJ.class.getSimpleName());
            ALogger.i(strRelease2, StringBuilderCache.release(sb3));
            if (this.g) {
                this.c.LIZ(c0pyk);
            } else {
                this.d.LIZ(c0pyk);
            }
        }
    }

    public C0PYJ(KtvSingAndListenerLyricViewV2 lyricView, Function1 function1) {
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
        this.a = lyricView;
        this.b = function1;
        C0PYI c0pyi = new C0PYI(lyricView);
        this.c = c0pyi;
        KtvListenerLyricPresenter ktvListenerLyricPresenter = new KtvListenerLyricPresenter(lyricView, function1);
        this.d = ktvListenerLyricPresenter;
        Intrinsics.checkNotNull(lyricView, "null cannot be cast to non-null type android.view.View");
        this.e = lyricView;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        KtvContext.L1.getClass();
        C0PWP.LJI().R.observeForever(this);
        Disposable disposableKl1 = C0PWP.LJI().Kl1(null, false, new AConsumerS102S0100000_15(this, 198));
        if (disposableKl1 != null) {
            RxUtilKt.LIZIZ(disposableKl1, compositeDisposable);
        }
        c0pyi.a = lyricView;
        ktvListenerLyricPresenter.a = lyricView;
        LIZ();
    }
}
