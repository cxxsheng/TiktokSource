package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0Q6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669110Q6g {
    public final KClass<?> LIZ;

    public C669110Q6g(String key, KClass type, String description, String owner) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = type;
    }
}
