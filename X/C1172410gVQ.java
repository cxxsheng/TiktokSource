package X;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172410gVQ {
    public final Map<String, Pair<String, String>> LIZ = new LinkedHashMap();
    public final long LIZIZ = SystemClock.uptimeMillis();

    public final String toString() {
        return this.LIZ.toString();
    }

    public final C1172270gVC LIZ() {
        return new C1172270gVC(new HashMap(this.LIZ), SystemClock.uptimeMillis() - this.LIZIZ);
    }

    public final void LIZIZ(String keyName, String str, String str2) {
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        if (((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) || Intrinsics.areEqual(str, str2)) {
            return;
        }
        this.LIZ.put(keyName, new Pair<>(String.valueOf(str), String.valueOf(str2)));
    }
}
