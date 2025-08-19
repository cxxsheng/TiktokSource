package X;

import Y.ACListenerS12S0300000_11;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0J0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489220J0j extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;
    public ACListenerS12S0300000_11 b;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "settings";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.SettingsMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    public C489220J0j(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        C0JJY c0jjy = new C0JJY(currentActivity, menuItemStyle);
        this.a = c0jjy;
        c0jjy.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f08482f));
        this.a.setLabel(this.applicationContext.getString(R.string.__res_0x7f115ab9));
        C0JJY c0jjy2 = this.a;
        ACListenerS12S0300000_11 aCListenerS12S0300000_11 = new ACListenerS12S0300000_11(bdpAppContext, currentActivity, this, 6);
        this.b = aCListenerS12S0300000_11;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0jjy2, aCListenerS12S0300000_11);
        this.a.setVisibility(0);
        C0J9U.LJFF(new Runnable() { // from class: X.0J0k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SubscribeMsgService subscribeMsgService = (SubscribeMsgService) this.a.getAppContext().getService(SubscribeMsgService.class);
                if (subscribeMsgService != null) {
                    subscribeMsgService.isMainSwitchOn();
                }
            }
        }, ThreadPools.defaults(), true);
        addEvent(this.a, "mp_more_selected_btn_show", MenuItemEventType.SETTING.getTypeName());
    }

    public C489220J0j(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle, int i) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
        this.isReady = false;
    }
}
