package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07RJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07RJ extends C07RL implements View.OnClickListener {
    public final Context o;
    public final InterfaceC1950507dk p;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, C07RJ.class.getName());
            LIZJ(this, view);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C07RJ(Context context, InterfaceC1950507dk ability) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2de);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2df);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        super(strLJJIII, strLJJIII2, !LivePluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_FIRST_SHOW.LIZ().booleanValue());
        this.o = context;
        this.p = ability;
        this.n = this;
    }

    public static void LIZJ(C07RJ c07rj, View view) {
        String simpleName;
        c07rj.p.dismissDialog();
        IAudioSubtitleContent iAudioSubtitleContentLIZ = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ();
        if (iAudioSubtitleContentLIZ != null) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).openLinkmicSubtitleSettingDialog(c07rj.o, "more", iAudioSubtitleContentLIZ);
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_FIRST_SHOW;
        if (!pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c07rj.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.set.LinkmicSubtitleAnchorSettingV2", "com_bytedance_android_livesdk_chatroom_ui_setting_LinkmicSubtitleAnchorSettingV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
