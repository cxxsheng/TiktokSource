package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.12mT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19897812mT {

    @SerializedName("test_id")
    public final int LIZ;

    @SerializedName("test_group")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19897812mT)) {
            return false;
        }
        C19897812mT c19897812mT = (C19897812mT) obj;
        return this.LIZ == c19897812mT.LIZ && this.LIZIZ == c19897812mT.LIZIZ;
    }

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ;
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{test_id: ");
        sb.append(this.LIZ);
        sb.append(", testGroup: ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C19897812mT(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
