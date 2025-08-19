package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TXM, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TXM {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TXM)) {
            return false;
        }
        C0TXM c0txm = (C0TXM) obj;
        return Intrinsics.areEqual(this.LIZ, c0txm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0txm.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KesongAnchorConfig(name=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0TXM() {
        this(null, null);
    }

    public C0TXM(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
