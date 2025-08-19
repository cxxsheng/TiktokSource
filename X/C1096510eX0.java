package X;

import androidx.collection.RenamedLruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096510eX0 {
    public final C1097690eYu LIZ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0eYu] */
    public C1096510eX0() {
        final int iMin = Math.min((int) (Runtime.getRuntime().maxMemory() / 8), 1048576);
        this.LIZ = new RenamedLruCache<String, byte[]>(iMin) { // from class: X.0eYu
            @Override // androidx.collection.RenamedLruCache
            public final int sizeOf(String key, byte[] bArr) {
                byte[] value = bArr;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return value.length;
            }
        };
    }
}
