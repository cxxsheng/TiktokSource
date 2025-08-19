package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975400bNf {

    @SerializedName("support_feedback")
    public final boolean LIZ;

    @SerializedName("support_recommend_after")
    public final boolean LIZIZ;

    @SerializedName("back_to_server_query")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C975400bNf)) {
            return false;
        }
        C975400bNf c975400bNf = (C975400bNf) obj;
        return this.LIZ == c975400bNf.LIZ && this.LIZIZ == c975400bNf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c975400bNf.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageControlInfo(supportFeedback=");
        sb.append(this.LIZ);
        sb.append(", supportRecommendAfter=");
        sb.append(this.LIZIZ);
        sb.append(", backToServerQuery=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C975400bNf() {
        this(false, false, null);
    }

    public C975400bNf(boolean z, boolean z2, String str) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
    }
}
