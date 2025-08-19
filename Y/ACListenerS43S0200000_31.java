package Y;

import X.AbstractC1543270q9a;
import X.C0XNL;
import X.C1527700pkT;
import X.C1527710pkU;
import X.C1531990prO;
import X.C1543480q9v;
import X.C1554270qRK;
import X.C1554520qRj;
import X.C1570610qrg;
import X.C193B;
import X.C196Y;
import X.C21400218iD;
import X.C21547019Eb;
import X.C930390aD4;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.AbsV1CardAction;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACListenerS43S0200000_31 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onClick$0(ACListenerS43S0200000_31 aCListenerS43S0200000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS43S0200000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS43S0200000_31.class.getName());
            LIZ$0(aCListenerS43S0200000_31, view);
        }
    }

    public static final void onClick$2(ACListenerS43S0200000_31 aCListenerS43S0200000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS43S0200000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS43S0200000_31.class.getName());
            LIZ$1(aCListenerS43S0200000_31, view);
        }
    }

    public static final void onClick$3(ACListenerS43S0200000_31 aCListenerS43S0200000_31, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS43S0200000_31, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS43S0200000_31.class.getName());
            LIZ$2(aCListenerS43S0200000_31, view);
        }
    }

    public static void LIZ$1(ACListenerS43S0200000_31 aCListenerS43S0200000_31, View view) {
        String simpleName;
        Aweme aweme = ((AbsV1CardAction) aCListenerS43S0200000_31.l0).LIZIZ.getAweme();
        if (aweme != null) {
            C193B c193b = (C193B) aCListenerS43S0200000_31.l1;
            if (c193b != null) {
                c193b.LIZJ();
            }
            if (aweme.isAd() && aweme.getAuthor() != null) {
                User author = aweme.getAuthor();
                Intrinsics.checkNotNull(author);
                if (author.isLive()) {
                    C196Y.LIZIZ.LJIIIIZZ(aweme, "homepage_hot");
                }
            }
            C1554520qRj c1554520qRjLJIIIIZZ = ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIIIZZ(aweme, "draw_ad");
            c1554520qRjLJIIIIZZ.LIZ.LJI = 33;
            c1554520qRjLJIIIIZZ.LIZIZ.LJIILL = "click_ad_card";
            ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJ(c1554520qRjLJIIIIZZ, ((AbsV1CardAction) aCListenerS43S0200000_31.l0).LIZIZ.getContext()).execute();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS43S0200000_31.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.mig4.v1c.act1.AbsV1CardAction$customActionOnRenderSuccess$1", "com_ss_android_ugc_aweme_commercialize_feed_loki_controller_migrator_v1card_action_AbsV1CardAction$customActionOnRenderSuccess$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS43S0200000_31 aCListenerS43S0200000_31, View view) {
        C21547019Eb c21547019Eb = (C21547019Eb) aCListenerS43S0200000_31.l0;
        C1570610qrg c1570610qrg = (C1570610qrg) aCListenerS43S0200000_31.l1;
        c21547019Eb.getClass();
        Long l = c1570610qrg.s;
        String simpleName = null;
        if (l != null && l.longValue() == 75) {
            c21547019Eb.U("click", "popup_window");
        } else {
            c21547019Eb.U("click", null);
        }
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", c1570610qrg.l, Long.valueOf(Long.parseLong(c1570610qrg.LIZ())), c1570610qrg.f);
        c21547019Eb.close();
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJIJ(c1570610qrg.h);
        c1554270qRK.LJJIFFI(c1570610qrg.i);
        c1554270qRK.LJIILLIIL(c1570610qrg.j);
        c1554270qRK.LJIILL(c1570610qrg.f);
        c1554270qRK.LJII(c1570610qrg.e);
        c1554270qRK.LJIILIIL(0L);
        c1554270qRK.LJIL("result_ad");
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        c1554520qRj.LIZJ.LJ = true;
        c1554520qRj.LJFF.LJIILIIL = c1570610qrg.p;
        Context context = c1570610qrg.d.getContext();
        if (context != null) {
            ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIJJI(c1554520qRj, context).execute();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS43S0200000_31.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.eg.im.q.sea.SearchEggPresenter$bind$4", "com_ss_android_ugc_aweme_commercialize_egg_impl_quick_search_SearchEggPresenter$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$1(ACListenerS43S0200000_31 aCListenerS43S0200000_31, View view) {
        Integer numValueOf;
        SSWebView sSWebView;
        PopupWindow popupWindow;
        AbstractC1543270q9a this$0 = (AbstractC1543270q9a) aCListenerS43S0200000_31.l0;
        Activity activity = (Activity) aCListenerS43S0200000_31.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        C1543480q9v c1543480q9v = this$0.c;
        if (c1543480q9v != null && (popupWindow = c1543480q9v.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        if (!TextUtils.isEmpty(this$0.a) && numValueOf != null) {
            if (numValueOf.intValue() == R.id.ybh) {
                int i = C1531990prO.LIZ;
                String str = this$0.a;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        Intent intent = new Intent();
                        intent.setData(Uri.parse(str));
                        intent.setAction("android.intent.action.VIEW");
                        if (!(activity instanceof Activity)) {
                            intent.addFlags(268435456);
                        }
                        if (activity != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.SifWebViewUtils", "stwebro2", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                return;
            }
            if (numValueOf.intValue() == R.id.ybj) {
                int i2 = C1531990prO.LIZ;
                String str2 = this$0.a;
                if (!StringUtils.isEmpty(str2)) {
                    ClipboardCompat.setText(activity, "", str2);
                }
                UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f085baf, R.string.__res_0x7f1183b5);
                return;
            }
            if (numValueOf.intValue() == R.id.ybk && (sSWebView = this$0.H) != null) {
                sSWebView.reload();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.HashMap] */
    public static void LIZ$0(ACListenerS43S0200000_31 aCListenerS43S0200000_31, View view) {
        View view2;
        String strSubstring;
        String string = ((LynxUI) aCListenerS43S0200000_31.l0).getProps().getString("x-bindtap");
        if (string != null) {
            C1527710pkU c1527710pkU = (C1527710pkU) aCListenerS43S0200000_31.l1;
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "'", 0, false, 6, (Object) null) + 1;
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, "',", 0, false, 6, (Object) null);
            if (iIndexOf$default != 0 && iIndexOf$default2 != -1) {
                strSubstring = string.substring(iIndexOf$default, iIndexOf$default2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = "";
            }
            Object objEmptyMap = MapsKt__MapsKt.emptyMap();
            int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) string, "{", 0, false, 6, (Object) null);
            int iIndexOf$default4 = StringsKt__StringsKt.indexOf$default((CharSequence) string, "}", 0, false, 6, (Object) null) + 1;
            if (iIndexOf$default3 != 0 && iIndexOf$default4 != -1) {
                String strSubstring2 = string.substring(iIndexOf$default3, iIndexOf$default4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                JSONObject jSONObject = new JSONObject(strSubstring2);
                try {
                    objEmptyMap = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        Object objOpt = jSONObject.opt(key);
                        if (objOpt != null) {
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            objEmptyMap.put(key, objOpt);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.sol3.car.uti.JsonUtil", "safeToMap", "java/lang/Throwable", ProfileManager.VERSION);
                    objEmptyMap = new HashMap();
                }
            }
            Pair pair = new Pair(strSubstring, objEmptyMap);
            String actionName = (String) pair.getFirst();
            Map<String, ? extends Object> actionData = (Map) pair.getSecond();
            c1527710pkU.getClass();
            Intrinsics.checkNotNullParameter(actionName, "actionName");
            Intrinsics.checkNotNullParameter(actionData, "actionData");
            C1527700pkT c1527700pkT = C1527700pkT.LIZ;
            AnnieXLynxView annieXLynxView = c1527710pkU.LIZ;
            c1527700pkT.getClass();
            C1527700pkT.LIZIZ(annieXLynxView, c1527710pkU);
            c1527710pkU.LIZJ.LIZIZ(actionName, actionData, c1527710pkU.LIZIZ);
        }
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null && !((LynxUI) aCListenerS43S0200000_31.l0).getProps().containsKey("x-stop")) {
            view2.performClick();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS43S0200000_31.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.sol3.car.act6.AnnieXLynxViewExtension$innerSetTapHandler$1$1", "com_bytedance_android_anniex_solutions_card_actions_AnnieXLynxViewExtension$innerSetTapHandler$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS43S0200000_31(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
