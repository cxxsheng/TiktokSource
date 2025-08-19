package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0875, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0875 {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0875)) {
            return false;
        }
        AnonymousClass0875 anonymousClass0875 = (AnonymousClass0875) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0875.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0875.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupButton(desc=");
        sb.append(this.LIZ);
        sb.append(", schema=");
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

    public AnonymousClass0875() {
        this(null, null);
    }

    public AnonymousClass0875(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
