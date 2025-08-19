package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529470Kis {

    @SerializedName("task_id")
    public String LIZ;

    @SerializedName("task_data")
    public String LIZIZ;

    @SerializedName("archives")
    public C529610Kj6 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529470Kis)) {
            return false;
        }
        C529470Kis c529470Kis = (C529470Kis) obj;
        return Intrinsics.areEqual(this.LIZ, c529470Kis.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529470Kis.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529470Kis.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C529610Kj6 c529610Kj6 = this.LIZJ;
        return iHashCode2 + (c529610Kj6 != null ? c529610Kj6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenArchiveRequest(taskId=");
        sb.append(this.LIZ);
        sb.append(", taskData=");
        sb.append(this.LIZIZ);
        sb.append(", archives=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C529470Kis() {
        this(null, null, null);
    }

    public final void LIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZIZ(String str) {
        this.LIZ = str;
    }

    public C529470Kis(String str, String str2, C529610Kj6 c529610Kj6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c529610Kj6;
    }
}
