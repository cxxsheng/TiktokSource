package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083F, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083F {

    @SerializedName("data")
    public final String LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C083F)) {
            return false;
        }
        C083F c083f = (C083F) obj;
        return Intrinsics.areEqual(this.LIZ, c083f.LIZ) && this.LIZIZ == c083f.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessInfoSaveScene(data=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C083F() {
        this(null, -1);
    }

    public C083F(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
