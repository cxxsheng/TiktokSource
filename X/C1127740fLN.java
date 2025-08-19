package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fLN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127740fLN {
    public String LIZ;
    public final HashMap<String, Object> LIZIZ;

    public C1127740fLN(HashMap values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.LIZ = null;
        this.LIZIZ = values;
    }

    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.get(key);
    }
}
