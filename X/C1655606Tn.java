package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1655606Tn implements C078W {
    public final Context a;
    public final DataCenter b;
    public final CompositeDisposable c;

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

    public final HashMap<String, String> LIZIZ() {
        String ownerUserIdString;
        String str;
        User owner;
        String idStr = null;
        Room room = (Room) this.b.get("data_room", (String) null);
        HashMap<String, String> map = new HashMap<>();
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map.put("anchor_id", String.valueOf(ownerUserIdString));
        if (room != null) {
            idStr = room.getIdStr();
        }
        map.put("room_id", String.valueOf(idStr));
        map.put("enter_from_merge", String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_from_merge")));
        map.put("enter_method", String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_method")));
        map.put("event_page", "live_detail");
        map.put("request_page", "more");
        if (room != null && (owner = room.getOwner()) != null && owner.isFollowing()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fans", str);
        map.put("share_to_story_type", "live_room");
        return map;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1655606Tn.class.getName());
            LIZ(this, view);
        }
    }

    public C1655606Tn(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        this.c = new CompositeDisposable();
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.c.clear();
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        C2359291HGy.LIZLLL().sendLog("livesdk_share_to_diary_show", LIZIZ(), new C274780Aj3(), Room.class);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap<String, String> mapLIZIZ = LIZIZ();
        mapLIZIZ.put("escape_prefix_check", ProfileManager.VERSION);
        iLiveLoggerLIZLLL.sendLog("show_share_to_diary", mapLIZIZ, new C274780Aj3(), Room.class);
    }

    public static void LIZ(final C1655606Tn c1655606Tn, View view) {
        c1655606Tn.getClass();
        String simpleName = null;
        if (C0C7H.LJIIJ().LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f11af45);
        } else {
            Room room = (Room) c1655606Tn.b.get("data_room");
            Map<String, String> map = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap();
            if (LivePlatformPlayerManager.getCurrentClient() == null) {
                ALogger.e("ToolbarShareToDailyBehavior", "LivePlatformPlayerManager currentClient is null");
            } else {
                ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
                C1873907Fm c1873907Fm = new C1873907Fm(null);
                C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(room);
                c20675715oeBuildUponRoom.LIZ = "share_to_story";
                c20675715oeBuildUponRoom.LLI = new WeakReference<>(LivePlatformPlayerManager.getCurrentClient());
                c20675715oeBuildUponRoom.LJLJL = map.get("enter_from_merge");
                c20675715oeBuildUponRoom.LJLJJL = map.get("enter_method");
                c20675715oeBuildUponRoom.LJLJJLL = "more";
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() > 0 || (room != null && room.getLiveRoomMode() == LiveRoomMode.Audio.getValue())) {
                    c20675715oeBuildUponRoom.LJLLL = false;
                }
                c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
                c1873907Fm.LIZIZ = C1295704vQ.LIZ(c1655606Tn.a);
                iLiveShareService.share(c1873907Fm.LIZ(), "ToolbarShareToDailyBehavior", LiveShareType.SHARE_DIRECT, new C1483850obk() { // from class: X.06To
                    @Override // X.C1483850obk, X.C14NT
                    public final void onSuccess(String str, String str2) {
                        LIZIZ(str, str2, null);
                    }

                    @Override // X.C1483850obk, X.InterfaceC1440310nTW
                    public final void LIZIZ(String str, String str2, Map<String, List<String>> map2) {
                        String ownerUserIdString;
                        String idStr = null;
                        Room room2 = (Room) this.LIZ.b.get("data_room", (String) null);
                        HashMap map3 = new HashMap();
                        if (room2 != null) {
                            ownerUserIdString = room2.getOwnerUserIdString();
                        } else {
                            ownerUserIdString = null;
                        }
                        map3.put("anchor_id", String.valueOf(ownerUserIdString));
                        if (room2 != null) {
                            idStr = room2.getIdStr();
                        }
                        map3.put("room_id", String.valueOf(idStr));
                        map3.put("enter_from", String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_from_merge")));
                        map3.put("enter_method", String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_method")));
                        map3.put("share_platform", String.valueOf(str));
                        C2359291HGy.LIZLLL().sendLogNoPrefix("livesdk_share", map3, new C274780Aj3(), Room.class);
                    }
                });
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap<String, String> mapLIZIZ = c1655606Tn.LIZIZ();
                mapLIZIZ.put("escape_prefix_check", ProfileManager.VERSION);
                mapLIZIZ.put("enter_from", String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_from_merge")));
                ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).cacheMob(c1655606Tn.a, mapLIZIZ);
                iLiveLoggerLIZLLL.sendLog("click_share_to_diary", mapLIZIZ, new C274780Aj3(), Room.class);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1655606Tn.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarShareToDailyBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarShareToDailyBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
