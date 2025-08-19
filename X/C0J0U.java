package X;

import Y.ACListenerS24S0200000_11;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0U, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0U extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "own_game";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.OwnGameMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final void onMenuShow() {
        super.onMenuShow();
        BdpAppContext appContext = getAppContext();
        String appId = getAppContext().getAppInfo().getAppId();
        String ttId = getAppContext().getAppInfo().getTtId();
        String appName = getAppContext().getAppInfo().getAppName();
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_moreselect_show", appContext, null, null);
        c473260IaPLIZ.LIZ.kv("mp_id", appId);
        c473260IaPLIZ.LIZ.kv("mp_gid", ttId);
        c473260IaPLIZ.LIZ.kv("mp_name", appName);
        c473260IaPLIZ.LIZ.kv("target_type", "game_center");
        c473260IaPLIZ.LIZ();
    }

    public C0J0U(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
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
        c0jjy.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f08482a));
        this.a.setLabel(this.applicationContext.getString(R.string.__res_0x7f115a49));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS24S0200000_11(bdpAppContext, this, 8));
    }
}
