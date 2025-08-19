package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399890FfM {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    @SerializedName("update_type")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C399890FfM)) {
            return false;
        }
        C399890FfM c399890FfM = (C399890FfM) obj;
        return Intrinsics.areEqual(this.LIZ, c399890FfM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c399890FfM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c399890FfM.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceRequirementTask(type=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", updateType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C399890FfM() {
        this(null, null, null);
    }

    public C399890FfM(Integer num, String str, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
    }
}
