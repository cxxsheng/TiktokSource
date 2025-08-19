package X;

import Y.ACListenerS12S0300000_11;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.util.SpUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0F extends AbstractC489280J0p<BdpAppContext> {
    public SwitchManager a;
    public C0JJY b;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "v_consonle";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.b;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.VConsonleMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.b;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final void onMenuShow() {
        String string;
        C0JJY c0jjy = this.b;
        if (this.a.isVConsoleSwitchOn()) {
            string = ResUtils.getString(R.string.__res_0x7f11597f);
        } else {
            string = ResUtils.getString(R.string.__res_0x7f115a48);
        }
        c0jjy.setLabel(string);
    }

    public C0J0F(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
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
        this.a = (SwitchManager) getAppContext().getService(SwitchManager.class);
        C0JJY c0jjy = new C0JJY(currentActivity, menuItemStyle);
        this.b = c0jjy;
        c0jjy.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f084833));
        C0JJY c0jjy2 = this.b;
        if (this.a.isVConsoleSwitchOn()) {
            string = ResUtils.getString(R.string.__res_0x7f11597f);
        } else {
            string = ResUtils.getString(R.string.__res_0x7f115a48);
        }
        c0jjy2.setLabel(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS12S0300000_11(bdpAppContext, currentActivity, this, 7));
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo.isLocalTest() || (((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode() && SpUtils.getDebugConsoleStatus(appInfo.getAppId()))) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
    }
}
