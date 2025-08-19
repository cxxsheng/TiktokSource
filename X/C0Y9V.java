package X;

import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9V, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y9V {
    public static final HashMap<String, Object> LIZ = new HashMap<>();
    public static final WeakHashMap<String, InterfaceC1219600hjX> LIZIZ = new WeakHashMap<>();

    public static BatchDetailList LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = LIZ.get(key);
        if (obj instanceof BatchDetailList) {
            return (BatchDetailList) obj;
        }
        return null;
    }
}
