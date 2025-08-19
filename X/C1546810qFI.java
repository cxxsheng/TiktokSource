package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0qFI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546810qFI extends C1546760qFD {
    public final void LJFF(String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ(Long.valueOf(System.currentTimeMillis()), key);
    }

    public final void LJI(String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZLLL(Long.valueOf(System.currentTimeMillis()), key);
    }

    public final long LJ(String start, String end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        long jLIZIZ = LIZIZ(start);
        long jLIZIZ2 = LIZIZ(end);
        if (jLIZIZ != -1 && jLIZIZ2 != -1) {
            return jLIZIZ2 - jLIZIZ;
        }
        return 0L;
    }
}
