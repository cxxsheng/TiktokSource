package X;

import Y.ACListenerS24S0200000_11;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0I extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;
    public SwitchManager b;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "auto_record";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.AutoRecordMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final void onMenuShow() {
        String str;
        C0JJY c0jjy = this.a;
        String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f11594e);
        if (this.b.isAutoRecordSwitchOn()) {
            str = String.format(strLJIIJJI, "关闭");
        } else {
            str = String.format(strLJIIJJI, "打开");
        }
        c0jjy.setLabel(str);
    }

    public C0J0I(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        this.b = (SwitchManager) bdpAppContext.getService(SwitchManager.class);
        C0JJY c0jjy = new C0JJY(currentActivity, menuItemStyle);
        this.a = c0jjy;
        c0jjy.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f08481e));
        this.a.setLabel(C496360JRv.LJIIJJI(R.string.__res_0x7f115aba));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS24S0200000_11(this, bdpAppContext, 5));
        if (this.b.isInAutoRecordWhiteList()) {
            this.a.setVisibility(0);
        } else {
            this.a.setVisibility(8);
        }
    }
}
