package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918700zv7 {

    @SerializedName("channel")
    public final String LIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918700zv7)) {
            return false;
        }
        C1918700zv7 c1918700zv7 = (C1918700zv7) obj;
        return Intrinsics.areEqual(this.LIZ, c1918700zv7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918700zv7.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CNYResourceItem(channel=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1918700zv7() {
        this(null, null);
    }

    public C1918700zv7(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
