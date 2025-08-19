package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XH1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XH1<Key> {
    public final int LIZ;
    public final Key LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XH1)) {
            return false;
        }
        C0XH1 c0xh1 = (C0XH1) obj;
        return this.LIZ == c0xh1.LIZ && Intrinsics.areEqual(this.LIZIZ, c0xh1.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Key key = this.LIZIZ;
        return i + (key == null ? 0 : key.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzPagingParam(loadSize=");
        sb.append(this.LIZ);
        sb.append(", param=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XH1(int i, Key key) {
        this.LIZ = i;
        this.LIZIZ = key;
    }
}
