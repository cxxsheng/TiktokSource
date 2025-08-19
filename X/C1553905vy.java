package X;

import Y.AObserverS237S0100000_3;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.LimitTimeShieldController;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.RoomCreateStatusHelper;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1553905vy extends RoomManageWidget {
    public RoomCreateStatusHelper l;

    /* renamed from: m, reason: collision with root package name */
    public LimitTimeShieldController f1195m;

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget, X.InterfaceC1570205yb
    public final void stopLive() {
        LimitTimeShieldController limitTimeShieldController = this.f1195m;
        if (limitTimeShieldController != null) {
            limitTimeShieldController.LIZ();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        RoomCreateStatusHelper roomCreateStatusHelper = this.l;
        if (roomCreateStatusHelper != null) {
            roomCreateStatusHelper.a = RoomCreateStatusHelper.RoomStatus.DESTROY_INTERACTION_FRAGMENT;
        }
        this.l = null;
        this.f1195m = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void Dh() {
        Room room = getRoom();
        if (room == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PluginProperty<Long> pluginProperty = LivePluginProperties.CURRENT_ROOM_START_TIME;
        Long lLIZ = pluginProperty.LIZ();
        if (room.getId() > 0) {
            long id = room.getId();
            Long lLIZ2 = LivePluginProperties.CURRENT_ROOM_ID.LIZ();
            if (lLIZ2 != null && id == lLIZ2.longValue() && lLIZ.longValue() > 0 && lLIZ.longValue() < jElapsedRealtime) {
                return;
            }
        }
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.CURRENT_ROOM_ID;
        Long lValueOf = Long.valueOf(room.getId());
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, lValueOf);
        Long lValueOf2 = Long.valueOf(jElapsedRealtime);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String idString;
        String strChangeMode2String;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        Bundle bundleD70;
        DataCenter dataCenter;
        InterfaceC1540405tn interfaceC1540405tn;
        FragmentActivity fragmentActivityIi;
        super.onCreate();
        if (C1554005vz.LIZ.getValue().booleanValue() && (interfaceC1540405tn = this.a) != null && (fragmentActivityIi = interfaceC1540405tn.ii()) != null) {
            RoomCreateStatusHelper roomCreateStatusHelper = (RoomCreateStatusHelper) ViewModelProviders.of(fragmentActivityIi).get(RoomCreateStatusHelper.class);
            this.l = roomCreateStatusHelper;
            if (roomCreateStatusHelper != null) {
                roomCreateStatusHelper.a = RoomCreateStatusHelper.RoomStatus.CREATE_INTERACTION_FRAGMENT;
            }
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && (bundleD70 = interfaceC1540405tn2.D70()) != null && bundleD70.getBoolean("data_live_has_continue_room_data", false) && (dataCenter = this.dataCenter) != null) {
            dataCenter.observe("cmd_anchor_broadcast_start", new AObserverS237S0100000_3(this, 28));
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUser = interfaceC1485280oe3User.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            idString = "0";
        }
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_LAST_START_LIVE_UID;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, idString);
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            Integer num = (Integer) dataCenter2.get("data_link_state", (String) 0);
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                Intrinsics.checkNotNull(num);
                strChangeMode2String = iInteractService.changeMode2String(num.intValue());
            } else {
                strChangeMode2String = "";
            }
            PluginProperty<String> pluginProperty2 = LivePluginProperties.LIVE_LAST_START_LIVE_SCENE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, strChangeMode2String);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void wh(String str) {
        xh("control_message_action_end", 0, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void vh(ControlMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f = false;
        AbstractC1554105w0 abstractC1554105w0Jg = Jg();
        if (abstractC1554105w0Jg != null) {
            abstractC1554105w0Jg.LIZIZ(2);
        }
        Room room = getRoom();
        if (room != null && !C1553705vw.LIZ(room, getMiddlewareRoomContext()) && room.getMosaicStatus() == 0) {
            UIUtils.setViewVisibility(this.c, 8);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void Kg(C1481430oXq remindMessage) {
        FragmentActivity fragmentActivityIi;
        IRoomOthersData roomOthers;
        Intrinsics.checkNotNullParameter(remindMessage, "remindMessage");
        Room room = getRoom();
        if (room == null) {
            return;
        }
        this.dataCenter.lambda$put$1("cmd_force_close_linkin", Boolean.TRUE);
        C1551605vb c1551605vb = C1551605vb.LIZ;
        if (c1551605vb.getValue().LIZLLL() && room.getRoomOthers() != null && remindMessage.c >= 2 && remindMessage.b == 2 && (roomOthers = room.getRoomOthers()) != null) {
            roomOthers.setMV(2L);
        }
        room.setMosaicStatus(1);
        if (remindMessage.o <= 0) {
            AbstractC1554105w0 abstractC1554105w0Jg = Jg();
            if (abstractC1554105w0Jg != null) {
                abstractC1554105w0Jg.LIZ(remindMessage);
                return;
            }
            return;
        }
        try {
            if (c1551605vb.getValue().LIZLLL() && remindMessage.c >= 2 && remindMessage.b == 2 && !TextUtils.isEmpty(remindMessage.d)) {
                Uri.Builder builderBuildUpon = Uri.parse(remindMessage.d).buildUpon();
                if (!TextUtils.isEmpty(remindMessage.e)) {
                    builderBuildUpon.appendQueryParameter("mega_object", remindMessage.e);
                }
                IService service = ServiceManager.getService(ILiveActionHandler.class);
                Intrinsics.checkNotNull(service);
                ((ILiveActionHandler) service).handle(getContext(), builderBuildUpon.build().toString());
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.w.AnchorRoomManageWidget", "hlimtishi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLimitTimeShied: ");
            sb.append(e.getMessage());
            ALogger.e("RoomManageWidget", StringBuilderCache.release(sb));
        }
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            fragmentActivityIi = interfaceC1540405tn.ii();
        } else {
            fragmentActivityIi = null;
        }
        Room room2 = getRoom();
        if (fragmentActivityIi != null && room2 != null) {
            if (this.f1195m == null) {
                this.f1195m = new LimitTimeShieldController(fragmentActivityIi, room2, C1553705vw.LIZ(room2, getMiddlewareRoomContext()));
            }
            LimitTimeShieldController limitTimeShieldController = this.f1195m;
            if (limitTimeShieldController != null) {
                limitTimeShieldController.LIZJ(remindMessage);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.room.RoomManageWidget
    public final void xh(String end_type, int i, String str) {
        C061U c061uLIZ;
        Intrinsics.checkNotNullParameter(end_type, "end_type");
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && (c061uLIZ = C1539905ti.LIZ(interfaceC1540405tn)) != null) {
            c061uLIZ.reportLiveEndMonitor(end_type, 0, str);
        }
    }
}
