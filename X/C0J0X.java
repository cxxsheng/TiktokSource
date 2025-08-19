package X;

import Y.ACListenerS12S0300000_11;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0X extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "restart_mini_app";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final BdpMenuItem.ItemCategory getCategory() {
        return BdpMenuItem.ItemCategory.RESTART;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        if (this.a.getContext().getResources().getConfiguration().orientation == 2 && C491400J8t.LIZLLL()) {
            return MenuItemOrder.ShareMenuItem.ordinal() + 0.5f;
        }
        return MenuItemOrder.RestartMiniAppMenuItem.ordinal();
    }

    public C0J0X(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        String string;
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        C0JJY c0jjy = new C0JJY(currentActivity, menuItemStyle);
        this.a = c0jjy;
        c0jjy.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f08482d));
        C0JJY c0jjy2 = this.a;
        if (getAppContext().getAppInfo().isGame()) {
            string = this.applicationContext.getString(R.string.__res_0x7f115a9d);
        } else {
            string = this.applicationContext.getString(R.string.__res_0x7f115a9e);
        }
        c0jjy2.setLabel(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS12S0300000_11(bdpAppContext, currentActivity, this, 5));
        if (!bdpAppContext.getAppInfo().isGame()) {
            this.a.setVisibility(8);
        }
        if (((MiniGameLiveCastService) bdpAppContext.getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            this.a.setVisibility(8);
        }
        addEvent(this.a, "mp_more_selected_btn_show", MenuItemEventType.RESTART.getTypeName());
    }

    public C0J0X(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle, int i) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
        this.isReady = false;
    }
}
