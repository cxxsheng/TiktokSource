package X;

import Y.ACListenerS24S0200000_11;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0Z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0Z extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "share";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final boolean isInteractOperation() {
        return true;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final BdpMenuItem.ItemCategory getCategory() {
        return BdpMenuItem.ItemCategory.SHARE;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.ShareMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    public C0J0Z(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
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
        c0jjy.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f084830));
        this.a.setLabel(C496360JRv.LJIIJJI(R.string.__res_0x7f115aba));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS24S0200000_11(this, bdpAppContext, 10));
        this.a.setVisibility(0);
        addEvent(this.a, "mp_more_selected_btn_show", MenuItemEventType.SHARE.getTypeName());
    }
}
