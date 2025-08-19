package com.bytedance.android.livesdk.chatroom.log;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveFragmentTracer {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS302S0000000_6.get$arr$(219));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event LiveRoomFragmentDoChangePage = new Event("LiveRoomFragmentDoChangePage", 0);
        public static final Event LiveRoomFragmentInstantiateItem = new Event("LiveRoomFragmentInstantiateItem", 1);
        public static final Event LiveRoomFragmentDestroyItem = new Event("LiveRoomFragmentDestroyItem", 2);
        public static final Event LivePlayFragmentAttach = new Event("LivePlayFragmentAttach", 3);
        public static final Event LivePlayFragmentCreate = new Event("LivePlayFragmentCreate", 4);
        public static final Event LivePlayFragmentStartRoom = new Event("LivePlayFragmentStartRoom", 5);
        public static final Event LivePlayFragmentStopRoom = new Event("LivePlayFragmentStopRoom", 6);
        public static final Event LivePlayFragmentDestroy = new Event("LivePlayFragmentDestroy", 7);
        public static final Event LivePlayFragmentDetach = new Event("LivePlayFragmentDetach", 8);

        public static final /* synthetic */ Event[] $values() {
            return new Event[]{LiveRoomFragmentDoChangePage, LiveRoomFragmentInstantiateItem, LiveRoomFragmentDestroyItem, LivePlayFragmentAttach, LivePlayFragmentCreate, LivePlayFragmentStartRoom, LivePlayFragmentStopRoom, LivePlayFragmentDestroy, LivePlayFragmentDetach};
        }

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            Event[] eventArr$values = $values();
            $VALUES = eventArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr$values);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i) {
        }
    }

    @JvmStatic
    public static final void LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LIZ(Event.LivePlayFragmentAttach, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("fragment", LJIIIZ(fragment))));
    }

    @JvmStatic
    public static final void LJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LIZ(Event.LivePlayFragmentDetach, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("fragment", LJIIIZ(fragment))));
    }

    public static String LJIIIZ(Fragment fragment) {
        if (fragment == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(KotlinUtilsKt.LIZLLL(fragment));
        sb.append(" <");
        sb.append(fragment.getClass());
        sb.append('>');
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LJII(int i, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LIZ(Event.LiveRoomFragmentDestroyItem, MapsKt__MapsKt.mapOf(TuplesKt.to("fragment", LJIIIZ(fragment)), TuplesKt.to("position", String.valueOf(i))));
    }

    public static void LIZ(Event event, Map map) {
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(map.entrySet(), null, null, null, 0, null, (LiveFragmentTracer$log$str$1) new Function1<Map.Entry<? extends String, ? extends String>, CharSequence>() { // from class: com.bytedance.android.livesdk.chatroom.log.LiveFragmentTracer$log$str$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends String, ? extends String> entry) {
                Map.Entry<? extends String, ? extends String> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(it.getKey());
                sb.append(" = ");
                sb.append(it.getValue());
                return StringBuilderCache.release(sb);
            }
        }, 31, null);
        Function2 function2 = (Function2) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(event.name());
        sb.append("] ");
        sb.append(strJoinToString$default);
        function2.invoke("ttlive_room", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZJ(Fragment fragment, RoomSession roomSession) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("fragment", LJIIIZ(fragment));
        String str = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        if (roomSession != null) {
            str = roomSession.LJIILJJIL;
        }
        pairArr[2] = TuplesKt.to("user_id", companion.validUidOrVal(str, ""));
        LIZ(Event.LivePlayFragmentCreate, MapsKt__MapsKt.mapOf(pairArr));
    }

    @JvmStatic
    public static final void LIZLLL(Fragment fragment, RoomSession roomSession) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("fragment", LJIIIZ(fragment));
        String str = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        if (roomSession != null) {
            str = roomSession.LJIILJJIL;
        }
        pairArr[2] = TuplesKt.to("user_id", companion.validUidOrVal(str, ""));
        LIZ(Event.LivePlayFragmentDestroy, MapsKt__MapsKt.mapOf(pairArr));
    }

    @JvmStatic
    public static final void LJFF(Fragment fragment, RoomSession roomSession) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("fragment", LJIIIZ(fragment));
        String str = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        if (roomSession != null) {
            str = roomSession.LJIILJJIL;
        }
        pairArr[2] = TuplesKt.to("user_id", companion.validUidOrVal(str, ""));
        LIZ(Event.LivePlayFragmentStartRoom, MapsKt__MapsKt.mapOf(pairArr));
    }

    @JvmStatic
    public static final void LJI(Fragment fragment, RoomSession roomSession, boolean z) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("fragment", LJIIIZ(fragment));
        String str = null;
        if (roomSession != null) {
            lValueOf = Long.valueOf(roomSession.LJIIL);
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        if (roomSession != null) {
            str = roomSession.LJIILJJIL;
        }
        pairArr[2] = TuplesKt.to("user_id", companion.validUidOrVal(str, ""));
        pairArr[3] = TuplesKt.to("is_player_released", String.valueOf(z));
        LIZ(Event.LivePlayFragmentStopRoom, MapsKt__MapsKt.mapOf(pairArr));
    }

    @JvmStatic
    public static final void LJIIIIZZ(int i, Fragment fragment, Fragment fragment2, String prevRoomId, String nextRoomId) {
        Intrinsics.checkNotNullParameter(prevRoomId, "prevRoomId");
        Intrinsics.checkNotNullParameter(nextRoomId, "nextRoomId");
        LIZ(Event.LiveRoomFragmentDoChangePage, MapsKt__MapsKt.mapOf(TuplesKt.to("active_fragment", LJIIIZ(fragment)), TuplesKt.to("new_fragment", LJIIIZ(fragment2)), TuplesKt.to("position", String.valueOf(i)), TuplesKt.to("prev_room_id", prevRoomId), TuplesKt.to("next_room_id", nextRoomId)));
    }
}
