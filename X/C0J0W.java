package X;

import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J0W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0W extends AbstractC489280J0p<BdpAppContext> implements View.OnClickListener {
    public C0JJY a;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "cloud_quality";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.CloudQualitySettingMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0J0W.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0J0W(BdpAppContext appContext, MenuItemStyle style) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(style, "style");
        initView(appContext, style);
    }

    public static void LIZ(C0J0W c0j0w, View view) {
        String simpleName;
        ((CloudMiniGameUIService) c0j0w.getAppContext().getService(CloudMiniGameUIService.class)).showCloudQualitySettingDialog();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0j0w.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.CloudQualitySettingMenuItem", "com_minigame_merge_miniapp_titlemenu_item_CloudQualitySettingMenuItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        if (bdpAppContext != null && bdpAppContext.getCurrentActivity() != null) {
            C0JJY c0jjy = new C0JJY(bdpAppContext.getCurrentActivity(), menuItemStyle);
            c0jjy.setIcon(AppCompatResources.getDrawable(this.applicationContext, R.drawable.__res_0x7f0845bd));
            c0jjy.setLabel("画质设置");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0jjy, this);
            addEvent(c0jjy, "mp_more_selected_btn_show", MenuItemEventType.CLOUD_QUALITY.getTypeName());
            this.a = c0jjy;
            String appId = bdpAppContext.getAppInfo().getAppId();
            if (appId != null && !TextUtils.isEmpty(appId) && bdpAppContext.getAppInfo().isCloudNormalGame()) {
                C0JJY c0jjy2 = this.a;
                if (c0jjy2 != null) {
                    c0jjy2.setVisibility(0);
                    return;
                }
                return;
            }
            C0JJY c0jjy3 = this.a;
            if (c0jjy3 == null) {
                return;
            }
            c0jjy3.setVisibility(8);
        }
    }
}
