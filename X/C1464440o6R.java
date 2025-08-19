package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.xplay.XplayMainService;
import com.bytedance.android.live.broadcastgame.xplay.littlewindow.XplayLittleWindowService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.OpenGameLocalUsageRecord;
import com.bytedance.android.livesdk.config.OpenGameLocalUsageRecordKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464440o6R implements C07VH, InterfaceC1467010oAa {
    public final C1464610o6i a;
    public final C1461840o2F b;
    public final XplayMainService c;
    public final XplayLittleWindowService d;
    public final C1461970o2S e;
    public final CompositeDisposable f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.clear();
    }

    @Override // X.InterfaceC1467010oAa
    public final void launch() {
        String secUid;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl1;
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        InterfaceC1162204Zt<Room> room;
        Room value;
        User owner;
        C1464310o6E c1464310o6E = this.a.LJII;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (owner = value.getOwner()) == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        if (secUid.length() > 0) {
            PluginProperty<HashMap<String, List<OpenGameLocalUsageRecord>>> pluginProperty = LivePluginProperties.LIVE_OPEN_GAME_LOCAL_USAGE_RECORD_LIST;
            List<OpenGameLocalUsageRecord> arrayList = pluginProperty.LIZ().get(secUid);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            OpenGameLocalUsageRecordKt.record(arrayList, new OpenGameLocalUsageRecord(c1464310o6E.LIZIZ, c1464310o6E.LJIIIIZZ));
            HashMap<String, List<OpenGameLocalUsageRecord>> mapLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
            mapLIZ.put(secUid, arrayList);
            HashMap<String, List<OpenGameLocalUsageRecord>> mapLIZ2 = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ2, "getValue(...)");
            mapLIZ2.put(secUid, arrayList);
        }
        String appId = c1464310o6E.LIZIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        InteractGameLocalStatusUtils.LIZJ(Constants.APP_ID, appId);
        C1466870oAM c1466870oAM = this.a.LJII.LJIIJJI;
        if (c1466870oAM != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1466870oAM.LIZIZ());
            sb.append("###");
            sb.append(c1466870oAM.LIZ());
            String gameId = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            gameId.toString();
            InteractGameLocalStatusUtils.LIZJ("xplay_game_id", gameId);
        }
        String liveScene = String.valueOf(this.b.Zk1().getValue().getSceneId());
        Intrinsics.checkNotNullParameter(liveScene, "liveScene");
        InteractGameLocalStatusUtils.LIZJ("live_scene", liveScene);
        RxUtilKt.LIZIZ(this.b.Zk1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(153), 315)), this.f);
        InteractGameLocalStatusUtils.LIZJ("open_app_status", String.valueOf(1L));
        if (C1464450o6S.LIZ.getValue().booleanValue()) {
            ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).notifyLowPriorityDownloadTask(Boolean.FALSE);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        InteractID interactID = InteractID.SonicMiniGame;
        sb2.append(interactID.getValue());
        sb2.append('_');
        sb2.append(this.a.LJII.LIZJ);
        sb2.append('_');
        sb2.append(this.a.LJII.LIZLLL);
        String strRelease = StringBuilderCache.release(sb2);
        RxBus.LIZJ().LIZ(new C1463170o4O(strRelease, null, true, true, 2));
        C1461840o2F c1461840o2F = this.b;
        ((InterfaceC1162304Zu) c1461840o2F.d.LIZ(c1461840o2F, C1461840o2F.j[2])).setValue(strRelease);
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null) {
            C1464310o6E c1464310o6E2 = this.a.LJII;
            C1460750o0U c1460750o0U = new C1460750o0U(c1464310o6E2.LIZIZ, c1464310o6E2.LIZJ, interactID);
            String str = this.a.LJII.LJ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1460750o0U.LIZLLL = str;
            interfaceC1162704ZyBl1.setValue(c1460750o0U);
        }
        InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ2 != null && (interfaceC1162704ZyEl1 = interactGameContextLIZJ2.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(new C1465070o7S(false, false, true, 3));
        }
        InteractGameContext interactGameContextLIZJ3 = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ3 != null && (interfaceC1162204ZtGl1 = interactGameContextLIZJ3.gl1()) != null) {
            interfaceC1162204ZtGl1.setValue(Boolean.TRUE);
        }
        C1465310o7q.LJFF("XplayLaunchService", "on lifecycle: onStart");
        this.c.LIZ();
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null && (interfaceC1162204ZtBl1 = c0qfpLIZ.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(Boolean.TRUE);
        }
        DataCenter dataCenter = this.a.LJIIIIZZ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("xplay_run_status_change", Boolean.TRUE);
        }
        C1461970o2S c1461970o2S = this.e;
        if (c1461970o2S.c.Zk1().getValue() == XplayScene.Video) {
            c1461970o2S.LIZIZ();
        }
        c1461970o2S.LIZJ();
        this.d.LIZ();
    }

    public C1464440o6R(C1464610o6i newEnv, C1461840o2F xplayInternalContext, XplayMainService xplayMainService, XplayLittleWindowService xplayLittleWindowService, C1461970o2S xplayContainerService) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(xplayMainService, "xplayMainService");
        Intrinsics.checkNotNullParameter(xplayLittleWindowService, "xplayLittleWindowService");
        Intrinsics.checkNotNullParameter(xplayContainerService, "xplayContainerService");
        this.a = newEnv;
        this.b = xplayInternalContext;
        this.c = xplayMainService;
        this.d = xplayLittleWindowService;
        this.e = xplayContainerService;
        this.f = new CompositeDisposable();
    }
}
