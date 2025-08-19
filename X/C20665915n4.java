package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15n4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20665915n4 {

    @SerializedName("st")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C20665815n3 LIZJ;

    @SerializedName("data_json")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20665915n4)) {
            return false;
        }
        C20665915n4 c20665915n4 = (C20665915n4) obj;
        return Intrinsics.areEqual(this.LIZ, c20665915n4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20665915n4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20665915n4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20665915n4.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C20665815n3 c20665815n3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c20665815n3 == null ? 0 : c20665815n3.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareReflowDTO(st=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", dataJson=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20665815n3 LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C20665915n4() {
        this(null, null, null, null);
    }

    public C20665915n4(Integer num, String str, C20665815n3 c20665815n3, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c20665815n3;
        this.LIZLLL = str2;
    }
}
