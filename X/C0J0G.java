package X;

import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0G, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0G extends AbstractC489280J0p<BdpAppContext> {
    public Activity a;
    public C0JJY b;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "clear_cache";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.b;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.ClearCacheMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.b;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final void onMenuShow() {
        this.b.setLabel(ResUtils.getString(R.string.__res_0x7f115b7b));
    }

    public C0J0G(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        this.a = currentActivity;
        C0JJY c0jjy = new C0JJY(currentActivity, menuItemStyle);
        this.b = c0jjy;
        c0jjy.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f08473d));
        this.b.setLabel(ResUtils.getString(R.string.__res_0x7f115b7b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS43S0100000_6(this, 369));
        if (!((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode()) {
            this.b.setVisibility(8);
            return;
        }
        SharedPreferences processSafeSp = BdpAppKVUtil.getInstance().getProcessSafeSp(getAppContext().getApplicationContext(), "debugConsoleStatus");
        if (processSafeSp.contains(getAppContext().getAppInfo().getAppId()) && processSafeSp.getBoolean(getAppContext().getAppInfo().getAppId(), false)) {
            this.b.setVisibility(0);
        } else {
            this.b.setVisibility(8);
        }
    }
}
