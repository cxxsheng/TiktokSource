package X;

import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006580cBx {
    public static final Map<AutoRefreshType, C1006590cBy> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final void LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1006590cBy c1006590cBy = (C1006590cBy) ((LinkedHashMap) LIZ).get(AutoRefreshType.NONE);
        if (c1006590cBy != null) {
            c1006590cBy.LIZ = 0L;
        }
    }

    @JvmStatic
    public static final void LIZIZ(AutoRefreshType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1006590cBy c1006590cBy = (C1006590cBy) ((LinkedHashMap) LIZ).get(type);
        if (c1006590cBy != null) {
            c1006590cBy.LIZ = 0L;
        }
    }

    @JvmStatic
    public static final void LIZLLL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        AutoRefreshType type = AutoRefreshType.NONE;
        Intrinsics.checkNotNullParameter(type, "type");
        Map<AutoRefreshType, C1006590cBy> map = LIZ;
        if (map.containsKey(type)) {
            ((LinkedHashMap) map).get(type);
            map.remove(type);
        }
    }

    @JvmStatic
    public static final void LIZJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1006590cBy c1006590cBy = (C1006590cBy) ((LinkedHashMap) LIZ).get(AutoRefreshType.NONE);
        if (c1006590cBy != null && c1006590cBy.LIZ <= 0) {
            c1006590cBy.LIZ = System.currentTimeMillis();
        }
    }
}
