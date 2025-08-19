package X;

import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0Q extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;
    public Activity b;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "see_profile";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.SeeProfileMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final void onMenuShow() {
        super.onMenuShow();
        boolean zIsPerformanceSwitchOn = ((SwitchManager) getAppContext().getService(SwitchManager.class)).isPerformanceSwitchOn();
        if (zIsPerformanceSwitchOn) {
            this.a.setLabel(this.applicationContext.getString(R.string.__res_0x7f115980));
        } else {
            this.a.setLabel(this.applicationContext.getString(R.string.__res_0x7f115ab2));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new C0J0R(this, zIsPerformanceSwitchOn));
    }

    public C0J0Q(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        this.b = currentActivity;
        C0JJY c0jjy = new C0JJY(currentActivity, menuItemStyle);
        this.a = c0jjy;
        c0jjy.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f08482e));
        this.a.setVisibility(8);
    }
}
