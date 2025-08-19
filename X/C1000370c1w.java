package X;

import android.app.Activity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000370c1w extends AbstractC999110bzu {
    public static final C1000370c1w LIZLLL = new C1000370c1w();
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;

    @Override // X.InterfaceC787540Uo9
    public final int getLevel() {
        return 101;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    @Override // X.AbstractC999110bzu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r7) {
        /*
            r6 = this;
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int[] r1 = X.C0GAD.LIZ
            int r0 = r7.ordinal()
            r1 = r1[r0]
            r3 = 1
            if (r1 == r3) goto L1c
            r0 = 2
            if (r1 == r0) goto L19
            boolean r0 = X.C1000370c1w.LJ
        L15:
            r2 = 0
            if (r0 == 0) goto L1f
            return r2
        L19:
            boolean r0 = X.C1000370c1w.LJFF
            goto L15
        L1c:
            boolean r0 = X.C1000370c1w.LJI
            goto L15
        L1f:
            com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct r0 = X.C989900bl3.LJIIIZ(r7)
            r1 = 0
            if (r0 == 0) goto L2d
            com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct r0 = r0.getHalfScreen()
            if (r0 == 0) goto L2d
            return r2
        L2d:
            boolean r0 = X.C213000lB.LIZ
            if (r0 != 0) goto L32
            return r2
        L32:
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility> r0 = com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility.LJIILL
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility r5 = X.C980010bV6.LIZ(r7, r2, r1)
            if (r5 == 0) goto L49
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType r4 = com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType.NORMAL
            java.lang.String r1 = "dialog"
            java.lang.String r0 = "location_dialog"
            X.0Ue5 r0 = r5.LIZIZ(r4, r1, r0)
            boolean r0 = r0.LIZ
            if (r0 != 0) goto L49
            return r2
        L49:
            boolean r0 = X.C989930bl6.LIZJ()
            if (r0 != 0) goto L54
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            r0.isLocationPermissionsGranted()
        L54:
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C990220blZ.LIZJ
            boolean r0 = r0.get()
            if (r0 == 0) goto L6a
            X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager> r0 = com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager.LJJLIIIJJI
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager r0 = X.C973550bKg.LIZIZ(r0)
            if (r0 == 0) goto L87
            boolean r0 = r0.LJJIL
            if (r0 != r3) goto L87
        L6a:
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            boolean r0 = r0.isLocationPermissionsGranted()
        L70:
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            boolean r0 = r0.isLocationServiceEnabled()
            if (r0 != 0) goto Lb6
            com.ss.android.ugc.aweme.poi.service.IPoiService r0 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            if (r0 == 0) goto Lb6
            boolean r0 = r0.LJJLL()
            if (r0 != r3) goto Lb6
            return r3
        L87:
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C990220blZ.LIZIZ
            boolean r0 = r0.get()
            goto L70
        L8e:
            com.ss.android.ugc.aweme.poi.service.IPoiService r0 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            h2 r0 = r0.LJLJLLL()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            if (r7 == r0) goto La4
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.PAGE_GROUP_BUY
            if (r7 != r0) goto Lb3
        La4:
            com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle r1 = com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle.BOTTOM_BAR
        La6:
            com.ss.android.ugc.aweme.poi.service.IPoiService r0 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            if (r0 == 0) goto Lb6
            boolean r0 = r0.LL(r1)
            if (r0 != r3) goto Lb6
            return r3
        Lb3:
            com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle r1 = com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle.MIDDLE
            goto La6
        Lb6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1000370c1w.LIZLLL(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):boolean");
    }

    @Override // X.InterfaceC787540Uo9
    public final void LIZ(final Activity activity, final NearbyPageType pageType, final Function0<Unit> dismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        if (activity.isFinishing()) {
            return;
        }
        LIZJ(pageType, true);
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null) {
            TokenCert tokenCert = C1000390c1y.LIZ;
            String strLJIIJ = C979750bUg.LJIIJ(pageType);
            LIZLLL.getClass();
            iPoiServiceLLJJJJLIIL.LJJJJL(activity, tokenCert, strLJIIJ, new C15LU() { // from class: X.0c1x
                public C0L19 a;

                @Override // X.C15LU
                public final void onPermissionGranted() {
                    dismissListener.invoke();
                    C1000370c1w c1000370c1w = C1000370c1w.LIZLLL;
                    NearbyPageType nearbyPageType = pageType;
                    c1000370c1w.getClass();
                    SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(C1000400c1z.LIZLLL, null);
                    C994460bsP c994460bsP = new C994460bsP(false, null, null, 63);
                    Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
                    c994460bsP.LIZJ = nearbyPageType;
                    C1009660cGv.LIZ(c994460bsP);
                    C0L19 c0l19 = this.a;
                    if (c0l19 != null) {
                        this.a = null;
                        c0l19.LIZJ();
                    }
                    c1000370c1w.LIZJ(pageType, false);
                }

                @Override // X.C15LU
                public final void LIZ(int i, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    dismissListener.invoke();
                    C0L19 c0l19 = this.a;
                    if (c0l19 != null) {
                        this.a = null;
                        c0l19.LIZJ();
                    }
                    C1000370c1w.LIZLLL.LIZJ(pageType, false);
                    C972830bJW<CommonResourceAbility> c972830bJW = CommonResourceAbility.LJIILL;
                    CommonResourceAbility commonResourceAbilityLIZ = C980010bV6.LIZ(pageType, false, null);
                    if (commonResourceAbilityLIZ != null) {
                        commonResourceAbilityLIZ.LJI();
                    }
                }

                @Override // X.C15LU
                public void onPermissionEvent(int i, String eventDesc) {
                    C0L19 c0l19;
                    Intrinsics.checkNotNullParameter(eventDesc, "eventDesc");
                    if (i != 1) {
                        if ((i != 2 && i != 3) || (c0l19 = this.a) == null) {
                            return;
                        }
                        this.a = null;
                        c0l19.LIZJ();
                        return;
                    }
                    if (SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
                        return;
                    }
                    Keva repo = Keva.getRepo("poi_repo");
                    if (repo != null && repo.getBoolean("has_request_permission", false) && !C1006130cBE.LIZJ(activity)) {
                        return;
                    }
                    Keva repo2 = Keva.getRepo("poi_repo");
                    if (repo2 != null) {
                        repo2.storeBoolean("has_request_permission", true);
                    }
                    C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
                    this.a = c0l19CreateRequestPermissionPopup;
                    c0l19CreateRequestPermissionPopup.LJIIJ();
                }
            }, null, Boolean.FALSE);
            int i = C0GAD.LIZ[pageType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    LJ = true;
                } else {
                    LJFF = true;
                }
            } else {
                LJI = true;
            }
            C1009660cGv.LIZ(new C1000420c21());
            TerminalMonitor.monitorStatusRate("location_permission_alert_show", 1, null);
        }
    }

    @Override // X.InterfaceC787540Uo9
    public final boolean LIZIZ(Activity activity, NearbyPageType pageType, String from) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        new Object() { // from class: X.0c20
        }.getClass();
        if (!ABManager.getInstance().getBooleanValue(true, "need_fix_nearby_tab_location_dialog_bug", 31744, true) ? Intrinsics.areEqual(from, "from_set_user_visible_hint") || Intrinsics.areEqual(from, "from_cold_boot") : (this.LIZ || !Intrinsics.areEqual(from, "from_set_user_visible_hint")) && !Intrinsics.areEqual(from, "from_cold_boot") && !Intrinsics.areEqual(from, "from_landing_guide_dialog") && (!this.LIZIZ || !Intrinsics.areEqual(from, "from_on_resume"))) {
            return false;
        }
        return LIZLLL(pageType);
    }
}
