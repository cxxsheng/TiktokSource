package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view;

import X.C1621630sBy;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ViewSize {
    public static final ViewSize LJ = new ViewSize(0, 0, false, false);
    public static final ViewSize LJFF = new ViewSize(60, 40, false, false);
    public static final ViewSize LJI = new ViewSize(ReportExperiment.MASK_REPORT, 40, false, false);
    public static final ViewSize LJII;
    public static final ViewSize LJIIIIZZ;
    public static final ViewSize LJIIIZ;
    public static final Lazy<ViewSize> LJIIJ;
    public static final ViewSize LJIIJJI;
    public static final int LJIIL;
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ;
    }

    public final float LIZ() {
        return C1621630sBy.LIZJ(this.LIZIZ * 1.0f);
    }

    public final float LIZIZ() {
        return C1621630sBy.LIZJ(this.LIZ * 1.0f);
    }

    static {
        ViewSize viewSize;
        if (FloatWindowSetting.LJI()) {
            viewSize = new ViewSize(116, 28, true, false);
        } else {
            viewSize = new ViewSize(118, 30, true, false);
        }
        LJII = viewSize;
        LJIIIIZZ = new ViewSize(252, 188, false, false);
        LJIIIZ = new ViewSize(272, 210, false, false);
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(104));
        LJIIJJI = new ViewSize(0, 0, true, true);
        LJIIL = 32;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ViewSize.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize");
        ViewSize viewSize = (ViewSize) obj;
        if (this.LIZ == viewSize.LIZ && this.LIZIZ == viewSize.LIZIZ) {
            return true;
        }
        return false;
    }

    public ViewSize(int i, int i2, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
