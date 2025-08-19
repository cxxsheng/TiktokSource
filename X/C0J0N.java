package X;

import android.app.Dialog;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.live.GameLiveServiceV2Impl;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J0N, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0N extends AbstractC489280J0p<BdpAppContext> implements View.OnClickListener {
    public final GameLiveServiceV2Impl a;
    public C0JJY b;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "game-live";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final boolean isInteractOperation() {
        return true;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.b;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.GameLiveMenuItemV2.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.b;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0J0N.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(C0J0N c0j0n, View view) {
        C482310Ip0.LJJIIZ(c0j0n.getAppContext(), "mp_more_selected_btn_click", MenuItemEventType.LIVE.getTypeName(), c0j0n.isReady);
        c0j0n.dismissMenuDialog();
        String simpleName = null;
        c0j0n.a.doShowGameLiveGuidePanel(3, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0j0n.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.l.GameLiveMenuItemV2", "com_minigame_merge_miniapp_game_live_GameLiveMenuItemV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext appContext, MenuItemStyle style) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(style, "style");
        if (appContext.getCurrentActivity() == null) {
            return;
        }
        C0JJY c0jjy = new C0JJY(appContext.getCurrentActivity(), style);
        c0jjy.setIcon(ResUtils.getDrawable(this.applicationContext, R.drawable.__res_0x7f084600));
        c0jjy.setLabel(this.applicationContext.getString(R.string.__res_0x7f115a04));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0jjy, this);
        addEvent(c0jjy, "mp_more_selected_btn_show", MenuItemEventType.LIVE.getTypeName());
        this.b = c0jjy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0J0N(GameLiveServiceV2Impl service, MenuItemStyle style, Dialog menu) {
        super(service.getAppContext());
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.a = service;
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        initView(appContext, style);
    }
}
