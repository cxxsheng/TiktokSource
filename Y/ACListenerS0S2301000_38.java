package Y;

import X.C19294010Tn;
import android.view.View;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class ACListenerS0S2301000_38 implements View.OnClickListener {
    public final int $t;
    public int i5;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$3(Y.ACListenerS0S2301000_38 r7, android.view.View r8) {
        /*
            java.lang.Object r3 = r7.l2
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r3 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r3
            java.lang.Object r1 = r7.l3
            X.10Tt r1 = (X.InterfaceC19294610Tt) r1
            int r4 = r7.i5
            java.lang.Object r2 = r7.l4
            com.ss.android.ugc.aweme.commerce.OfflineInfo r2 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r2
            java.lang.String r5 = r7.s0
            java.lang.String r7 = r7.s1
            if (r1 == 0) goto L23
            r3.getClass()
            boolean r0 = r2.isDisableEnterEditPage()
            X.10Tn r1 = (X.C19294010Tn) r1
            boolean r0 = r1.LIZ(r4, r0)
            if (r0 != 0) goto L30
        L23:
            android.app.Activity r1 = r3.i
            java.lang.String r0 = r2.getAction()
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            r0.open()
        L30:
            java.lang.String r6 = "employee_personal_homepage"
            java.lang.String r8 = r2.getMobParams()
            r3.LJIIL(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS0S2301000_38.onClick$3(Y.ACListenerS0S2301000_38, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$4(Y.ACListenerS0S2301000_38 r7, android.view.View r8) {
        /*
            java.lang.Object r3 = r7.l2
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r3 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r3
            java.lang.Object r1 = r7.l3
            X.10Tt r1 = (X.InterfaceC19294610Tt) r1
            int r4 = r7.i5
            java.lang.Object r2 = r7.l4
            com.ss.android.ugc.aweme.commerce.OfflineInfo r2 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r2
            java.lang.String r5 = r7.s0
            java.lang.String r7 = r7.s1
            if (r1 == 0) goto L23
            r3.getClass()
            boolean r0 = r2.isDisableEnterEditPage()
            X.10Tn r1 = (X.C19294010Tn) r1
            boolean r0 = r1.LIZ(r4, r0)
            if (r0 != 0) goto L30
        L23:
            android.app.Activity r1 = r3.i
            java.lang.String r0 = r2.getAction()
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            r0.open()
        L30:
            r6 = 0
            java.lang.String r8 = r2.getMobParams()
            r3.LJIIL(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS0S2301000_38.onClick$4(Y.ACListenerS0S2301000_38, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$1(Y.ACListenerS0S2301000_38 r9, android.view.View r10) {
        /*
            java.lang.Object r4 = r9.l2
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r4 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r4
            java.lang.Object r1 = r9.l3
            X.10Tt r1 = (X.InterfaceC19294610Tt) r1
            int r5 = r9.i5
            java.lang.Object r2 = r9.l4
            com.ss.android.ugc.aweme.commerce.OfflineInfo r2 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r2
            java.lang.String r8 = r9.s0
            java.lang.String r6 = r9.s1
            r4.getClass()
            if (r1 == 0) goto L23
            boolean r0 = r2.isDisableEnterEditPage()
            X.10Tn r1 = (X.C19294010Tn) r1
            boolean r0 = r1.LIZ(r5, r0)
            if (r0 != 0) goto L57
        L23:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L63
            X.0nU4 r3 = new X.0nU4
            r3.<init>(r8)
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.f
            boolean r0 = X.C10W6.LJIL(r0)
            if (r0 == 0) goto L60
            java.lang.String r1 = "personal_homepage"
        L38:
            java.lang.String r0 = "enter_from"
            r3.LIZLLL(r0, r1)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_link"
            r3.LIZLLL(r1, r0)
            java.lang.String r1 = "content_source"
            java.lang.String r0 = "personal_information"
            r3.LIZLLL(r1, r0)
            java.lang.String r1 = r3.LJ()
        L4f:
            X.C2249061Cth.LIZLLL()
            X.1Cth r0 = X.C2249061Cth.LJFF
            r0.LJIIIZ(r1)
        L57:
            r7 = 0
            java.lang.String r9 = r2.getMobParams()
            r4.LJIIL(r5, r6, r7, r8, r9)
            return
        L60:
            java.lang.String r1 = "others_homepage"
            goto L38
        L63:
            r1 = r8
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS0S2301000_38.onClick$1(Y.ACListenerS0S2301000_38, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$2(Y.ACListenerS0S2301000_38 r7, android.view.View r8) {
        /*
            java.lang.Object r3 = r7.l2
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r3 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r3
            java.lang.Object r1 = r7.l3
            X.10Tt r1 = (X.InterfaceC19294610Tt) r1
            int r4 = r7.i5
            java.lang.Object r2 = r7.l4
            com.ss.android.ugc.aweme.commerce.OfflineInfo r2 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r2
            java.lang.String r5 = r7.s0
            java.lang.String r7 = r7.s1
            r3.getClass()
            if (r1 == 0) goto L23
            boolean r0 = r2.isDisableEnterEditPage()
            X.10Tn r1 = (X.C19294010Tn) r1
            boolean r0 = r1.LIZ(r4, r0)
            if (r0 != 0) goto L3a
        L23:
            java.lang.String r0 = r2.getAction()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3a
            android.app.Activity r1 = r3.i
            java.lang.String r0 = r2.getAction()
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            r0.open()
        L3a:
            r6 = 0
            java.lang.String r8 = r2.getMobParams()
            r3.LJIIL(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS0S2301000_38.onClick$2(Y.ACListenerS0S2301000_38, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS0S2301000_38 r12, android.view.View r13) throws org.json.JSONException {
        /*
            java.lang.Object r7 = r12.l2
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r7 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r7
            java.lang.Object r1 = r12.l3
            X.10Tt r1 = (X.InterfaceC19294610Tt) r1
            int r8 = r12.i5
            java.lang.Object r5 = r12.l4
            com.ss.android.ugc.aweme.commerce.OfflineInfo r5 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r5
            java.lang.String r11 = r12.s0
            java.lang.String r9 = r12.s1
            r7.getClass()
            if (r1 == 0) goto L23
            boolean r0 = r5.isDisableEnterEditPage()
            X.10Tn r1 = (X.C19294010Tn) r1
            boolean r0 = r1.LIZ(r8, r0)
            if (r0 != 0) goto L46
        L23:
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 == 0) goto L4f
            r4 = r11
        L2a:
            com.bytedance.android.btm.api.BtmSDK r3 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.BtmItemBuilder r2 = new com.bytedance.android.btm.api.model.BtmItemBuilder
            java.lang.String r1 = "c4876.d39326"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.<init>(r1, r0)
            r2.withView(r13)
            com.bytedance.android.btm.api.model.BtmItem r0 = r2.build()
            r3.createBtmId(r0)
            android.content.Context r0 = r13.getContext()
            X.C10T1.LIZLLL(r0, r4)
        L46:
            r10 = 0
            java.lang.String r12 = r5.getMobParams()
            r7.LJIIL(r8, r9, r10, r11, r12)
            return
        L4f:
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L9e
            r2.<init>()     // Catch: org.json.JSONException -> L9e
            java.lang.String r1 = "extra_ad_type"
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.j     // Catch: org.json.JSONException -> L9e
            java.lang.String r0 = X.C1084570eDk.LIZ(r0)     // Catch: org.json.JSONException -> L9e
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L9e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.j     // Catch: org.json.JSONException -> L9e
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)     // Catch: org.json.JSONException -> L9e
            if (r0 == 0) goto L7d
            java.lang.String r1 = "cid"
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.j     // Catch: org.json.JSONException -> L9e
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)     // Catch: org.json.JSONException -> L9e
            java.lang.String r0 = r0.getCreativeIdStr()     // Catch: org.json.JSONException -> L9e
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L9e
        L7d:
            java.lang.String r0 = "ad_info"
            r6.put(r0, r2)     // Catch: org.json.JSONException -> L9e
            java.lang.String r1 = "scene"
            java.lang.String r0 = "enterprise_transform"
            r6.put(r1, r0)     // Catch: org.json.JSONException -> L9e
            java.lang.String r1 = "relation_tag"
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.f     // Catch: org.json.JSONException -> L9e
            if (r0 == 0) goto L9b
            int r0 = r0.getFollowStatus()     // Catch: org.json.JSONException -> L9e
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: org.json.JSONException -> L9e
        L97:
            r6.put(r1, r0)     // Catch: org.json.JSONException -> L9e
            goto Lad
        L9b:
            java.lang.String r0 = ""
            goto L97
        L9e:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pr.ui.ent5"
            java.lang.String r0 = "apent5ex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lad:
            com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService r1 = com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl.LJJJJLL()
            r0 = 2
            java.lang.String r4 = r1.LJIJI(r0, r11, r6)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS0S2301000_38.onClick$0(Y.ACListenerS0S2301000_38, android.view.View):void");
    }

    public ACListenerS0S2301000_38(int i, OfflineInfo offlineInfo, C19294010Tn c19294010Tn, EnterpriseTransformLayout enterpriseTransformLayout, String str, String str2, int i2) {
        this.$t = i2;
        this.l2 = enterpriseTransformLayout;
        this.l3 = c19294010Tn;
        this.i5 = i;
        this.l4 = offlineInfo;
        this.s0 = str;
        this.s1 = str2;
    }
}
