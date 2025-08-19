package Y;

import X.AnonymousClass0701;
import X.C06W0;
import X.C0XNL;
import X.C1335380kkH;
import X.C1337100kn3;
import X.C1450730nkK;
import X.C1451910nmE;
import X.C1637306Mm;
import X.C531600KmJ;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcKeywordItemView;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanel;
import com.bytedance.android.live.effect.sticker.ui.aigc.AigcTaskPanelClickType;
import com.bytedance.android.live.effect.sticker.ui.aigc.HorizontalScrollItemSelector;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class ACListenerS30S1100000_3 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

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
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
        }
    }

    public static final void onClick$2(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS30S1100000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S1100000_3.class.getName());
            LIZ$0(aCListenerS30S1100000_3, view);
        }
    }

    public static final void onClick$3(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS30S1100000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S1100000_3.class.getName());
            LIZ$1(aCListenerS30S1100000_3, view);
        }
    }

    public static final void onClick$4(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS30S1100000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S1100000_3.class.getName());
            LIZ$2(aCListenerS30S1100000_3, view);
        }
    }

    public static final void onClick$5(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS30S1100000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S1100000_3.class.getName());
            LIZ$3(aCListenerS30S1100000_3, view);
        }
    }

    public static final void onClick$6(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS30S1100000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S1100000_3.class.getName());
            LIZ$4(aCListenerS30S1100000_3, view);
        }
    }

    public static final void onClick$7(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS30S1100000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S1100000_3.class.getName());
            LIZ$5(aCListenerS30S1100000_3, view);
        }
    }

    public static final void onClick$8(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS30S1100000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S1100000_3.class.getName());
            LIZ$6(aCListenerS30S1100000_3, view);
        }
    }

    public static final void onClick$0(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        C1450730nkK c1450730nkK = (C1450730nkK) aCListenerS30S1100000_3.l1;
        String str = aCListenerS30S1100000_3.s0;
        int i = C1450730nkK.x1;
        c1450730nkK.getClass();
        ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).buildFullScreenWebPage(c1450730nkK.getContext(), str).setHideNavBar(true).jump();
    }

    public static void LIZ$1(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        String simpleName;
        C06W0 c06w0 = ((AigcTaskPanel) aCListenerS30S1100000_3.l1).f5783t;
        if (c06w0 != null) {
            c06w0.LIZJ(aCListenerS30S1100000_3.s0, AigcTaskPanelClickType.ReGenerate);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S1100000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.aig.AigcTaskPanel$onStatusDone$3$1", "com_bytedance_android_live_effect_sticker_ui_aigc_AigcTaskPanel$onStatusDone$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        String simpleName;
        aCListenerS30S1100000_3.getClass();
        AnonymousClass0701.LJJ().LIZIZ(1, ((C1637306Mm) aCListenerS30S1100000_3.l1).context, aCListenerS30S1100000_3.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S1100000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.FirstShowHintWidget$onLoad$1", "com_bytedance_android_livesdk_chatroom_widget_FirstShowHintWidget$onLoad$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        String simpleName;
        aCListenerS30S1100000_3.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((C1337100kn3) aCListenerS30S1100000_3.l1).LIZ.LIZIZ(aCListenerS30S1100000_3.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S1100000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.ui.MusicDetailBottomView$showOneClickFilmBtn$1$1", "com_ss_android_ugc_aweme_music_v2_ui_MusicDetailBottomView$showOneClickFilmBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        String simpleName;
        aCListenerS30S1100000_3.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((C1335380kkH) aCListenerS30S1100000_3.l1).LIZ.LIZIZ(aCListenerS30S1100000_3.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S1100000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.ui.TrendsDetailBottomView$showOneClickFilmBtn$1$1", "com_ss_android_ugc_aweme_trends_ui_TrendsDetailBottomView$showOneClickFilmBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) throws JSONException {
        String simpleName;
        C531600KmJ c531600KmJ = (C531600KmJ) aCListenerS30S1100000_3.l1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", aCListenerS30S1100000_3.s0);
        c531600KmJ.sendEvent("notification", jSONObject);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S1100000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.web.SetNavBarRightActionsMethod$handle$1$1", "com_ss_android_ugc_aweme_bullet_bridge_web_SetNavBarRightActionsMethod$handle$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        AigcKeywordItemView aigcKeywordItemView;
        HorizontalScrollItemSelector keywordSelectorContentView = ((AigcTaskPanel) aCListenerS30S1100000_3.l1).getKeywordSelectorContentView();
        String simpleName = null;
        if (keywordSelectorContentView != null) {
            View childAt = keywordSelectorContentView.getContainerLinearLayout().getChildAt(keywordSelectorContentView.d);
            if ((childAt instanceof AigcKeywordItemView) && (aigcKeywordItemView = (AigcKeywordItemView) childAt) != null) {
                aigcKeywordItemView.setSelectStatus(false);
            }
            keywordSelectorContentView.d = -1;
        }
        ((AigcTaskPanel) aCListenerS30S1100000_3.l1).E1(false);
        C06W0 c06w0 = ((AigcTaskPanel) aCListenerS30S1100000_3.l1).f5783t;
        if (c06w0 != null) {
            c06w0.LIZ(aCListenerS30S1100000_3.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S1100000_3.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.aig.AigcTaskPanel$onStatusDone$2$1", "com_bytedance_android_live_effect_sticker_ui_aigc_AigcTaskPanel$onStatusDone$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS30S1100000_3 r11, android.view.View r12) {
        /*
            r11.getClass()
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            r10 = 0
            if (r0 == 0) goto L4f
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r2
        L14:
            java.lang.String r4 = "1"
            if (r2 == 0) goto L51
            java.lang.String r0 = "live_pc_helper_new_layout"
            java.lang.String r0 = r2.getAnchorAbValue(r0)
            boolean r0 = android.text.TextUtils.equals(r0, r4)
            if (r0 == 0) goto L51
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = r2.getStreamType()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.THIRD_PARTY
            if (r1 != r0) goto L51
            com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra r0 = r2.getStreamUrlExtraSafely()
            java.lang.String r1 = "getStreamUrlExtraSafely(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            long r5 = r0.getWidthFlex()
            com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra r0 = r2.getStreamUrlExtraSafely()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            long r1 = X.C1944307ck.LIZ(r0)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L51
            r0 = 2131864007(0x7f11a9c7, float:1.936196E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L71
        L4f:
            r2 = r10
            goto L14
        L51:
            X.0C34 r0 = X.C0C1Q.LJJJJJ
            r0.getClass()
            X.0C1Q r5 = X.C0C34.LIZ()
            if (r5 == 0) goto L71
            java.lang.String r0 = r11.s0
            java.lang.Object r1 = r11.l1
            com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestApplyDialog r1 = (com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestApplyDialog) r1
            boolean r0 = r5.LIZLLL(r0)
            r6 = r0 ^ 1
            r7 = 0
            r8 = r7
            r9 = r7
            r5.LJFF(r6, r7, r8, r9, r10)
            r1.dismiss()
        L71:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbd
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbd
            if (r0 == 0) goto Lc7
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbd
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbd
            if (r0 == 0) goto Lc7
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lbd
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbd
            r2.<init>()     // Catch: java.lang.Exception -> Lbd
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lbd
            r2.append(r0)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r0 = r11.toString()     // Catch: java.lang.Exception -> Lbd
            r2.append(r0)     // Catch: java.lang.Exception -> Lbd
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lbd
            if (r12 == 0) goto Laa
            java.lang.Class r0 = r12.getClass()     // Catch: java.lang.Exception -> Lbd
            java.lang.String r10 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lbd
        Laa:
            r2.append(r10)     // Catch: java.lang.Exception -> Lbd
            r2.append(r1)     // Catch: java.lang.Exception -> Lbd
            r2.append(r3)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lbd
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lbd
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lbd
            return
        Lbd:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.b.a.l.liv1.int3.aud14.di.InteractAudienceGuestApplyDialog$onCreate$2"
            java.lang.String r0 = "com_bytedance_android_live_liveinteract_interact_audience_dialog_InteractAudienceGuestApplyDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS30S1100000_3.LIZ$2(Y.ACListenerS30S1100000_3, android.view.View):void");
    }

    public static final void onClick$1(ACListenerS30S1100000_3 aCListenerS30S1100000_3, View view) {
        C1451910nmE c1451910nmE = (C1451910nmE) aCListenerS30S1100000_3.l1;
        String str = aCListenerS30S1100000_3.s0;
        c1451910nmE.getClass();
        if (!SettingKeyUtils.LIZJ()) {
            if (c1451910nmE.h == null) {
                c1451910nmE.h = ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildWebDialog(str).setWidth(UIUtils.px2dip(c1451910nmE.c, UIUtils.getScreenWidth(r1))).setHeight(UIUtils.px2dip(c1451910nmE.c, UIUtils.getScreenHeight(r1)) / 2).setRadius(0).setMargin(0).setShowDim(false).setGravity(80).build();
            }
            Context context = c1451910nmE.c;
            if (context instanceof FragmentActivity) {
                LiveDialogFragment.show((FragmentActivity) context, c1451910nmE.h, "UpdateCoverDialog");
                return;
            }
            return;
        }
        HybridDialog hybridDialog = c1451910nmE.i;
        if (hybridDialog == null) {
            c1451910nmE.i = ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).showHybridDialog(c1451910nmE.c, AnnieHelper.createH5SchemeBuilderByUrl(str).appendQueryParameter("width", String.valueOf(UIUtils.px2dip(c1451910nmE.c, UIUtils.getScreenWidth(r1)))).appendQueryParameter("height", String.valueOf(UIUtils.px2dip(c1451910nmE.c, UIUtils.getScreenHeight(r1)) / 2)).appendQueryParameter("gravity", "bottom").appendQueryParameter("radius", "0").appendQueryParameter("margin", "0").appendQueryParameter("show_dim", "0").appendQueryParameter("type", "popup").build(), null);
            return;
        }
        Context context2 = c1451910nmE.c;
        if (!(context2 instanceof FragmentActivity)) {
            return;
        }
        hybridDialog.show(((FragmentActivity) context2).getSupportFragmentManager(), "Annie Dialog");
    }

    public ACListenerS30S1100000_3(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
