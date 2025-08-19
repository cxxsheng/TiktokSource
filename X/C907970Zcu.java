package X;

import android.os.SystemClock;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewLandScapeUtils;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907970Zcu {
    public final DataCenter LIZ;
    public final boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;

    public final void LJFF() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.LIZJ = jElapsedRealtime;
        this.LJI = jElapsedRealtime;
    }

    public final void LJ() {
        if (this.LIZJ > 0 && this.LJ) {
            this.LIZLLL += SystemClock.elapsedRealtime() - this.LIZJ;
            this.LIZJ = 0L;
        }
        if (this.LJI > 0 && this.LJ) {
            this.LJFF += SystemClock.elapsedRealtime() - this.LJI;
            this.LJI = 0L;
        }
    }

    public final void LJI() {
        Room roomPn1;
        if (this.LIZJ > 0) {
            LJ();
        }
        if (this.LIZLLL > 0) {
            if (this.LIZIZ) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2);
                if (roomContextLIZLLL != null) {
                    roomPn1 = roomContextLIZLLL.pn1();
                } else {
                    roomPn1 = null;
                }
                if (!C1884107Jk.LIZIZ(roomPn1)) {
                    this.LIZJ = 0L;
                    this.LIZLLL = 0L;
                    return;
                }
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(this.LIZLLL));
                map.put("vr_type", VrUtils.LJIIJ());
                map.put("is_vr_machine", VrUtils.LJIIJJI(this.LIZ));
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
                if (interfaceC1876707GoLJIIJJI != null) {
                    interfaceC1876707GoLJIIJJI.LJJ(this.LIZ, map);
                }
                iLiveLoggerLIZLLL.sendLog("live_machine_play_time", map, new C274780Aj3(), Room.class, LiveShareLog.class);
            } else {
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2);
                if (roomContextLIZLLL2 != null && roomContextLIZLLL2.LLFZ()) {
                    ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
                    HashMap map2 = new HashMap();
                    map2.put("duration", String.valueOf(this.LIZLLL));
                    map2.put("vr_type", VrUtils.LJIIJ());
                    map2.put("is_vr_machine", VrUtils.LJIIJJI(this.LIZ));
                    InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
                    if (interfaceC1876707GoLJIIJJI2 != null) {
                        interfaceC1876707GoLJIIJJI2.LJJ(this.LIZ, map2);
                    }
                    iLiveLoggerLIZLLL2.sendLog("livesdk_live_duration_all_reject_pause", map2, new C274780Aj3(), Room.class, LiveShareLog.class);
                }
            }
            if (!this.LIZIZ) {
                LIZIZ(null);
            }
            this.LIZJ = 0L;
            this.LIZLLL = 0L;
        }
    }

    public final void LIZLLL(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.LIZJ = jElapsedRealtime;
        this.LJ = true;
        this.LJI = jElapsedRealtime;
        LJII(this, null, j, 1);
    }

    public final void LIZIZ(Integer num) {
        if (this.LJI > 0 && this.LJ) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.LJFF += jElapsedRealtime - this.LJI;
            this.LJI = jElapsedRealtime;
        }
        if (this.LJFF > 0) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2);
            if (roomContextLIZLLL != null && roomContextLIZLLL.x2()) {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(this.LJFF));
                iLiveLoggerLIZLLL.sendLog("livesdk_live_landscape_and_portrait_play_duration", map, new C274780Aj3(), Room.class);
            } else if ((num != null && num.intValue() == 0) || OrientationUtils.LJIIL()) {
                LIZJ(-1, C1875507Gc.LIZIZ(null));
            }
            this.LJII = 0L;
            this.LJFF = 0L;
        }
    }

    public C907970Zcu(DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = z;
    }

    public final void LIZJ(int i, String str) {
        Long lValueOf;
        String str2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (this.LJI > 0 && this.LJ) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.LJFF += jElapsedRealtime - this.LJI;
            this.LJI = jElapsedRealtime;
        }
        long j = this.LJFF;
        long j2 = this.LJII;
        long j3 = j - j2;
        this.LJII = j2 + j3;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ, 0L, 2);
        Long lValueOf2 = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        C279790Ar8.h.getClass();
        C279790Ar8 c279790Ar8LIZ = C1138404Qp.LIZ();
        if (c279790Ar8LIZ != null) {
            lValueOf2 = Long.valueOf(c279790Ar8LIZ.d);
        }
        boolean z = !Intrinsics.areEqual(lValueOf, lValueOf2);
        if (i == -1) {
            if (C1875507Gc.LJFF()) {
                i = 1;
            } else {
                i = 0;
            }
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("duration", String.valueOf(j3));
        pairArr[1] = TuplesKt.to("picture_type", str);
        if (C1875507Gc.LJ) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[2] = TuplesKt.to("is_hand_big", str2);
        pairArr[3] = TuplesKt.to("is_sandwich", String.valueOf(i));
        LIZ("livesdk_picture_fit_live_duration", MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(pairArr), C281240AtT.LIZIZ()), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r16, java.util.Map r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C907970Zcu.LIZ(java.lang.String, java.util.Map, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII(C907970Zcu c907970Zcu, Boolean bool, long j, int i) {
        boolean z;
        boolean zLJIIL;
        int iCl1;
        HashMap map;
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        ILivePlatformPlayer iLivePlatformPlayer;
        AbstractC904960ZVj abstractC904960ZVjLJJLIIIJILLIZJL;
        StreamUrl streamUrl;
        List<LiveCoreSDKData.Quality> qualityList;
        String str6;
        LiveCoreSDKData.Quality quality = null;
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        c907970Zcu.getClass();
        boolean z2 = true;
        if (SystemClock.elapsedRealtime() - c907970Zcu.LJIIIIZZ > 500) {
            z = true;
        } else {
            z = false;
        }
        if (bool != null) {
            zLJIIL = bool.booleanValue();
        } else {
            zLJIIL = OrientationUtils.LJIIL();
        }
        if (z && !c907970Zcu.LIZIZ) {
            if (zLJIIL || PreviewLandScapeUtils.INSTANCE.getLandscapePlayMob()) {
                c907970Zcu.LJIIIIZZ = SystemClock.elapsedRealtime();
                C279790Ar8.h.getClass();
                C279790Ar8 c279790Ar8LIZ = C1138404Qp.LIZ();
                if (c279790Ar8LIZ != null) {
                    iCl1 = c279790Ar8LIZ.cl1();
                } else {
                    iCl1 = 0;
                }
                if (j != 0) {
                    map = MapsKt__MapsKt.hashMapOf(TuplesKt.to("room_id", String.valueOf(j)));
                } else {
                    map = new HashMap();
                }
                PreviewLandScapeUtils previewLandScapeUtils = PreviewLandScapeUtils.INSTANCE;
                if (previewLandScapeUtils.getLandscapePlayMob()) {
                    map.put("landscape_click_page", "preview");
                    previewLandScapeUtils.setLandscapePlayMob(false);
                } else {
                    map.put("landscape_click_page", "live");
                }
                if (C1875507Gc.LJFF()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_sandwich", str);
                ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient != null) {
                    C0ZUV c0zuv = currentClient.context().LJIILIIL;
                    int autoResolutionState = currentClient.getAutoResolutionState();
                    if ((currentClient instanceof ILivePlatformPlayer) && (iLivePlatformPlayer = (ILivePlatformPlayer) currentClient) != null && (abstractC904960ZVjLJJLIIIJILLIZJL = iLivePlatformPlayer.LJJLIIIJILLIZJL()) != null && (streamUrl = abstractC904960ZVjLJJLIIIJILLIZJL.LJJJJZ) != null && (qualityList = streamUrl.getQualityList()) != null) {
                        Iterator<T> it = qualityList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            String str7 = ((LiveCoreSDKData.Quality) next).sdkKey;
                            if (c0zuv != null) {
                                str6 = c0zuv.LIZ;
                            } else {
                                str6 = null;
                            }
                            if (Intrinsics.areEqual(str7, str6)) {
                                quality = next;
                                break;
                            }
                        }
                        quality = quality;
                    }
                    String str8 = "";
                    if (c0zuv == null || (str2 = c0zuv.LIZIZ) == null) {
                        str2 = "";
                    }
                    map.put("resolution_strategy", str2);
                    if (c0zuv == null || (str3 = c0zuv.LIZ) == null) {
                        str3 = "";
                    }
                    map.put("result_sdk_key", str3);
                    if (c0zuv == null || (str4 = c0zuv.LIZJ) == null) {
                        str4 = "";
                    }
                    map.put("strategy_info", str4);
                    map.put("auto_resolution_state", String.valueOf(autoResolutionState));
                    if (quality != null && (str5 = quality.name) != null) {
                        str8 = str5;
                    }
                    map.put("resolution_ui_name", str8);
                    if (quality != null) {
                        i2 = quality.fps;
                    } else {
                        i2 = -1;
                    }
                    map.put("resolution_fps", String.valueOf(i2));
                }
                if (iCl1 == 0) {
                    z2 = false;
                }
                c907970Zcu.LIZ("livesdk_live_landscape_play", map, z2);
            }
        }
    }
}
