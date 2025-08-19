package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.core.IRoomLogService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.04RX, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04RX implements InterfaceC1139504Ra, ITrackData {
    public final RoomSession a;
    public final String b;

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.b9000.a2100";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return true;
    }

    public C04RX(RoomSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
        this.b = "";
    }

    @Override // X.InterfaceC1139504Ra
    public final void Yc(final C1139604Rb chain) {
        Room room;
        Object obj;
        int i;
        Room room2;
        Pair<Integer, Integer> pair;
        View view;
        ViewGroup viewGroup;
        RoomSession roomSession;
        DataCenter dataCenter;
        int i2;
        Boolean bool;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if ((chain.LIZJ instanceof EndReason.LIVE_END) && (room = this.a.LJLLLLLL) != null && room.isMediaRoom()) {
            Map<String, ? extends Object> map = chain.LJ;
            Object obj2 = null;
            if (map != null) {
                obj = map.get("key_live_end_source");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                obj2 = obj;
            }
            if (obj2 == null) {
                obj2 = "";
            }
            Intrinsics.areEqual(obj2, "sourceLiveEventShowLiveEndDialogValid");
            final IMediaReplayService iMediaReplayService = (IMediaReplayService) ServiceManager.getService(IMediaReplayService.class);
            if (iMediaReplayService == null) {
                chain.LIZ();
                return;
            }
            RoomSession roomSession2 = this.a;
            if (!roomSession2.LJJLIIIJILLIZJL && roomSession2.LJJIJL.invoke() != null) {
                RoomSession roomSession3 = this.a;
                roomSession3.LJJLIIIJILLIZJL = true;
                if (roomSession3.LJLLLLLL != null) {
                    Room room3 = this.a.LJLLLLLL;
                    if (room3 != null && room3.isMediaRoom() && (room2 = this.a.LJLLLLLL) != null && room2.replay) {
                        ILivePlayerClient iLivePlayerClientLJJIJ = this.a.LJJIJ();
                        if (iLivePlayerClientLJJIJ == null || (pair = iLivePlayerClientLJJIJ.getVideoSize()) == null) {
                            pair = new Pair<>(0, 0);
                        }
                        int iIntValue = pair.getFirst().intValue();
                        int iIntValue2 = pair.getSecond().intValue();
                        if (iIntValue2 == 0) {
                            iIntValue2 = 1;
                        }
                        RoomSession roomSession4 = this.a;
                        ILivePlatformPlayer.DefaultImpls.resetPlayer$default(LivePlatformPlayerManager.curRoomPlayer(roomSession4.LJIIL, roomSession4.LJJLIIIIJ), true, false, null, 6, null);
                        DataCenter dataCenter2 = this.a.LJI;
                        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_portrait", (String) Boolean.TRUE)) != null && !bool.booleanValue()) {
                            this.a.LJ.LJIL.setValue(Boolean.TRUE);
                            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("live end cause to hide interaction; id");
                            sb.append(this.a.LJIIL);
                            String strRelease = StringBuilderCache.release(sb);
                            liveTraceLoggerInst.getClass();
                            AbstractC212611182c.LIZ("ttlive_room_exit", strRelease);
                            RxBus.LIZJ().LIZ(new C1139804Rd(1));
                        }
                        C04RV c04rv = new C04RV();
                        c04rv.LIZ = "";
                        Intrinsics.areEqual(this.b, "fromExisting");
                        Intrinsics.areEqual(this.b, "fromExisting");
                        Fragment fragmentInvoke = this.a.LJJIJL.invoke();
                        if (fragmentInvoke == null || (view = fragmentInvoke.getView()) == null || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qop)) == null || (dataCenter = (roomSession = this.a).LJI) == null) {
                            return;
                        }
                        IRoomLogService iRoomLogService = roomSession.LIZJ;
                        if (iRoomLogService != null) {
                            String str = c04rv.LIZ;
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                i2 = 5;
                            } else {
                                i2 = 6;
                            }
                            iRoomLogService.logFull(this, "media replay ending", 1, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("endMedia", Integer.valueOf(i2))));
                        }
                        iMediaReplayService.startReplay(viewGroup, (iIntValue / 1.0f) / iIntValue2, dataCenter, c04rv, this.a.LJLLL);
                        return;
                    }
                    chain.LIZ();
                    return;
                }
                RoomSession roomSession5 = this.a;
                long j = roomSession5.LJIIL;
                Fragment fragmentInvoke2 = roomSession5.LJJIJL.invoke();
                Intrinsics.checkNotNull(fragmentInvoke2);
                iMediaReplayService.checkReplay(j, fragmentInvoke2, new C04RZ(chain, iMediaReplayService) { // from class: X.04RY
                    public final /* synthetic */ IMediaReplayService LIZ;

                    {
                        this.LIZ = iMediaReplayService;
                    }
                });
                return;
            }
            RoomSession roomSession6 = this.a;
            IRoomLogService iRoomLogService2 = roomSession6.LIZJ;
            if (iRoomLogService2 != null) {
                if (roomSession6.LJJLIIIJILLIZJL) {
                    i = 2;
                } else {
                    i = 3;
                }
                iRoomLogService2.logFull(this, "media replay ending", 1, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("endMedia", Integer.valueOf(i))));
            }
            chain.LIZ();
            return;
        }
        chain.LIZ();
    }
}
