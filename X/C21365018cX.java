package X;

import android.graphics.PointF;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21365018cX implements InterfaceC21372218dh {
    public final InterfaceC21363318cG a;
    public final AbstractC21360818br b;
    public final int c;

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        HashMap<String, Object> map = new HashMap<>();
        map.put("trigger_method", "slide_up");
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("refer", "slide");
        if (slideOverInfo.LIZ) {
            SlideStrategyType slideStrategyType = slideOverInfo.LJFF;
            if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_NORMAL) {
                map.put("line_segment_distance", Float.valueOf(slideOverInfo.LJI));
            } else if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_TRACK) {
                map.put("slide_distance", Float.valueOf(slideOverInfo.LJI));
            }
            this.b.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map2, map, 0);
        } else {
            this.b.LJFF(new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map2, map);
        }
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
        int i = (int) (slideOverInfo.LIZLLL - slideOverInfo.LIZIZ);
        int i2 = (int) (slideOverInfo.LJ - slideOverInfo.LIZJ);
        boolean z = slideOverInfo.LIZ;
        int i3 = this.c;
        splashMonitorEventManagerLIZ.getClass();
        SplashMonitorEventManager.LJFF(i, i2, i3, z);
    }

    public C21365018cX(InterfaceC21363318cG slideStrategy, AbstractC21360818br mEventCallBack) {
        Intrinsics.checkNotNullParameter(slideStrategy, "slideStrategy");
        Intrinsics.checkNotNullParameter(mEventCallBack, "mEventCallBack");
        this.a = slideStrategy;
        this.b = mEventCallBack;
        slideStrategy.LJ(this);
        this.c = -1;
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("trigger_method", "slide_up");
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("refer", "slide");
        this.b.LJI(null, new PointF(f, f2), map2, map, 0);
    }
}
