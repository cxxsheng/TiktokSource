package X;

import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.homepage.tab.ab.TabShowPercentOptimize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVY implements InterfaceC2210571BWy {
    public final /* synthetic */ C2210071BVa LIZ;

    public C1BVY(C2210071BVa c2210071BVa) {
        this.LIZ = c2210071BVa;
    }

    @Override // X.InterfaceC2210571BWy
    public final int LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BV7 c1bv7 = this.LIZ.LJI;
        if (c1bv7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topViewManager");
            c1bv7 = null;
        }
        TextView textViewLJJLIIIJLJLI = c1bv7.LJJLIIIJLJLI(tabId);
        if (textViewLJJLIIIJLJLI == null) {
            return -1;
        }
        C2210071BVa c2210071BVa = this.LIZ;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(textViewLJJLIIIJLJLI, iArr);
        int[] iArr2 = new int[2];
        if (this.LIZ.LJIIZILJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ.LJIIL(), iArr2);
        }
        if ((iArr[0] + textViewLJJLIIIJLJLI.getWidth()) - textViewLJJLIIIJLJLI.getPaddingRight() > iArr2[0] + this.LIZ.LJIIL().getWidth()) {
            return -1;
        }
        return ScreenUtils.getScreenWidth(c2210071BVa.LJIIL().getContext()) - (iArr[0] + (textViewLJJLIIIJLJLI.getWidth() / 2));
    }

    @Override // X.InterfaceC2210571BWy
    public final int LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BV7 c1bv7 = this.LIZ.LJI;
        if (c1bv7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topViewManager");
            c1bv7 = null;
        }
        TextView textViewLJJLIIIJLJLI = c1bv7.LJJLIIIJLJLI(tabId);
        if (textViewLJJLIIIJLJLI == null) {
            return -1;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(textViewLJJLIIIJLJLI, iArr);
        int[] iArr2 = new int[2];
        if (this.LIZ.LJIIZILJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ.LJIIL(), iArr2);
        }
        if (iArr[0] + textViewLJJLIIIJLJLI.getPaddingLeft() < iArr2[0]) {
            return -1;
        }
        return iArr[0] + (textViewLJJLIIIJLJLI.getWidth() / 2);
    }

    @Override // X.InterfaceC2210571BWy
    public final boolean LIZJ(String tabId) {
        C1BWK c1bwk;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2210071BVa c2210071BVa = this.LIZ;
        c2210071BVa.getClass();
        C1BV7 c1bv7 = null;
        if (((Boolean) TabShowPercentOptimize.LIZ.getValue()).booleanValue() && (c1bwk = c2210071BVa.LJIIJ) != null && (boolValueOf = Boolean.valueOf(c1bwk.LIZ(tabId))) != null) {
            return boolValueOf.booleanValue();
        }
        C2210071BVa c2210071BVa2 = this.LIZ;
        C1BV7 c1bv72 = c2210071BVa2.LJI;
        if (c1bv72 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topViewManager");
        } else {
            c1bv7 = c1bv72;
        }
        TextView textViewLJJLIIIJLJLI = c1bv7.LJJLIIIJLJLI(tabId);
        if (textViewLJJLIIIJLJLI != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(textViewLJJLIIIJLJLI, iArr);
            int[] iArr2 = new int[2];
            if (c2210071BVa2.LIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c2210071BVa2.LJIIL(), iArr2);
                if (iArr[0] + (textViewLJJLIIIJLJLI.getWidth() / 2) >= iArr2[0] && iArr[0] + (textViewLJJLIIIJLJLI.getWidth() / 2) <= iArr2[0] + c2210071BVa2.LJIIL().getWidth()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
