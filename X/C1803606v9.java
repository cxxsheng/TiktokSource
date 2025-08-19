package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06v9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1803606v9 implements C078W {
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

    public final DataCenter LIZIZ() {
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            return dataCenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
        return null;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        DataCenter dataCenterLIZIZ;
        if (this.a != null) {
            dataCenterLIZIZ = LIZIZ();
        } else {
            dataCenterLIZIZ = null;
        }
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenterLIZIZ);
        if (roomContextLIZ != null && roomContextLIZ.Fo1()) {
            return false;
        }
        Boolean boolLIZ = LivePluginProperties.RED_DOT_HAS_SHOWN_COMMENT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1803606v9.class.getName());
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

    public static void LIZ(C1803606v9 c1803606v9, View view) {
        C1575390qzO c1575390qzO;
        String str;
        c1803606v9.getClass();
        HashMap map = new HashMap();
        String simpleName = null;
        if (C1654106Sy.LIZ.getValue().booleanValue()) {
            map.put("event_page", "interact");
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenterLIZIZ = c1803606v9.LIZIZ();
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenterLIZIZ);
            if (roomContextLIZ != null && roomContextLIZ.cm1().getValue().intValue() >= 5) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("live_status", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_comment_click", map, Room.class, C274780Aj3.class);
        } else {
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_comment_click", C1162804Zz.LIZ(c1803606v9.LIZIZ(), null), Room.class);
        }
        if (ChatChannelUtils.LJIIL(C04YG.LIZLLL(RoomContext.R9, c1803606v9.LIZIZ(), 0L, 2), c1803606v9.LIZIZ())) {
            c1575390qzO = new C1575390qzO();
            c1575390qzO.LJIIJJI = OpenInputSource.AnchorInteractivityPanel;
            c1575390qzO.LJIIL = 1;
        } else {
            c1575390qzO = new C1575390qzO();
            c1575390qzO.LJIIJJI = OpenInputSource.AnchorInteractivityPanel;
        }
        c1803606v9.LIZIZ().lambda$put$1("cmd_wanna_send_message", c1575390qzO);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.RED_DOT_HAS_SHOWN_COMMENT;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1803606v9.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarCommentBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarCommentBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
