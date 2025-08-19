package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BR5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BR5 implements IRouteListener {
    public static C1BR5 b;
    public final IHomePageRouteService a;

    public C1BR5(IHomePageRouteService homePageRouteService) {
        Intrinsics.checkNotNullParameter(homePageRouteService, "homePageRouteService");
        this.a = homePageRouteService;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onSuccess(final String tabId, IRouteListener.SuccessType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == IRouteListener.SuccessType.TAB_ID) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BR4
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:46:0x00b8  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r12 = this;
                        X.1BR5 r2 = r12.a
                        java.lang.String r4 = r2
                        com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = r2.a
                        r3 = 0
                        r0.LJI(r3)
                        com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = r2.a
                        X.13u2 r1 = r0.LIZLLL()
                        boolean r0 = r1 instanceof X.C1BTK
                        if (r0 == 0) goto Lb0
                        X.1BTA r0 = X.C1BTA.LIZIZ
                        java.lang.String r1 = r0.LJIJJLI(r4)
                        if (r1 == 0) goto Lb8
                    L1c:
                        int r0 = r1.length()
                        if (r0 == 0) goto Lb8
                        X.1BT3 r0 = X.C1BT2.LIZ
                        java.lang.String r0 = "land_by_route_ability"
                        X.C1BT2.LIZ(r0, r4, r1, r3)
                    L29:
                        X.13sn r4 = X.C2208701BPt.LIZ(r4)
                        if (r4 == 0) goto Lad
                        int r1 = r4.LIZIZ
                        if (r1 < 0) goto L37
                        r0 = 22
                        if (r1 != r0) goto L41
                    L37:
                        com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = r2.a
                        X.13u2 r0 = r0.LIZLLL()
                        boolean r0 = r0 instanceof X.C1BTK
                        if (r0 == 0) goto Lad
                    L41:
                        com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
                        X.1BS2 r0 = r0.getIMFViewPagerAbility()
                        if (r0 == 0) goto Lae
                        int r7 = r0.getCount()
                        int r0 = r0.U30()
                        int r7 = r7 - r0
                    L52:
                        java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
                        r11.<init>()
                        com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = r2.a
                        android.os.Bundle r0 = r0.getRouteParams()
                        java.lang.String r3 = ""
                        java.lang.String r1 = "group_id"
                        if (r0 == 0) goto L69
                        java.lang.String r0 = r0.getString(r1)
                        if (r0 != 0) goto L6a
                    L69:
                        r0 = r3
                    L6a:
                        r11.put(r1, r0)
                        com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = r2.a
                        android.os.Bundle r0 = r0.getRouteParams()
                        java.lang.String r1 = "author_id"
                        if (r0 == 0) goto L7e
                        java.lang.String r0 = r0.getString(r1)
                        if (r0 == 0) goto L7e
                        r3 = r0
                    L7e:
                        r11.put(r1, r3)
                        java.lang.String r5 = "landing"
                        r6 = 0
                        java.lang.String r8 = r4.LIZ
                        com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = r2.a
                        android.os.Bundle r1 = r0.getRouteParams()
                        java.lang.String r10 = "landing"
                        if (r1 == 0) goto L98
                        java.lang.String r0 = "enter_from"
                        java.lang.String r9 = r1.getString(r0)
                        if (r9 != 0) goto L99
                    L98:
                        r9 = r10
                    L99:
                        com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService r0 = r2.a
                        android.os.Bundle r1 = r0.getRouteParams()
                        if (r1 == 0) goto Laa
                        java.lang.String r0 = "enter_method"
                        java.lang.String r0 = r1.getString(r0)
                        if (r0 == 0) goto Laa
                        r10 = r0
                    Laa:
                        X.C2208721BPv.LJ(r5, r6, r7, r8, r9, r10, r11)
                    Lad:
                        return
                    Lae:
                        r7 = -1
                        goto L52
                    Lb0:
                        boolean r0 = r1 instanceof X.C1BTI
                        if (r0 == 0) goto Lb8
                        java.lang.String r1 = "root"
                        goto L1c
                    Lb8:
                        X.1BT3 r0 = X.C1BT2.LIZ
                        X.1BT3 r0 = X.C1BT2.LIZ
                        r0.LJI()
                        goto L29
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1BR4.run():void");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void Lx(Bundle bundle, String str, String str2) {
        C1013620cNJ.LIZ(str, str2, bundle);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a.LJI(false);
        C1BT3 c1bt3 = C1BT2.LIZ;
        C1BT2.LIZ.LJI();
    }
}
