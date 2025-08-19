package com.bytedance.android.livesdk.interactivity.medialink.logs;

import X.C17JI;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C306510Bt8;
import X.InterfaceC306520Bt9;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class MediaMultiEnterRoomTracer {
    public static MultiLoadSource LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static boolean LJIIJ;
    public static boolean LJIIJJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class MultiLoadSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MultiLoadSource[] $VALUES;
        public static final MultiLoadSource LinkerEnter;
        public static final MultiLoadSource RoomEnter;
        public static final MultiLoadSource SeiBackUp;

        public static EnumEntries<MultiLoadSource> getEntries() {
            return $ENTRIES;
        }

        public static MultiLoadSource[] values() {
            return (MultiLoadSource[]) $VALUES.clone();
        }

        static {
            MultiLoadSource multiLoadSource = new MultiLoadSource("RoomEnter", 0);
            RoomEnter = multiLoadSource;
            MultiLoadSource multiLoadSource2 = new MultiLoadSource("LinkerEnter", 1);
            LinkerEnter = multiLoadSource2;
            MultiLoadSource multiLoadSource3 = new MultiLoadSource("SeiBackUp", 2);
            SeiBackUp = multiLoadSource3;
            MultiLoadSource[] multiLoadSourceArr = {multiLoadSource, multiLoadSource2, multiLoadSource3};
            $VALUES = multiLoadSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(multiLoadSourceArr);
        }

        public static MultiLoadSource valueOf(String str) {
            return (MultiLoadSource) Enum.valueOf(MultiLoadSource.class, str);
        }

        public MultiLoadSource(String str, int i) {
        }
    }

    public static void LIZ() {
        boolean z;
        int iLLILZ;
        C17JI linkUserCenter;
        if (!LJIIJ) {
            long j = LJII;
            if (j != 0 && LJIIIZ != 0 && LIZLLL != 0 && LJFF != 0) {
                LJIIJ = true;
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(LJFF, j);
                long j2 = LIZJ;
                long j3 = LIZIZ;
                long j4 = j2 - j3;
                long j5 = LIZLLL;
                long j6 = j5 - j2;
                long j7 = LJIIIZ - LJIIIIZZ;
                long j8 = LJII;
                long j9 = j8 - LJI;
                long j10 = LJFF - LJ;
                long j11 = jCoerceAtLeast - j3;
                if (j8 < j5 && LJIIJJI) {
                    z = true;
                } else {
                    z = false;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("link_waiting_duration", String.valueOf(j4));
                linkedHashMap.put("link_load_duration", String.valueOf(j6));
                linkedHashMap.put("link_total_duration", String.valueOf(j4 + j6));
                linkedHashMap.put("layout_duration", String.valueOf(j7));
                linkedHashMap.put("first_sei_update_duration", String.valueOf(j9));
                linkedHashMap.put("api_call_duration", String.valueOf(j10));
                linkedHashMap.put("total_duration", String.valueOf(j11));
                linkedHashMap.put("has_first_sei", String.valueOf(LJIIJJI));
                linkedHashMap.put("first_sei_valid", String.valueOf(z));
                linkedHashMap.put("enter_source", String.valueOf(LIZ));
                InterfaceC306520Bt9.Y2.getClass();
                InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
                if (interfaceC306520Bt9LIZ != null && (linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter()) != null) {
                    iLLILZ = linkUserCenter.LLILZ();
                } else {
                    iLLILZ = 2;
                }
                linkedHashMap.put("anchor_connect_status", String.valueOf(iLLILZ));
                linkedHashMap.put("link_list_failed", String.valueOf(false));
                ALogger.e("MediaLinkEnterRoomTracer", linkedHashMap.toString());
                C2359291HGy.LIZLLL().sendLog("livesdk_media_multi_load_duration", linkedHashMap, Room.class, C274780Aj3.class);
            }
        }
    }
}
