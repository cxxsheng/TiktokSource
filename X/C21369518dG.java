package X;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.core.slide.strategy.NormalSlideStrategy;
import com.ss.android.ad.splash.core.slide.strategy.TrackSlideStrategy;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18dG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21369518dG implements InterfaceC21363318cG, InterfaceC21372218dh {
    public InterfaceC21372218dh a;
    public final List<InterfaceC21363318cG> b;
    public int c;
    public boolean d;

    @Override // X.InterfaceC21363318cG
    public final void LIZIZ(Function0<? extends RectF> rectGetter) {
        Intrinsics.checkNotNullParameter(rectGetter, "rectGetter");
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            ((InterfaceC21363318cG) it.next()).LIZIZ(rectGetter);
        }
    }

    @Override // X.InterfaceC21363318cG
    public final void LIZJ(RectF clickRect) {
        Intrinsics.checkNotNullParameter(clickRect, "clickRect");
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            ((InterfaceC21363318cG) it.next()).LIZJ(clickRect);
        }
    }

    @Override // X.InterfaceC21363318cG
    public final void LJ(InterfaceC21372218dh callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.a = callBack;
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            ((InterfaceC21363318cG) it.next()).LJ(this);
        }
    }

    @Override // X.InterfaceC21363318cG
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int i = 0;
        if (ev.getAction() == 0) {
            this.d = false;
            this.c = -1;
        }
        for (Object obj : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC21363318cG interfaceC21363318cG = (InterfaceC21363318cG) obj;
            if (ev.getAction() == 1) {
                this.c = i;
            }
            interfaceC21363318cG.onTouchEvent(ev);
            i = i2;
        }
        return true;
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        if (this.d) {
            return;
        }
        if (slideOverInfo.LIZ) {
            this.d = true;
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSlideOver success: from ");
            sb.append(slideOverInfo.LJFF.getValue());
            SplashAdLogger.aLogI$default(splashAdLogger, "MixSlideStrategy", StringBuilderCache.release(sb), 0L, 4, null);
            InterfaceC21372218dh interfaceC21372218dh = this.a;
            if (interfaceC21372218dh != null) {
                interfaceC21372218dh.LIZLLL(slideOverInfo);
                return;
            }
            return;
        }
        if (this.c != this.b.size() - 1) {
            return;
        }
        SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSlideOver failed: from ");
        sb2.append(slideOverInfo.LJFF.getValue());
        SplashAdLogger.aLogI$default(splashAdLogger2, "MixSlideStrategy", StringBuilderCache.release(sb2), 0L, 4, null);
        InterfaceC21372218dh interfaceC21372218dh2 = this.a;
        if (interfaceC21372218dh2 == null) {
            return;
        }
        interfaceC21372218dh2.LIZLLL(slideOverInfo);
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
        if (this.d) {
            return;
        }
        this.d = true;
        SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "MixSlideStrategy", "onSlideClick", 0L, 4, null);
        InterfaceC21372218dh interfaceC21372218dh = this.a;
        if (interfaceC21372218dh != null) {
            interfaceC21372218dh.LIZ(f, f2);
        }
    }

    public C21369518dG(Context context, C21369718dI slideModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slideModel, "slideModel");
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC21363318cG[]{new NormalSlideStrategy(context, slideModel), new TrackSlideStrategy(context, slideModel)});
        this.c = -1;
    }
}
