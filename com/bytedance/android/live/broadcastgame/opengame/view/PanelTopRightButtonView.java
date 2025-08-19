package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C0XNL;
import X.C1460720o0R;
import X.C1466580o9t;
import X.C1476240oPT;
import X.C1486650ogG;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC21058917Mi;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS67S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.CommercialService;
import com.bytedance.android.live.broadcastgame.opengame.service.ReportService;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class PanelTopRightButtonView extends FrameLayout {
    public final PluginContext a;
    public final Context b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public boolean f;
    public final boolean g;
    public final OPPluginMoreDialog h;
    public final LandscapeOpPluginMoreDialog i;
    public final Lazy j;

    public final Context getCtx() {
        return this.b;
    }

    private final CommercialService getCommercialService() {
        return (CommercialService) this.j.getValue();
    }

    private final Dialog getPluginMoreDialog() {
        if (this.a.getPanelType() != PanelType.PANEL_TYPE_LANDSCAPE) {
            return this.h;
        }
        return this.i;
    }

    public final void LIZIZ() {
        C1476240oPT c1476240oPT;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CommercialService commercialService = getCommercialService();
        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 414);
        commercialService.getClass();
        commercialService.c = new C1466580o9t();
        C1476240oPT c1476240oPT2 = new C1476240oPT(commercialService.a.getContext());
        commercialService.d = c1476240oPT2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1476240oPT2, new FrameLayout.LayoutParams(-2, -2));
        C1466580o9t c1466580o9t = commercialService.c;
        if (c1466580o9t != null && (c1476240oPT = commercialService.d) != null) {
            c1476240oPT.b = c1466580o9t;
        }
        C1476240oPT c1476240oPT3 = commercialService.d;
        if (c1476240oPT3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1476240oPT3, new ACListenerS43S0100000_6(commercialService, 91));
        }
        commercialService.e = aLambdaS861S0100000_30;
        viewGroup.addView(commercialService.d);
    }

    public final void LIZ() {
        String str;
        Map<String, String> mapLIZLLL;
        String str2;
        if (!getPluginMoreDialog().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(getPluginMoreDialog());
        }
        Long lValueOf = Long.valueOf(this.a.getPluginInfo().LIZ);
        String strLIZIZ = this.a.getPluginInfo().LIZIZ(this.a.isAnchor());
        String strLJ = ((BootInfoService) this.a.getService(BootInfoService.class)).LJ();
        Boolean boolValueOf = Boolean.valueOf(this.g);
        String str3 = this.a.getPluginInfo().LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            if (boolValueOf.booleanValue()) {
                str2 = "anchor";
            } else {
                str2 = "user";
            }
            linkedHashMap.put("user_type", str2);
        }
        if (Intrinsics.areEqual(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource(), "accepted_tool_invited")) {
            str = "invited";
        } else {
            str = "self_start";
        }
        linkedHashMap.put("game_anchor_type", str);
        if (str3 != null) {
            linkedHashMap.put("game_app_id", str3);
        }
        InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService();
        if (revLinkControlService != null && (mapLIZLLL = revLinkControlService.LIZLLL()) != null) {
            linkedHashMap.putAll(mapLIZLLL);
        }
        C1460720o0R.LIZ(linkedHashMap, lValueOf, strLIZIZ, strLJ);
        C2359291HGy.LIZLLL().sendLog("livesdk_game_open_page_more_click", linkedHashMap, C274780Aj3.class, Room.class);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        getPluginMoreDialog().dismiss();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.v.PanelTopRightButtonView", "com_bytedance_android_live_broadcastgame_opengame_view_PanelTopRightButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTopRightTheme(boolean z) {
        View view;
        View view2;
        this.f = z;
        if (z) {
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f086fb9);
            }
            ImageView imageView2 = this.d;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f086818);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.evc).setBackgroundColor(335544320);
            Object parent = getParent();
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f08681a);
                return;
            }
            return;
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            imageView3.setImageResource(R.drawable.__res_0x7f086fb8);
        }
        ImageView imageView4 = this.d;
        if (imageView4 != null) {
            imageView4.setImageResource(R.drawable.__res_0x7f086817);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.evc).setBackgroundColor(654311423);
        Object parent2 = getParent();
        if (!(parent2 instanceof View) || (view = (View) parent2) == null) {
            return;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f086819);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelTopRightButtonView(PluginContext pluginContext, Context ctx) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(ctx);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = pluginContext;
        this.b = ctx;
        boolean zIsAnchor = pluginContext.isAnchor();
        this.g = zIsAnchor;
        this.h = new OPPluginMoreDialog(ctx, pluginContext, zIsAnchor, false);
        this.i = new LandscapeOpPluginMoreDialog(ctx, pluginContext, zIsAnchor);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 413));
        if (pluginContext.getPluginInfo().LJII == PluginType.SONIC_GAME) {
            View.inflate(getContext(), R.layout.__res_0x7f0d4000, this);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n29);
            this.c = imageView;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 285));
            }
        } else {
            View.inflate(getContext(), R.layout.__res_0x7f0d4001, this);
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n29);
            this.c = imageView2;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 286));
            }
            ViewGroup.LayoutParams layoutParams = imageView2 != null ? imageView2.getLayoutParams() : null;
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(12.0f);
                if (imageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
                }
            }
        }
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.evc);
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h1k);
        this.d = imageView3;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS67S0100000_30(this, 12));
        }
        pluginContext.getService(ReportService.class);
        CommercialService commercialService = getCommercialService();
        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 412);
        commercialService.getClass();
        commercialService.f = aLambdaS861S0100000_30;
        CommercialService commercialService2 = getCommercialService();
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 668);
        commercialService2.getClass();
        commercialService2.g = aLambdaS914S0100000_30;
        LiveAccessibilityHelper.LIZIZ(this.c, C1621630sBy.LJJIII(R.string.__res_0x7f11b3e3), true);
        LiveAccessibilityHelper.LIZIZ(imageView3, C1621630sBy.LJJIII(R.string.__res_0x7f11b3c3), true);
    }

    public static void LIZJ(final PanelTopRightButtonView panelTopRightButtonView, final Function0 isShowBubble, final Function0 isFullPanel) {
        Intrinsics.checkNotNullParameter(isShowBubble, "isShowBubble");
        Intrinsics.checkNotNullParameter(isFullPanel, "isFullPanel");
        final float f = 48.0f;
        TimonTransmit.android_view_View_postDelayed(panelTopRightButtonView, new Runnable() { // from class: X.0o0p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                View viewInflate;
                if (!isShowBubble.invoke().booleanValue()) {
                    return;
                }
                if (isFullPanel.invoke().booleanValue()) {
                    i = R.layout.__res_0x7f0d42c4;
                } else {
                    i = R.layout.__res_0x7f0d42c3;
                }
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(panelTopRightButtonView.getContext());
                if (layoutInflaterFrom != null) {
                    viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) null);
                    if (viewInflate != null) {
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.arrow);
                        if (textView != null) {
                            textView.setText("设为常用，在任意直播间玩");
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            LayoutParamExtensionsKt.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1621630sBy.LIZJ(f));
                        }
                    }
                } else {
                    viewInflate = null;
                }
                C1438100nPx c1438100nPx = new C1438100nPx(panelTopRightButtonView.getContext());
                c1438100nPx.d = viewInflate;
                c1438100nPx.e = 0;
                c1438100nPx.l = true;
                c1438100nPx.LIZ();
                LivePopupWindow livePopupWindow = c1438100nPx.a;
                if (livePopupWindow != null) {
                    livePopupWindow.setClippingEnabled(false);
                }
                if (isFullPanel.invoke().booleanValue()) {
                    c1438100nPx.LJIIIIZZ(panelTopRightButtonView, 2, 4, 0, C1621630sBy.LIZJ(3.0f));
                } else {
                    c1438100nPx.LJIIIIZZ(panelTopRightButtonView, 1, 4, 0, C1621630sBy.LIZJ(-4.0f));
                }
                C1460720o0R c1460720o0R = C1460720o0R.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("popup_reason", C1460720o0R.LIZIZ);
                c1460720o0R.getClass();
                C1460720o0R.LIZ(linkedHashMap, null, null, null);
                C2359291HGy.LIZLLL().sendLog("livesdk_collect_popup_show", linkedHashMap, Room.class, C1465640o8N.class);
            }
        }, 1000L);
    }
}
