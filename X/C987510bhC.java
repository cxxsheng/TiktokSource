package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.NearbyCommonDialogContainer;
import com.ss.android.ugc.aweme.container.full.ui.NearbyFragmentTouchEventLayout;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987510bhC implements InterfaceC981130bWu {
    public final InterfaceC973680bKt LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGroup LIZJ;
    public final SmartImageView LIZLLL;
    public final ViewGroup LJ;
    public final FrameLayout LJFF;
    public final FrameLayout LJI;
    public final FeedSwipeRefreshLayout LJII;
    public final FrameLayout LJIIIIZZ;
    public final NearbyCommonDialogContainer LJIIIZ;
    public final FrameLayout LJIIJ;
    public final FrameLayout LJIIJJI;
    public boolean LJIIL;

    @Override // X.InterfaceC981130bWu
    public final ViewGroup LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC981130bWu
    public final NearbyCommonDialogContainer LIZIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC981130bWu
    public final ViewGroup LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC981130bWu
    public final FrameLayout LJI() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC981130bWu
    public final FeedSwipeRefreshLayout LJIIIIZZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC981130bWu
    public final void LJIIJ(float f) {
        ViewCompat.setZ(this.LJ, f);
    }

    @Override // X.InterfaceC981130bWu
    public final void LJII(Function0<Unit> function0) {
        NearbyFragmentTouchEventLayout nearbyFragmentTouchEventLayout;
        ViewGroup viewGroup = this.LIZJ;
        if ((viewGroup instanceof NearbyFragmentTouchEventLayout) && (nearbyFragmentTouchEventLayout = (NearbyFragmentTouchEventLayout) viewGroup) != null) {
            nearbyFragmentTouchEventLayout.setTouchCallBack(function0);
        }
    }

    @Override // X.InterfaceC981130bWu
    public final void LJFF(int i) {
        ViewGroup.LayoutParams layoutParams = this.LJI.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJI, marginLayoutParams);
    }

    @Override // X.InterfaceC981130bWu
    public final void LIZJ(InterfaceC10854046f listener) {
        NearbyFragmentTouchEventLayout nearbyFragmentTouchEventLayout;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewGroup viewGroup = this.LIZJ;
        if ((viewGroup instanceof NearbyFragmentTouchEventLayout) && (nearbyFragmentTouchEventLayout = (NearbyFragmentTouchEventLayout) viewGroup) != null && !((ArrayList) nearbyFragmentTouchEventLayout.a).contains(listener)) {
            ((ArrayList) nearbyFragmentTouchEventLayout.a).add(listener);
        }
    }

    @Override // X.InterfaceC981130bWu
    public final void LJ(InterfaceC10854046f listener) {
        NearbyFragmentTouchEventLayout nearbyFragmentTouchEventLayout;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ViewGroup viewGroup = this.LIZJ;
        if ((viewGroup instanceof NearbyFragmentTouchEventLayout) && (nearbyFragmentTouchEventLayout = (NearbyFragmentTouchEventLayout) viewGroup) != null && ((ArrayList) nearbyFragmentTouchEventLayout.a).contains(listener)) {
            ((ArrayList) nearbyFragmentTouchEventLayout.a).remove(listener);
        }
    }

    public final void LJIIJJI(View view, String resId) {
        String str;
        NearbyPageType pageType;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(resId, "resId");
        C979530bUK c979530bUK = new C979530bUK(0);
        InterfaceC973680bKt interfaceC973680bKt = this.LIZ;
        if (interfaceC973680bKt != null && (pageType = interfaceC973680bKt.getPageType()) != null) {
            boolean z = NearbyEnterStatusHelper.LIZLLL;
            NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(pageType);
            String strLIZ = null;
            if (nearbyEnterStatusHelperLIZ != null) {
                strLIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
            }
            String str2 = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            c979530bUK.LIZIZ("enter_from", strLIZ, NearbyMonitorParameterType.METRIC);
            NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(pageType);
            if (nearbyEnterStatusHelperLIZ2 != null && (strLIZIZ = nearbyEnterStatusHelperLIZ2.LIZ().LIZIZ()) != null) {
                str2 = strLIZIZ;
            }
            c979530bUK.LIZIZ("enter_method", str2, NearbyMonitorParameterType.METRIC);
            c979530bUK.LIZIZ("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType), NearbyMonitorParameterType.METRIC);
        }
        c979530bUK.LIZIZ("type", "view_preload", NearbyMonitorParameterType.METRIC);
        if (view != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c979530bUK.LIZIZ("result", str, NearbyMonitorParameterType.METRIC);
        c979530bUK.LIZIZ("res_id", resId, NearbyMonitorParameterType.METRIC);
        c979530bUK.report();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C987510bhC(android.content.Context r11, android.view.ViewGroup r12, X.C981140bWv r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C987510bhC.<init>(android.content.Context, android.view.ViewGroup, X.0bWv):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0190  */
    @Override // X.InterfaceC981130bWu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C987510bhC.LJIIIZ(int, boolean, boolean):void");
    }
}
