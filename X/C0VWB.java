package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VWB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWB {

    @SerializedName("start_time")
    public String LIZ;

    @SerializedName("end_time")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VWB)) {
            return false;
        }
        C0VWB c0vwb = (C0VWB) obj;
        return Intrinsics.areEqual(this.LIZ, c0vwb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vwb.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeInterval(startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0VWB() {
        this(null, null);
    }

    public C0VWB(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
