package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.052Y, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C052Y {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("snackbar_content")
    public final String LIZIZ;

    @SerializedName("snackbar_button")
    public final String LIZJ;

    @SerializedName("snackbar_schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C052Y)) {
            return false;
        }
        C052Y c052y = (C052Y) obj;
        return Intrinsics.areEqual(this.LIZ, c052y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c052y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c052y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c052y.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public C052Y() {
        this(null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveBackBean(taskId=");
        sb.append(this.LIZ);
        sb.append(", snackbarContent=");
        sb.append(this.LIZIZ);
        sb.append(", snackbarButton=");
        sb.append(this.LIZJ);
        sb.append(", snackbarSchema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C052Y(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
