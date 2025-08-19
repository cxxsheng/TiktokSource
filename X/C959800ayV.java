package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959800ayV {

    @SerializedName("task_token")
    public final String LIZ;

    @SerializedName("uk")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959800ayV)) {
            return false;
        }
        C959800ayV c959800ayV = (C959800ayV) obj;
        return Intrinsics.areEqual(this.LIZ, c959800ayV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959800ayV.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionTriggerBody(taskToken=");
        sb.append(this.LIZ);
        sb.append(", uk=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C959800ayV() {
        this("", "");
    }

    public C959800ayV(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
