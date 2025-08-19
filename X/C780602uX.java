package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C780602uX {

    @SerializedName("url1")
    public String LIZ;

    @SerializedName("url2")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780602uX)) {
            return false;
        }
        C780602uX c780602uX = (C780602uX) obj;
        return Intrinsics.areEqual(this.LIZ, c780602uX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780602uX.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RatingUrlConfigs(url1=");
        sb.append(this.LIZ);
        sb.append(", url2=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C780602uX() {
        this("", "");
    }

    public C780602uX(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
