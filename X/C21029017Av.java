package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21029017Av {
    public final C21031517Bu LIZ;
    public final C21028417Ap LIZIZ;
    public final boolean LIZJ;
    public final C17BN LIZLLL;
    public C171D LJ;
    public C21030217Bh LJFF;
    public C21030217Bh LJI;
    public final C21031617Bv LJII;
    public C1758400vkZ LJIIIIZZ;

    public final C1758400vkZ LIZIZ() {
        FrameLayout frameLayout = this.LIZ.LIZIZ;
        boolean z = true;
        boolean z2 = !OrientationUtils.LJIIL();
        int width = frameLayout.getWidth();
        int height = frameLayout.getHeight();
        if (height <= width) {
            z = false;
        }
        if (z2 != z) {
            width = height;
            height = width;
        }
        return new C1758400vkZ(z2, width, height);
    }

    public final C1758400vkZ LIZ() throws Resources.NotFoundException {
        int iLIZ;
        Context context = this.LIZ.LIZ;
        boolean z = true;
        boolean z2 = !OrientationUtils.LJIIL();
        int iLJJI = C1621630sBy.LJJI();
        if (C17CL.LIZ() == DeviceType.NORMAL_MOBILE) {
            AnonymousClass1703 anonymousClass1703 = AnonymousClass1703.LIZ;
            anonymousClass1703.getClass();
            if (((Boolean) AnonymousClass1703.LJIILJJIL.getValue(anonymousClass1703, AnonymousClass1703.LIZIZ[12])).booleanValue()) {
                iLIZ = C1621630sBy.LJIL();
            } else {
                int iLJJII = C1621630sBy.LJJII();
                Intrinsics.checkNotNullParameter(context, "context");
                iLIZ = C17FL.LIZ(context, z2, iLJJII);
            }
        } else {
            iLIZ = C17CM.LIZ(context, z2, false);
        }
        if (iLIZ <= iLJJI) {
            z = false;
        }
        if (z2 != z) {
            iLJJI = iLIZ;
            iLIZ = iLJJI;
        }
        return new C1758400vkZ(z2, iLJJI, iLIZ);
    }

    public static void LIZLLL(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            if (!LIZJ(view.getLayoutParams(), layoutParams2)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            }
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
            if (!LIZJ(view.getLayoutParams(), layoutParams3)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
            }
        }
    }

    public static boolean LIZJ(ViewGroup.LayoutParams layoutParams, ViewGroup.LayoutParams layoutParams2) {
        if (layoutParams == null) {
            return false;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (marginLayoutParams.width != marginLayoutParams2.width || marginLayoutParams.height != marginLayoutParams2.height || marginLayoutParams.leftMargin != marginLayoutParams2.leftMargin || marginLayoutParams.rightMargin != marginLayoutParams2.rightMargin || marginLayoutParams.topMargin != marginLayoutParams2.topMargin || marginLayoutParams.bottomMargin != marginLayoutParams2.bottomMargin) {
                return false;
            }
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 instanceof FrameLayout.LayoutParams)) {
            if (((FrameLayout.LayoutParams) layoutParams).gravity != ((FrameLayout.LayoutParams) layoutParams2).gravity) {
                return false;
            }
            return true;
        }
        if (!(layoutParams instanceof RelativeLayout.LayoutParams) || !(layoutParams2 instanceof RelativeLayout.LayoutParams) || ((RelativeLayout.LayoutParams) layoutParams).alignWithParent != ((RelativeLayout.LayoutParams) layoutParams2).alignWithParent) {
            return false;
        }
        return true;
    }

    public C21029017Av(C21031517Bu scope, C21028417Ap feedView, boolean z, InterfaceC21036817Dv interfaceC21036817Dv) throws Resources.NotFoundException {
        C1758400vkZ c1758400vkZLIZIZ;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(feedView, "feedView");
        this.LIZ = scope;
        this.LIZIZ = feedView;
        this.LIZJ = z;
        this.LIZLLL = new C17BN();
        this.LJII = new C21031617Bv(null, C20982016wx.LJFF(new C21031317Bs(AnonymousClass1702.LIZ.LIZ().getDynamicOffset(), 0)));
        if (!z) {
            c1758400vkZLIZIZ = LIZ();
        } else {
            c1758400vkZLIZIZ = LIZIZ();
        }
        this.LJIIIIZZ = c1758400vkZLIZIZ;
    }
}
