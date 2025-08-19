package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.082k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20947082k implements InterfaceC20948082l {
    public final Map<String, String> LIZ;

    public C20947082k(Map<String, String> innerMap) {
        Intrinsics.checkNotNullParameter(innerMap, "innerMap");
        this.LIZ = innerMap;
    }

    @Override // X.InterfaceC20948082l
    public final String get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.get(key);
    }
}
