package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.admin.prompt.PrompterDataContext;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.PrompterDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.Panel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06RM extends C06RS implements C078W {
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

    @Override // X.C06RS
    public final Panel LIZIZ() {
        return Panel.MORE;
    }

    @Override // X.C078W
    public final RedDot q() {
        return C1770006pj.LJIIJJI;
    }

    public C06RM() {
        super(ToolbarButton.PROMPT, new C06RL(C06RM.class));
    }

    @Override // X.C06RS
    public final boolean LIZLLL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJJJZI;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtLJJJJZI = roomContextLIZLLL.LJJJJZI()) != null && interfaceC1162204ZtLJJJJZI.getValue().booleanValue()) {
            C1783606rv c1783606rv = C1783506ru.d;
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJIIL;
            c1783606rv.getClass();
            if (C1783606rv.LIZIZ(liveRoomPermission)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_show_admin_prompt_red_dot_");
        sb.append(currentUserIdStr);
        PluginProperty pluginProperty = new PluginProperty(StringBuilderCache.release(sb), Boolean.FALSE);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showRedDot: ");
        T tLIZ = pluginProperty.LIZ();
        Boolean bool = Boolean.TRUE;
        sb2.append(!Intrinsics.areEqual(tLIZ, bool));
        StringBuilderCache.release(sb2);
        return !Intrinsics.areEqual(pluginProperty.LIZ(), bool);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, C06RM.class.getName());
            LJ(this, view);
        }
    }

    public final void LJFF(String str) {
        InterfaceC1162204Zt<User> user;
        User value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (user = roomContextLIZLLL.getUser()) != null && (value = user.getValue()) != null) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            PrompterDataContext.f.getClass();
            Map<String, String> mapLIZIZ = C066Z.LIZIZ(value);
            mapLIZIZ.put("action_type", str);
            iLiveLoggerLIZLLL.sendLogAsync("livesdk_prompter_button", mapLIZIZ, Room.class, C274780Aj3.class);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        LJFF("show");
    }

    public static void LJ(C06RM c06rm, View v) {
        FragmentActivity fragmentActivity;
        c06rm.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_show_admin_prompt_red_dot_");
        sb.append(currentUserIdStr);
        C289910BHu.LJ(new PluginProperty(StringBuilderCache.release(sb), Boolean.FALSE), Boolean.TRUE);
        c06rm.LJFF("click");
        Activity activityLIZ = C1901330zT6.LIZ(v.getContext());
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
            PrompterDialog prompterDialog = new PrompterDialog();
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            prompterDialog.show(supportFragmentManager, C06RM.class.getSimpleName());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c06rm.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarPrompterBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarPrompterBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
