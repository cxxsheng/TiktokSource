package X;

import Y.ACListenerS12S0300000_11;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectService;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectShowInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489270J0o extends AbstractC489280J0p<BdpAppContext> {
    public Activity a;
    public C0JJY b;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "favorite_mini_app";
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
        return MenuItemOrder.FavoriteMiniAppMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.b;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final void onMenuShow() {
        Drawable drawable;
        MenuItemEventType menuItemEventType;
        boolean zIsCollected = ((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).isCollected();
        this.b.setLabel(LIZ(this.a, zIsCollected));
        C0JJY c0jjy = this.b;
        if (zIsCollected) {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f08482c);
        } else {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f084824);
        }
        c0jjy.setIcon(drawable);
        AbstractC489280J0p<T>.a aVar = this.attachStateChangeListener;
        aVar.a = "mp_more_selected_btn_show";
        if (zIsCollected) {
            menuItemEventType = MenuItemEventType.COLLECT_CANCEL;
        } else {
            menuItemEventType = MenuItemEventType.COLLECT;
        }
        aVar.b = menuItemEventType.getTypeName();
    }

    public C489270J0o(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    public final String LIZ(Context context, boolean z) {
        if (context == null) {
            return "";
        }
        BdpGameCollectShowInfo bdpCollectShowInfo = ((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(context, getAppContext().getAppInfo().isGame());
        String collectText = bdpCollectShowInfo.getCollectText();
        String removeCollectText = bdpCollectShowInfo.getRemoveCollectText();
        if (z) {
            return removeCollectText;
        }
        return collectText;
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        Drawable drawable;
        MenuItemEventType menuItemEventType;
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        this.a = currentActivity;
        this.b = new C0JJY(currentActivity, menuItemStyle);
        boolean zIsCollected = ((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).isCollected();
        C0JJY c0jjy = this.b;
        if (zIsCollected) {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f08482c);
        } else {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f084824);
        }
        c0jjy.setIcon(drawable);
        this.b.setLabel(LIZ(this.applicationContext, zIsCollected));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS12S0300000_11(currentActivity, bdpAppContext, this, 2));
        if (((FavoriteUtils) getAppContext().getService(FavoriteUtils.class)).isDisplayFavoriteEnter()) {
            this.b.setVisibility(0);
            C0JJY c0jjy2 = this.b;
            if (zIsCollected) {
                menuItemEventType = MenuItemEventType.COLLECT_CANCEL;
            } else {
                menuItemEventType = MenuItemEventType.COLLECT;
            }
            addEvent(c0jjy2, "mp_more_selected_btn_show", menuItemEventType.getTypeName());
            return;
        }
        this.b.setVisibility(8);
    }
}
