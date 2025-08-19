package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KU {

    @SerializedName("switch")
    public final int LIZ;

    @SerializedName("follow_item_priority")
    public final String LIZIZ;

    @SerializedName("follow_item_normal")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01KU)) {
            return false;
        }
        C01KU c01ku = (C01KU) obj;
        return this.LIZ == c01ku.LIZ && Intrinsics.areEqual(this.LIZIZ, c01ku.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01ku.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(switch=");
        sb.append(this.LIZ);
        sb.append(", followItemPriority=");
        sb.append(this.LIZIZ);
        sb.append(", followItemNormal=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C01KU() {
        this(0, "", "");
    }

    public C01KU(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
