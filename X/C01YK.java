package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YK {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("link")
    public final C01YJ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01YK)) {
            return false;
        }
        C01YK c01yk = (C01YK) obj;
        return Intrinsics.areEqual(this.LIZ, c01yk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01yk.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C01YJ c01yj = this.LIZIZ;
        return iHashCode + (c01yj != null ? c01yj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkTextStruct(text=");
        sb.append(this.LIZ);
        sb.append(", link=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01YJ LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C01YK() {
        this("", null);
    }

    public C01YK(String str, C01YJ c01yj) {
        this.LIZ = str;
        this.LIZIZ = c01yj;
    }
}
