package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219620hjZ {

    @SerializedName("tab_id")
    public final String LIZ;

    @SerializedName("tab_name")
    public final String LIZIZ;

    @SerializedName("tab_type")
    public final int LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1219620hjZ)) {
            return false;
        }
        C1219620hjZ c1219620hjZ = (C1219620hjZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1219620hjZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1219620hjZ.LIZIZ) && this.LIZJ == c1219620hjZ.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookTabConfig(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", tabType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1219620hjZ() {
        this(null, null, 0);
    }

    public C1219620hjZ(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
