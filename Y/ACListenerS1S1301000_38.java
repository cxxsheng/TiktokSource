package Y;

import X.C0XNL;
import X.C106W;
import X.C192322105t;
import X.C192324105v;
import X.C19283410Pl;
import X.C19294010Tn;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ACListenerS1S1301000_38 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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

    public static final void onClick$4(ACListenerS1S1301000_38 aCListenerS1S1301000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S1301000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1301000_38.class.getName());
            LIZ$0(aCListenerS1S1301000_38, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS1S1301000_38 r8, android.view.View r9) {
        /*
            java.lang.Object r3 = r8.l1
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r3 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r3
            java.lang.String r7 = r8.s0
            java.lang.String r5 = "micro_app"
            java.lang.Object r2 = r8.l2
            X.10Tt r2 = (X.InterfaceC19294610Tt) r2
            int r4 = r8.i4
            java.lang.Object r1 = r8.l3
            com.ss.android.ugc.aweme.commerce.OfflineInfo r1 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r1
            if (r2 == 0) goto L30
            r3.getClass()
            boolean r0 = r1.isDisableEnterEditPage()
            X.10Tn r2 = (X.C19294010Tn) r2
            boolean r0 = r2.LIZ(r4, r0)
            if (r0 == 0) goto L30
            r0 = 0
        L24:
            r3.LJIILIIL(r7, r5, r0)
            r6 = 0
            java.lang.String r8 = r1.getMobParams()
            r3.LJIIL(r4, r5, r6, r7, r8)
            return
        L30:
            r0 = 1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S1301000_38.onClick$0(Y.ACListenerS1S1301000_38, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$1(Y.ACListenerS1S1301000_38 r8, android.view.View r9) {
        /*
            java.lang.Object r3 = r8.l1
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r3 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r3
            java.lang.String r7 = r8.s0
            java.lang.String r5 = "micro_game"
            java.lang.Object r2 = r8.l2
            X.10Tt r2 = (X.InterfaceC19294610Tt) r2
            int r4 = r8.i4
            java.lang.Object r1 = r8.l3
            com.ss.android.ugc.aweme.commerce.OfflineInfo r1 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r1
            if (r2 == 0) goto L30
            r3.getClass()
            boolean r0 = r1.isDisableEnterEditPage()
            X.10Tn r2 = (X.C19294010Tn) r2
            boolean r0 = r2.LIZ(r4, r0)
            if (r0 == 0) goto L30
            r0 = 0
        L24:
            r3.LJIILIIL(r7, r5, r0)
            r6 = 0
            java.lang.String r8 = r1.getMobParams()
            r3.LJIIL(r4, r5, r6, r7, r8)
            return
        L30:
            r0 = 1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S1301000_38.onClick$1(Y.ACListenerS1S1301000_38, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$2(Y.ACListenerS1S1301000_38 r7, android.view.View r8) {
        /*
            java.lang.Object r3 = r7.l1
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r3 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r3
            java.lang.Object r1 = r7.l2
            X.10Tt r1 = (X.InterfaceC19294610Tt) r1
            int r4 = r7.i4
            java.lang.Object r2 = r7.l3
            com.ss.android.ugc.aweme.commerce.OfflineInfo r2 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r2
            java.lang.String r5 = r7.s0
            r3.getClass()
            if (r1 == 0) goto L21
            boolean r0 = r2.isDisableEnterEditPage()
            X.10Tn r1 = (X.C19294010Tn) r1
            boolean r0 = r1.LIZ(r4, r0)
            if (r0 != 0) goto L2a
        L21:
            com.ss.android.ugc.aweme.commerce.OfflineInfo$Content r1 = r2.getContent()
            android.app.Activity r0 = r3.i
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformBusinessHourDialog.show(r1, r0)
        L2a:
            r6 = 0
            com.ss.android.ugc.aweme.commerce.OfflineInfo$Content r0 = r2.getContent()
            java.lang.String r7 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)
            java.lang.String r8 = r2.getMobParams()
            r3.LJIIL(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S1301000_38.onClick$2(Y.ACListenerS1S1301000_38, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$3(Y.ACListenerS1S1301000_38 r8, android.view.View r9) {
        /*
            java.lang.Object r4 = r8.l1
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r4 = (com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout) r4
            java.lang.Object r1 = r8.l2
            X.10Tt r1 = (X.InterfaceC19294610Tt) r1
            int r5 = r8.i4
            java.lang.Object r3 = r8.l3
            com.ss.android.ugc.aweme.commerce.OfflineInfo r3 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r3
            java.lang.String r8 = r8.s0
            java.lang.String r6 = "address"
            r4.getClass()
            if (r1 == 0) goto L23
            boolean r0 = r3.isDisableEnterEditPage()
            X.10Tn r1 = (X.C19294010Tn) r1
            boolean r0 = r1.LIZ(r5, r0)
            if (r0 != 0) goto L50
        L23:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L5c
            X.0nU4 r2 = new X.0nU4
            r2.<init>(r8)
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.f
            boolean r0 = X.C10W6.LJIL(r0)
            if (r0 == 0) goto L59
            java.lang.String r1 = "personal_homepage"
        L38:
            java.lang.String r0 = "enter_from"
            r2.LIZLLL(r0, r1)
            java.lang.String r1 = "content_source"
            java.lang.String r0 = "personal_information"
            r2.LIZLLL(r1, r0)
            java.lang.String r1 = r2.LJ()
        L48:
            X.C2249061Cth.LIZLLL()
            X.1Cth r0 = X.C2249061Cth.LJFF
            r0.LJIIIZ(r1)
        L50:
            r7 = 0
            java.lang.String r9 = r3.getMobParams()
            r4.LJIIL(r5, r6, r7, r8, r9)
            return
        L59:
            java.lang.String r1 = "others_homepage"
            goto L38
        L5c:
            r1 = r8
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S1301000_38.onClick$3(Y.ACListenerS1S1301000_38, android.view.View):void");
    }

    public static void LIZ$0(ACListenerS1S1301000_38 aCListenerS1S1301000_38, View view) {
        String simpleName;
        aCListenerS1S1301000_38.getClass();
        C19283410Pl c19283410Pl = C19283410Pl.LIZ;
        Context context = ((C192322105t) aCListenerS1S1301000_38.l1).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AnchorCell anchorCell = (AnchorCell) aCListenerS1S1301000_38.l2;
        C106W c106w = ((C192324105v) aCListenerS1S1301000_38.l3).b;
        String str = ((C192322105t) aCListenerS1S1301000_38.l1).a;
        int i = aCListenerS1S1301000_38.i4;
        String str2 = aCListenerS1S1301000_38.s0;
        c19283410Pl.getClass();
        C19283410Pl.LIZLLL(context, anchorCell, c106w, str, i, str2, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1301000_38.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.an.bin.m.MiniappItemViewBinder$MiniappHolder$bind$1", "com_ss_android_ugc_aweme_anchor_binder_miniapp_MiniappItemViewBinder$MiniappHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S1301000_38(C192322105t c192322105t, AnchorCell anchorCell, C192324105v c192324105v, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = c192322105t;
        this.l2 = anchorCell;
        this.l3 = c192324105v;
        this.i4 = i;
        this.s0 = str;
    }

    public ACListenerS1S1301000_38(int i, OfflineInfo offlineInfo, C19294010Tn c19294010Tn, EnterpriseTransformLayout enterpriseTransformLayout, String str, int i2) {
        this.$t = i2;
        switch (i2) {
            case 0:
            case 1:
                this.l1 = enterpriseTransformLayout;
                this.s0 = str;
                this.l2 = c19294010Tn;
                this.i4 = i;
                this.l3 = offlineInfo;
                break;
            default:
                this.l1 = enterpriseTransformLayout;
                this.l2 = c19294010Tn;
                this.i4 = i;
                this.l3 = offlineInfo;
                this.s0 = str;
                break;
        }
    }
}
