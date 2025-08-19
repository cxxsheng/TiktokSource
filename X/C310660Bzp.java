package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarEmojiDialog;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310660Bzp implements C078W {
    public DataCenter a;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C310660Bzp.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = dataCenter;
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.a = null;
    }

    public static void LIZ(C310660Bzp c310660Bzp, View view) {
        Context context;
        DataCenter dataCenter;
        VideoShowMode videoShowModeBl1;
        C311320C2d c311320C2dLIZ;
        c310660Bzp.getClass();
        String simpleName = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ != null && (dataCenter = c310660Bzp.a) != null) {
            boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C310700Bzt.LJ(linkedHashMap, zIsMiddlewareAnchor);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_avatar_entrance_click", linkedHashMap, IRoom.class);
            if (activityLIZ instanceof FragmentActivity) {
                if (LiveInfraPluginProperties.LIVE_KTV_DIGIT_AVATAR_NO_YET_SET.LIZ().booleanValue()) {
                    if (C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 4)) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119b12));
                    } else {
                        C0CGH.LIZ(activityLIZ, ((FragmentActivity) activityLIZ).getSupportFragmentManager(), dataCenter, false, null);
                    }
                } else {
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null) {
                        videoShowModeBl1 = c311320C2dLIZ2.bl1();
                    } else {
                        videoShowModeBl1 = null;
                    }
                    VideoShowMode videoShowMode = VideoShowMode.DIGIT_AVATAR;
                    if (videoShowModeBl1 != videoShowMode && (c311320C2dLIZ = C310650Bzo.LIZ()) != null) {
                        c311320C2dLIZ.ll1(videoShowMode);
                    }
                    if (C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 4)) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119b12));
                    } else {
                        DigitAvatarEmojiDialog.Companion.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DigitAvatarEmojiDialog(activityLIZ, dataCenter, "virtual"));
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c310660Bzp.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.dig6.ToolbarDigitAvatarBehavior", "com_bytedance_android_live_liveinteract_digitavatar_ToolbarDigitAvatarBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
