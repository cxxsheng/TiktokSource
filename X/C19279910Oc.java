package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19279910Oc {

    @SerializedName("biz_id")
    public final String LIZ;

    @SerializedName("data")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19279910Oc)) {
            return false;
        }
        C19279910Oc c19279910Oc = (C19279910Oc) obj;
        return Intrinsics.areEqual(this.LIZ, c19279910Oc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19279910Oc.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataCell(bizId=");
        sb.append(this.LIZ);
        sb.append(", data=");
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

    public C19279910Oc() {
        this("", "");
    }

    public C19279910Oc(String bizId, String str) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.LIZ = bizId;
        this.LIZIZ = str;
    }
}
