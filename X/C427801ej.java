package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427801ej {

    @SerializedName("status_message")
    public final String LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    @SerializedName("prompts")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427801ej)) {
            return false;
        }
        C427801ej c427801ej = (C427801ej) obj;
        return Intrinsics.areEqual(this.LIZ, c427801ej.LIZ) && Intrinsics.areEqual(this.LIZIZ, c427801ej.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c427801ej.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResp(statusMessage=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", toastMessage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C427801ej() {
        this(null, null, null);
    }

    public C427801ej(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
