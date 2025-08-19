package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.multianchor.constants.GravityDef;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17B5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B5 {
    public static final int LIZ(GravityDef gravityDef) {
        Intrinsics.checkNotNullParameter(gravityDef, "gravityDef");
        switch (C17BZ.LIZ[gravityDef.ordinal()]) {
            case 1:
                return 48;
            case 2:
                return 80;
            case 3:
                return 1;
            case 4:
                return 3;
            case 5:
                return 5;
            case 6:
                return 51;
            case 7:
                return 0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final void LIZIZ(View view, C21030117Bg layoutData) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            if (layoutParams.width == layoutData.LIZ && layoutParams.height == layoutData.LIZIZ && layoutParams.leftMargin == layoutData.LIZLLL && layoutParams.rightMargin == layoutData.LJ && layoutParams.topMargin == layoutData.LIZJ && layoutParams.gravity == LIZ(layoutData.LJFF)) {
                return;
            }
            layoutParams.width = layoutData.LIZ;
            layoutParams.height = layoutData.LIZIZ;
            layoutParams.leftMargin = layoutData.LIZLLL;
            layoutParams.rightMargin = layoutData.LJ;
            layoutParams.topMargin = layoutData.LIZJ;
            layoutParams.gravity = LIZ(layoutData.LJFF);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
