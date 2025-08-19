package X;

import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;

/* renamed from: X.0J0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489140J0b extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "generate_shortcut";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final boolean isInteractOperation() {
        return true;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.ShortcutMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    public C489140J0b(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0081  */
    @Override // X.AbstractC489280J0p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initView(com.bytedance.bdp.appbase.context.BdpAppContext r5, com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle r6) {
        /*
            r4 = this;
            android.app.Activity r0 = r5.getCurrentActivity()
            if (r0 != 0) goto L7
            return
        L7:
            X.0JJY r2 = new X.0JJY
            r2.<init>(r0, r6)
            r4.a = r2
            android.content.Context r1 = r4.applicationContext
            r0 = 2131249201(0x7f084831, float:1.8114985E38)
            android.graphics.drawable.Drawable r0 = r1.getDrawable(r0)
            r2.setIcon(r0)
            X.0JJY r2 = r4.a
            android.content.Context r1 = r4.applicationContext
            r0 = 2131843368(0x7f115928, float:1.9320099E38)
            java.lang.String r0 = r1.getString(r0)
            r2.setLabel(r0)
            X.0JJY r2 = r4.a
            Y.ACListenerS24S0200000_11 r1 = new Y.ACListenerS24S0200000_11
            r0 = 11
            r1.<init>(r4, r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil r0 = com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil.getInstance()
            java.lang.String r0 = r0.getShortcutClassName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L81
            X.0JJY r0 = r4.a
            r0.getContext()
            r0 = 2
            java.lang.Enum[] r3 = new java.lang.Enum[r0]
            com.minigame.merge.miniapp.settings.keys.GameSettings r0 = com.minigame.merge.miniapp.settings.keys.GameSettings.TT_TMA_SWITCH
            r2 = 0
            r3[r2] = r0
            com.minigame.merge.miniapp.settings.keys.GameSettings$TmaSwitch r1 = com.minigame.merge.miniapp.settings.keys.GameSettings.TmaSwitch.ADD_TO_LAUNCHER_BLACK_LIST
            r0 = 1
            r3[r0] = r1
            java.util.List r1 = X.C485420Iu1.LJFF(r3)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L81
            X.0JJY r0 = r4.a
            r0.setVisibility(r2)
        L73:
            X.0JJY r2 = r4.a
            com.minigame.merge.miniapp.titlemenu.MenuItemEventType r0 = com.minigame.merge.miniapp.titlemenu.MenuItemEventType.DESKTOP
            java.lang.String r1 = r0.getTypeName()
            java.lang.String r0 = "mp_more_selected_btn_show"
            r4.addEvent(r2, r0, r1)
            return
        L81:
            X.0JJY r1 = r4.a
            r0 = 8
            r1.setVisibility(r0)
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C489140J0b.initView(com.bytedance.bdp.appbase.context.BdpAppContext, com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle):void");
    }
}
