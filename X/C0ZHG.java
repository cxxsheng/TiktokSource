package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHG, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHG {
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(String moduleType, Object moduleConfig) {
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Intrinsics.checkNotNullParameter(moduleConfig, "moduleConfig");
        this.LIZ.put(moduleType, moduleConfig);
    }
}
