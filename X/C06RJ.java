package X;

import android.view.View;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.Panel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_GIFT_CLOSE_ANCHOR_BLOCK_SWITCH;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06RJ extends C06RS implements C078W {
    public DataCenter e;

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
        return C1770006pj.LJIILJJIL;
    }

    public C06RJ() {
        super(ToolbarButton.WISH_LIST, new C06RL(C06RJ.class));
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        Boolean bool = Boolean.FALSE;
        return Intrinsics.areEqual(new PluginProperty("toolbar_wish_list_dot_shown", bool).LIZ(), bool);
    }

    @Override // X.C06RS
    public final boolean LIZLLL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJJJJZI;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtLJJJJZI = roomContextLIZLLL.LJJJJZI()) != null && interfaceC1162204ZtLJJJJZI.getValue().booleanValue()) {
            C1783606rv c1783606rv = C1783506ru.d;
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJIILIIL;
            c1783606rv.getClass();
            if (C1783606rv.LIZIZ(liveRoomPermission)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, C06RJ.class.getName());
            LJ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = dataCenter;
    }

    public static void LJ(C06RJ c06rj, View v) {
        boolean zIsAdmin;
        InterfaceC1162204Zt<User> user;
        User value;
        UserAttr userAttr;
        DataCenter dataCenter;
        Room room;
        RoomAuthStatus roomAuthStatus;
        c06rj.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        C289910BHu.LJ(new PluginProperty("toolbar_wish_list_dot_shown", Boolean.FALSE), Boolean.TRUE);
        if (!c06rj.LIZLLL()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b16e);
        } else if (LIVE_GIFT_CLOSE_ANCHOR_BLOCK_SWITCH.INSTANCE.getValue().booleanValue() && (dataCenter = c06rj.e) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (roomAuthStatus = room.mRoomAuthStatus) != null && !roomAuthStatus.enableGift) {
            ToastUtil.centerToast("本场直播不支持送礼");
        } else {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (user = roomContextLIZLLL.getUser()) != null && (value = user.getValue()) != null && (userAttr = value.getUserAttr()) != null) {
                zIsAdmin = userAttr.isAdmin();
            } else {
                zIsAdmin = false;
            }
            String value2 = new SSettingKey<String>() { // from class: X.06RK
            }.getValue();
            Intrinsics.checkNotNull(value2);
            if (value2.length() == 0) {
                ALogger.e("LiveRoomPermission", "empty admin wish list schema");
            } else {
                ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(C1621630sBy.LJI(), C1472005il.LIZ(4, value2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_admin", C279740Ar3.LIZIZ(zIsAdmin)))));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c06rj.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.ToolbarWishListBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_ToolbarWishListBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
