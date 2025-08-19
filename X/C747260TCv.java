package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747260TCv {
    public final HashMap<Object, Object> LIZ = new HashMap<>();

    public final <T> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) this.LIZ.get(clazz);
        if (t2 != null) {
            return t2;
        }
        return null;
    }
}
