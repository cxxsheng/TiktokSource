package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N3K, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3K {

    @SerializedName("background_color")
    public final String LIZ;

    @SerializedName("background_color_dark")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0N3K)) {
            return false;
        }
        C0N3K c0n3k = (C0N3K) obj;
        return Intrinsics.areEqual(this.LIZ, c0n3k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0n3k.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StdBackgroundVO(backgroundColor=");
        sb.append(this.LIZ);
        sb.append(", backgroundColorDark=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0N3K() {
        this(null, null);
    }

    public C0N3K(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
