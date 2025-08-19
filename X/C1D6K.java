package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D6K, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D6K implements C1D6O {
    public final String LIZ;
    public final C1D6O LIZIZ;

    @Override // X.C1D6O
    public final void clear() {
        this.LIZIZ.clear();
    }

    @Override // X.C1D6O
    public final int getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.getInt(LIZJ(key));
    }

    @Override // X.C1D6O
    public final long getLong(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.getLong(LIZJ(key));
    }

    @Override // X.C1D6O
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.getString(LIZJ(key));
    }

    @Override // X.C1D6O
    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ.remove(LIZJ(key));
    }

    public final String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1D6O
    public final void LIZ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ.LIZ(LIZJ(key), i);
    }

    @Override // X.C1D6O
    public final void LIZIZ(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ.LIZIZ(LIZJ(key), j);
    }

    public C1D6K(C1D6O src, String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZ = prefix;
        this.LIZIZ = src;
    }

    @Override // X.C1D6O
    public final void storeString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.storeString(LIZJ(key), value);
    }
}
