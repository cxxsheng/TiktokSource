package X;

import Y.ACListenerS24S0200000_11;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489160J0d extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "record_problem";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.RecordProblemMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    public final boolean LIZ() {
        return ((FeedbackLogHandler) getAppContext().getService(FeedbackLogHandler.class)).getSwitch();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final void onMenuShow() {
        Drawable drawable;
        String string;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        C0JJY c0jjy = this.a;
        if (LIZ()) {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f084823);
        } else {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f084832);
        }
        c0jjy.setIcon(drawable);
        C0JJY c0jjy2 = this.a;
        if (LIZ()) {
            string = hostApplication.getString(R.string.__res_0x7f115995);
        } else {
            string = hostApplication.getString(R.string.__res_0x7f115a74);
        }
        c0jjy2.setLabel(string);
        super.onMenuShow();
    }

    public C489160J0d(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        Drawable drawable;
        String string;
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        C0JJY c0jjy = new C0JJY(currentActivity, menuItemStyle);
        this.a = c0jjy;
        if (LIZ()) {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f084823);
        } else {
            drawable = ResUtils.getDrawable(R.drawable.__res_0x7f084832);
        }
        c0jjy.setIcon(drawable);
        C0JJY c0jjy2 = this.a;
        Context context = this.applicationContext;
        if (LIZ()) {
            string = context.getString(R.string.__res_0x7f115995);
        } else {
            string = context.getString(R.string.__res_0x7f115a74);
        }
        c0jjy2.setLabel(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS24S0200000_11(this, bdpAppContext, 9));
        if (getAppContext().getAppInfo().isLocalTest() && ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).enableUploadFeedback()) {
            this.a.setVisibility(0);
        } else {
            this.a.setVisibility(8);
        }
    }
}
