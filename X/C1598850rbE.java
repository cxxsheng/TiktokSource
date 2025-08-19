package X;

import X.C1598850rbE;
import X.C1598860rbF;
import Y.AConsumerS119S0100000_32;
import android.graphics.Bitmap;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitedSizeHashMap;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598850rbE extends AbstractC1599010rbU<C1598860rbF> {
    public final Deque<C1598860rbF> LIZJ;
    public final LinkedHashMap<String, C1598860rbF> LIZLLL;
    public final Observable<Long> LJ;
    public Disposable LJFF;
    public final LimitedSizeHashMap<String, Disposable> LJI;

    @Override // X.AbstractC1599010rbU
    public final Queue<C1598860rbF> LJII() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rbF, java.lang.Object] */
    @Override // X.AbstractC1599010rbU
    public final C1598860rbF LJIIIZ() {
        return ((LinkedList) this.LIZJ).pollFirst();
    }

    public final void LJIIJJI(C1598860rbF c1598860rbF) {
        if (((LinkedList) this.LIZJ).size() >= 100) {
            ((LinkedList) this.LIZJ).removeFirst();
        }
        ((LinkedList) this.LIZJ).add(c1598860rbF);
        LJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598850rbE(C1598430raY danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = new LinkedList();
        this.LIZLLL = new LinkedHashMap<>();
        this.LJ = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
        this.LJI = new LimitedSizeHashMap<>(100);
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(C1598860rbF c1598860rbF) {
        Disposable disposableRemove;
        String str;
        C1598860rbF danmaku = c1598860rbF;
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (danmaku.LIZIZ) {
            Disposable disposable = this.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            if ((!this.LIZLLL.isEmpty()) && !this.LIZLLL.containsKey(danmaku.LIZ)) {
                for (String str2 : this.LIZLLL.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("self take 1: ");
                    C1598860rbF c1598860rbF2 = this.LIZLLL.get(str2);
                    if (c1598860rbF2 != null) {
                        str = c1598860rbF2.LJIIJ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    Logger.d("GiftDanmakuShooter", StringBuilderCache.release(sb));
                    LJIIJJI(this.LIZLLL.get(str2));
                }
                this.LIZLLL.clear();
            }
            if (danmaku.LJII) {
                LJIIJJI(danmaku);
                return;
            } else {
                this.LIZLLL.put(danmaku.LIZ, danmaku);
                this.LJFF = this.LJ.subscribe(new AConsumerS119S0100000_32((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.barrage.utils.shoot.GiftDanmakuShooter$sendSelfGiftDanmaku$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                        String str3;
                        for (String str4 : this.this$0.LIZLLL.keySet()) {
                            Intrinsics.checkNotNullExpressionValue(str4, "next(...)");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("self take 2: ");
                            C1598860rbF c1598860rbF3 = this.this$0.LIZLLL.get(str4);
                            if (c1598860rbF3 != null) {
                                str3 = c1598860rbF3.LJIIJ;
                            } else {
                                str3 = null;
                            }
                            sb2.append(str3);
                            Logger.d("GiftDanmakuShooter", StringBuilderCache.release(sb2));
                            C1598850rbE c1598850rbE = this.this$0;
                            c1598850rbE.LJIIJJI(c1598850rbE.LIZLLL.get(str4));
                        }
                        this.this$0.LIZLLL.clear();
                        return Unit.INSTANCE;
                    }
                }, 271));
                return;
            }
        }
        if (danmaku.LJII) {
            LJIIJJI(danmaku);
            return;
        }
        if (this.LJI.containsKey(danmaku.LIZ) && (disposableRemove = this.LJI.remove(danmaku.LIZ)) != null) {
            disposableRemove.dispose();
        }
        this.LJI.put(danmaku.LIZ, Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, danmaku, 151), 271)));
    }

    @Override // X.AbstractC1599010rbU
    public final void LIZIZ(C1598860rbF c1598860rbF, final InterfaceC1598320raN<C1598860rbF> notifier) {
        final C1598860rbF data = c1598860rbF;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        if (data.LIZJ == null) {
            notifier.LIZ(data);
        } else {
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(data.LIZJ, new InterfaceC915670ZpK() { // from class: X.0rbD
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    Bitmap bitmapLIZJ;
                    if (bitmap != null && !bitmap.isRecycled() && (bitmapLIZJ = BitmapTranslateUtils.LIZJ(bitmap)) != null && !bitmapLIZJ.isRecycled()) {
                        C1598860rbF c1598860rbF2 = data;
                        c1598860rbF2.LJIIIIZZ = bitmapLIZJ;
                        notifier.LIZ(c1598860rbF2);
                    }
                }
            });
        }
    }
}
