package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1036803ul {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("error_msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1036903um LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1036803ul)) {
            return false;
        }
        C1036803ul c1036803ul = (C1036803ul) obj;
        return this.LIZ == c1036803ul.LIZ && Intrinsics.areEqual(this.LIZIZ, c1036803ul.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1036803ul.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1036903um c1036903um = this.LIZJ;
        return iHashCode + (c1036903um != null ? c1036903um.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideTaskResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", guideTaskData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C1036903um LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1036803ul() {
        this(0, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C1036803ul(int i, String str, C1036903um c1036903um) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1036903um;
    }
}
