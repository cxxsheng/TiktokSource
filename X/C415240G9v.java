package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415240G9v {

    @SerializedName("data")
    public final C415250G9w LIZ;

    @SerializedName("status_code")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415240G9v)) {
            return false;
        }
        C415240G9v c415240G9v = (C415240G9v) obj;
        return Intrinsics.areEqual(this.LIZ, c415240G9v.LIZ) && this.LIZIZ == c415240G9v.LIZIZ;
    }

    public final int hashCode() {
        C415250G9w c415250G9w = this.LIZ;
        return ((c415250G9w == null ? 0 : c415250G9w.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadAppointmentResponse(responseData=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C415250G9w LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C415240G9v() {
        this(null, 1);
    }

    public C415240G9v(C415250G9w c415250G9w, int i) {
        this.LIZ = c415250G9w;
        this.LIZIZ = i;
    }
}
