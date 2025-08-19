package X;

import com.bytedance.android.ec.yata.chain.event.EventState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0E67, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E67 {
    public static C0E66 LIZJ(boolean z, Map map, Map map2, int i) {
        Map linkedHashMap;
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = false;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            map2 = null;
        }
        EventState eventState = EventState.SUCCESS;
        if (map2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map2)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        return new C0E66(eventState, z2, false, null, null, map, linkedHashMap);
    }

    public static C0E66 LIZIZ(boolean z, boolean z2, String str, Throwable th, int i) {
        Throwable th2 = th;
        boolean z3 = z2;
        boolean z4 = z;
        if ((i & 1) != 0) {
            z4 = false;
        }
        if ((i & 2) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            th2 = null;
        }
        return new C0E66(EventState.FAILED, z4, z3, str, th2, null, new LinkedHashMap());
    }

    public static C0E66 LIZ(boolean z, boolean z2, String str, Throwable th, Map map, int i) {
        Throwable th2 = th;
        boolean z3 = z;
        if ((i & 1) != 0) {
            z3 = false;
        }
        Map map2 = null;
        if ((i & 8) != 0) {
            th2 = null;
        }
        if ((i & 16) == 0) {
            map2 = map;
        }
        return new C0E66(EventState.FAILED, z3, z2, str, th2, map2, new LinkedHashMap());
    }
}
