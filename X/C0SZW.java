package X;

import androidx.collection.RenamedLruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZW, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SZW {
    public final C838540WoD LIZ;

    public C0SZW() {
        this(0);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0WoD] */
    public C0SZW(int i) {
        final int iMin = Math.min((int) (Runtime.getRuntime().maxMemory() / 8), 1048576);
        this.LIZ = new RenamedLruCache<String, byte[]>(iMin) { // from class: X.0WoD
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
