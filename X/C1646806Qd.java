package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1646806Qd implements C078W {
    public long a;
    public View b;
    public boolean c;
    public DataCenter d;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LIZ() {
        if (C18561078q.LIZ(this.d) && C18561078q.LIZIZ()) {
            if (this.c) {
                View view = this.b;
                if (view != null) {
                    view.setBackgroundResource(R.drawable.__res_0x7f0868ce);
                    return;
                }
                return;
            }
            View view2 = this.b;
            if (view2 == null) {
                return;
            }
            view2.setBackgroundResource(R.drawable.__res_0x7f0868cc);
            return;
        }
        if (this.c) {
            View view3 = this.b;
            if (view3 == null) {
                return;
            }
            view3.setBackgroundResource(R.drawable.__res_0x7f0868cd);
            return;
        }
        View view4 = this.b;
        if (view4 == null) {
            return;
        }
        view4.setBackgroundResource(R.drawable.__res_0x7f0868cb);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1646806Qd.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.d = dataCenter;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_GUEST_SETTING;
        Boolean boolLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        this.c = boolLIZ.booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] ToolbarAudioSubtitleBehavior#onLoad(), guest setting is ");
        sb.append(pluginProperty.LIZ());
        ALogger.i("ToolbarAudioSubtitleBehavior", StringBuilderCache.release(sb));
        LIZ();
    }

    public static void LIZIZ(C1646806Qd c1646806Qd, View view) {
        int i;
        String simpleName;
        c1646806Qd.getClass();
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).audioSubtitleOpen()) {
            ToastUtil.centerToast(R.string.__res_0x7f11907e);
        } else if (System.currentTimeMillis() - c1646806Qd.a < PageSessionHandleDelay.DEFAULT) {
            ToastUtil.centerToast(R.string.__res_0x7f119083);
        } else {
            c1646806Qd.a = System.currentTimeMillis();
            c1646806Qd.c = !c1646806Qd.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[AudioSubtitle] ToolbarAudioSubtitleBehavior#onClick(), guest setting is ");
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_GUEST_SETTING;
            sb.append(pluginProperty.LIZ());
            sb.append(" to ");
            sb.append(c1646806Qd.c);
            ALogger.i("ToolbarAudioSubtitleBehavior", StringBuilderCache.release(sb));
            C289910BHu.LJ(pluginProperty, Boolean.valueOf(c1646806Qd.c));
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                iInteractService.guestAudioSubtitleSwitchSetting(c1646806Qd.c);
            }
            c1646806Qd.LIZ();
            if (c1646806Qd.c) {
                i = R.string.__res_0x7f119082;
            } else {
                i = R.string.__res_0x7f119081;
            }
            ToastUtil.centerToast(i);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(c1646806Qd.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAudioSubtitleBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAudioSubtitleBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
