package com.bytedance.android.gamecp.live_impl.utils;

import X.C0PIR;
import X.C1627510sLS;
import X.C183P;
import X.C19647211n9;
import X.C19650311ne;
import X.C19650511ng;
import X.C19693111uY;
import X.C19699211vX;
import X.C19700611vl;
import X.C929920aCJ;
import X.InterfaceC19700111vg;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteCardMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status CANCEL;
        public static final Status CANCEL_V2;
        public static final Status END;
        public static final Status FAIL;
        public static final Status START;
        public static final Status SUCCESS;
        public static final Status WILL_NOT_SHOW;
        public static final Status WILL_SHOW;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("START", 0);
            START = status;
            Status status2 = new Status("SUCCESS", 1);
            SUCCESS = status2;
            Status status3 = new Status("FAIL", 2);
            FAIL = status3;
            Status status4 = new Status("CANCEL", 3);
            CANCEL = status4;
            Status status5 = new Status("END", 4);
            END = status5;
            Status status6 = new Status("WILL_SHOW", 5);
            WILL_SHOW = status6;
            Status status7 = new Status("WILL_NOT_SHOW", 6);
            WILL_NOT_SHOW = status7;
            Status status8 = new Status("CANCEL_V2", 7);
            CANCEL_V2 = status8;
            Status[] statusArr = {status, status2, status3, status4, status5, status6, status7, status8};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    public static void LIZJ(String gameId, int i, String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        boolean z;
        boolean zIsLynxReuse;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        IGamePromoteCard iGamePromoteCardLJI;
        String second;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        C19699211vX.P0.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19647211n9.LIZ(roomId, uniqueKey));
        if (!(c1627510sLSLJFF instanceof C19699211vX)) {
            c1627510sLSLJFF = null;
        }
        C19699211vX c19699211vX = (C19699211vX) c1627510sLSLJFF;
        if (c19699211vX != null && c19699211vX.F >= 0 && c19699211vX.G >= 0 && c19699211vX.f3992O >= 0 && c19699211vX.R >= 0 && source != ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
            long jMax = Math.max(c19699211vX.f3992O, c19699211vX.b);
            C19650511ng c19650511ng = RoomContext.g1;
            String strName = source.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, strName);
            if (roomContextLIZIZ == null) {
                return;
            }
            long j11 = c19699211vX.L0;
            long j12 = c19699211vX.C;
            long j13 = -1;
            if (j12 > 0) {
                j = j12 - c19699211vX.B;
                j3 = c19699211vX.G - j12;
                j2 = 0;
            } else {
                j = -1;
                j2 = 0;
                j3 = -1;
            }
            if (j11 > j2) {
                j4 = c19699211vX.D - j11;
            } else {
                j4 = -1;
            }
            long j14 = c19699211vX.E - c19699211vX.D;
            long j15 = c19699211vX.K;
            long j16 = c19699211vX.G;
            long j17 = j15 - j16;
            if (j11 > j2) {
                j5 = c19699211vX.F - j11;
                j6 = roomContextLIZIZ.R - j11;
                j7 = j16 - j11;
                j8 = c19699211vX.f3992O - j11;
                j9 = jMax - j11;
                j10 = c19699211vX.H0 - j11;
                j13 = c19699211vX.H0 - j15;
            } else {
                j5 = -1;
                j6 = -1;
                j7 = -1;
                j8 = -1;
                j9 = -1;
                j10 = -1;
            }
            long j18 = c19699211vX.x;
            long j19 = c19699211vX.z;
            String str = c19699211vX.M;
            long j20 = c19699211vX.f3992O - c19699211vX.b;
            long j21 = roomContextLIZIZ.S;
            long j22 = j21 - roomContextLIZIZ.R;
            long j23 = j16 - j21;
            String strValueOf = String.valueOf(roomContextLIZIZ.f5518X);
            String str2 = roomContextLIZIZ.f5519Y;
            InterfaceC19700111vg interfaceC19700111vgLIZJ = C19693111uY.LIZ.LIZ(roomId, uniqueKey, source).LIZJ();
            String str3 = "";
            if (interfaceC19700111vgLIZJ != null && (iGamePromoteCardLJI = interfaceC19700111vgLIZJ.LJI()) != null) {
                zIsLynxReuse = iGamePromoteCardLJI.isLynxReuse();
                Pair<Boolean, String> pairIsHookSuccess = iGamePromoteCardLJI.isHookSuccess();
                if (pairIsHookSuccess != null && pairIsHookSuccess.getFirst().booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                Pair<Boolean, String> pairIsHookSuccess2 = iGamePromoteCardLJI.isHookSuccess();
                if (pairIsHookSuccess2 != null && (second = pairIsHookSuccess2.getSecond()) != null) {
                    str3 = second;
                }
            } else {
                z = false;
                zIsLynxReuse = false;
            }
            long j24 = c19699211vX.L - c19699211vX.K;
            Pair[] pairArr = new Pair[49];
            pairArr[0] = TuplesKt.to("card_type", String.valueOf(i));
            pairArr[1] = TuplesKt.to("prefetch_duration", String.valueOf(j));
            pairArr[2] = TuplesKt.to("prefetchend_response_duration", String.valueOf(j3));
            pairArr[3] = TuplesKt.to("enter_load_duration", String.valueOf(j4));
            pairArr[4] = TuplesKt.to("load_fetch_duration", String.valueOf(j14));
            pairArr[5] = TuplesKt.to("enter_request_duration", String.valueOf(j5));
            pairArr[6] = TuplesKt.to("request_response_duration", String.valueOf(c19699211vX.G - c19699211vX.F));
            pairArr[7] = TuplesKt.to("response_show_duration", String.valueOf(c19699211vX.f3992O - c19699211vX.G));
            pairArr[8] = TuplesKt.to("enter_full_show_duration", String.valueOf(j9));
            pairArr[9] = TuplesKt.to("add_detected_duration", String.valueOf(c19699211vX.y));
            pairArr[10] = TuplesKt.to("response_add_duration", String.valueOf(j17));
            pairArr[11] = TuplesKt.to("enter_full_show_duration_ios", String.valueOf(j8));
            pairArr[12] = TuplesKt.to("add_view_duration", String.valueOf(j13));
            pairArr[13] = TuplesKt.to("event_start_to_animation_start_duration", String.valueOf(j18));
            pairArr[14] = TuplesKt.to("event_animation_start_to_end_duration", String.valueOf(j19));
            pairArr[15] = TuplesKt.to("event_animation_end_to_report", String.valueOf(c19699211vX.A));
            pairArr[16] = TuplesKt.to("enter_response_duration", String.valueOf(j7));
            pairArr[17] = TuplesKt.to("enter_to_receive_backend_data", String.valueOf(j6));
            pairArr[18] = TuplesKt.to("cardItemShowFrom", str);
            pairArr[19] = TuplesKt.to("wait_toolbar_or_card_load_duration", String.valueOf(c19699211vX.P));
            pairArr[20] = TuplesKt.to("icon_finish_to_event_report_duration", String.valueOf(j20));
            pairArr[21] = TuplesKt.to("backend_data_parse_duration", String.valueOf(j22));
            pairArr[22] = TuplesKt.to("backend_data_parse_to_response_duration", String.valueOf(j23));
            pairArr[23] = TuplesKt.to("icon_loading_duration", String.valueOf(c19699211vX.R));
            String str4 = ProfileManager.VERSION;
            if (!zIsLynxReuse) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[24] = TuplesKt.to("is_lynx_reuse", obj);
            if (!z) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[25] = TuplesKt.to("is_hook_image_success", obj2);
            pairArr[26] = TuplesKt.to("is_hook_image_error", str3);
            pairArr[27] = TuplesKt.to("is_hit_cache", strValueOf);
            if (!C19650311ne.LIZIZ(source)) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            pairArr[28] = TuplesKt.to("is_livecell_report", obj3);
            pairArr[29] = TuplesKt.to("is_hit_not_cache_reason", str2);
            pairArr[30] = TuplesKt.to("is_hit_cache_success_type", roomContextLIZIZ.Z);
            if (!c19699211vX.H) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            pairArr[31] = TuplesKt.to("cache_start", obj4);
            if (!c19699211vX.I) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            pairArr[32] = TuplesKt.to("cache_available", obj5);
            if (!c19699211vX.N) {
                obj6 = "0";
            } else {
                obj6 = ProfileManager.VERSION;
            }
            pairArr[33] = TuplesKt.to("card_is_on_screen", obj6);
            pairArr[34] = TuplesKt.to("show_invoke_to_enqueue", String.valueOf(c19699211vX.Q));
            pairArr[35] = TuplesKt.to("enter_full_show_duration_new", String.valueOf(j10));
            pairArr[36] = TuplesKt.to("cache_invalid_reason", c19699211vX.f3991J);
            pairArr[37] = TuplesKt.to("card_render_duration", String.valueOf(j24));
            pairArr[38] = TuplesKt.to("bind_view_to_icon_load_start", String.valueOf(c19699211vX.T));
            pairArr[39] = TuplesKt.to("icon_load_finish_to_receive_callback", String.valueOf(c19699211vX.S));
            pairArr[40] = TuplesKt.to("introduce_preload_from", roomContextLIZIZ.W);
            if (!roomContextLIZIZ.B) {
                obj7 = "0";
            } else {
                obj7 = ProfileManager.VERSION;
            }
            pairArr[41] = TuplesKt.to("screen_orientation_change", obj7);
            if (!roomContextLIZIZ.G) {
                obj8 = "0";
            } else {
                obj8 = ProfileManager.VERSION;
            }
            pairArr[42] = TuplesKt.to("backend_data_ready", obj8);
            if (!c19699211vX.U) {
                obj9 = "0";
            } else {
                obj9 = ProfileManager.VERSION;
            }
            pairArr[43] = TuplesKt.to("icon_load_status", obj9);
            if (!roomContextLIZIZ.L0) {
                str4 = "0";
            }
            pairArr[44] = TuplesKt.to("icon_preload_result", str4);
            pairArr[45] = TuplesKt.to("icon_preload_option", roomContextLIZIZ.H0);
            pairArr[46] = TuplesKt.to("icon_preload_cache_key", roomContextLIZIZ.V0);
            pairArr[47] = TuplesKt.to("icon_real_load_url", roomContextLIZIZ.b1);
            pairArr[48] = TuplesKt.to("icon_preload_error", roomContextLIZIZ.P0);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            roomContextLIZIZ.T = false;
            C0PIR.LIZ("dygame_tech_explaincard_enter_full_show_duration", gameId, mapHashMapOf);
        }
    }

    public static void LIZ(String gameId, int i, String showTime, String showType, Status status, String str, Integer num, String str2, String str3, String str4, ILiveRoomControllerProvider.ProviderSource providerSource, String str5, String str6) {
        String str7;
        Long roomId;
        String strName;
        String string = str5;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(showTime, "showTime");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(status, "status");
        if (C929920aCJ.LIZ.getValue().LIZ() && Intrinsics.areEqual(showTime, "enter")) {
            String str8 = "";
            if (UtilsKt.LIZIZ(string)) {
                Intrinsics.checkNotNull(string);
            } else {
                Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                if (roomLIZJ == null || (roomId = roomLIZJ.getRoomId()) == null || (string = roomId.toString()) == null) {
                    string = "";
                }
            }
            C19650511ng c19650511ng = RoomContext.g1;
            if (str6 != null) {
                str8 = str6;
            }
            if (providerSource == null || (strName = providerSource.name()) == null) {
                strName = "DEFAULT";
            }
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(string, str8, strName);
            if (roomContextLIZIZ != null && !roomContextLIZIZ.isCleared()) {
                int i2 = C19700611vl.LIZ[status.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    roomContextLIZIZ.g = true;
                                }
                            } else {
                                roomContextLIZIZ.i = true;
                            }
                        } else {
                            roomContextLIZIZ.h = true;
                        }
                    } else {
                        roomContextLIZIZ.f = true;
                    }
                } else {
                    roomContextLIZIZ.e = true;
                }
            }
        }
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("card_type", String.valueOf(i));
        pairArr[1] = TuplesKt.to("show_time", showTime);
        pairArr[2] = TuplesKt.to("show_type", showType);
        if (providerSource != null && C19650311ne.LIZIZ(providerSource)) {
            str7 = ProfileManager.VERSION;
        } else {
            str7 = "0";
        }
        pairArr[3] = TuplesKt.to("is_livecell_report", str7);
        String strName2 = status.name();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strName2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        pairArr[4] = TuplesKt.to("status", lowerCase);
        pairArr[5] = TuplesKt.to("screen_rect", str2);
        pairArr[6] = TuplesKt.to("live_room_rect", str3);
        pairArr[7] = TuplesKt.to("card_rect", str4);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (status == Status.FAIL || status == Status.CANCEL || status == Status.WILL_NOT_SHOW || status == Status.CANCEL_V2) {
            mapHashMapOf.put(MiPushCommandMessage.KEY_REASON, str);
            if (str != null) {
                FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                String str9 = FMPMonitorTracker.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(status);
                sb.append('_');
                sb.append(str);
                fMPMonitorTracker.LJIILLIIL(str9, StringBuilderCache.release(sb));
            }
        }
        if (status == Status.WILL_NOT_SHOW) {
            mapHashMapOf.put("fail_code", String.valueOf(num));
        }
        C0PIR.LIZ("dygame_tech_explaincard_show_status", gameId, mapHashMapOf);
    }
}
