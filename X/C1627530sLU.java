package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627530sLU {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public InterfaceC1047703wW LIZJ;

    public final boolean LIZIZ() {
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        ViewGroup viewGroupLJIILLIIL;
        ViewGroup viewGroupLJIILLIIL2;
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewGroup, LIZIZ());
        }
        InterfaceC1047703wW interfaceC1047703wW = this.LIZJ;
        if (interfaceC1047703wW != null) {
            int childCount = this.LIZ.getChildCount() + (LIZIZ() ? 1 : 0);
            int[] iArr = {0, 0};
            if (LiveInfraSettingKeys.LIVE_DISABLE_ENHANCED_SHORT_TOUCH.getValue().booleanValue() || (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(this.LIZ)) == null || (viewGroupLJIILLIIL2 = UtilityKotlinExtentionsKt.LJIILLIIL(viewGroupLJIILLIIL)) == null) {
                viewGroupLJIILLIIL2 = this.LIZ;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewGroupLJIILLIIL2, iArr);
            int iLJIIL = UtilityKotlinExtentionsKt.LJIIL(iArr[0]);
            int iLJIIL2 = UtilityKotlinExtentionsKt.LJIIL(iArr[1]);
            interfaceC1047703wW.LIZ(childCount, new Rect(iLJIIL, iLJIIL2, UtilityKotlinExtentionsKt.LJIIL(viewGroupLJIILLIIL2.getWidth()) + iLJIIL, UtilityKotlinExtentionsKt.LJIIL(viewGroupLJIILLIIL2.getHeight()) + iLJIIL2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r3) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Object r1 = r3.getTag()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L39
            boolean r0 = r2.LIZIZ()
            if (r0 == 0) goto L26
            android.view.ViewGroup r1 = r2.LIZIZ
            if (r1 == 0) goto L37
            r0 = 0
            android.view.View r0 = r1.getChildAt(r0)
        L20:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L33
        L26:
            android.view.ViewGroup r0 = r2.LIZIZ
            if (r0 == 0) goto L33
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.removeFromParent(r3)
            r0.addView(r3)
        L33:
            r2.LIZJ()
            return
        L37:
            r0 = 0
            goto L20
        L39:
            android.view.ViewGroup r0 = r2.LIZ
            r0.addView(r3)
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1627530sLU.LIZ(android.view.View):void");
    }

    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(view.getTag(), Boolean.TRUE)) {
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, view);
        }
        LIZJ();
    }

    public C1627530sLU(ViewGroup defaultLayout, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(defaultLayout, "defaultLayout");
        this.LIZ = defaultLayout;
        this.LIZIZ = viewGroup;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }
}
