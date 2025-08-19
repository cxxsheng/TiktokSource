package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gs5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433260Gs5 {

    @SerializedName("StatusCode")
    public final int LIZ;

    @SerializedName("StatusMessage")
    public final String LIZIZ;

    @SerializedName("ComplianceInfo")
    public final C19815812Yf LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C433260Gs5)) {
            return false;
        }
        C433260Gs5 c433260Gs5 = (C433260Gs5) obj;
        return this.LIZ == c433260Gs5.LIZ && Intrinsics.areEqual(this.LIZIZ, c433260Gs5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c433260Gs5.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C19815812Yf c19815812Yf = this.LIZJ;
        return iHashCode + (c19815812Yf != null ? c19815812Yf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCutComplianceInfoResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", complianceInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19815812Yf LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C433260Gs5() {
        this(0, null, null);
    }

    public C433260Gs5(int i, String str, C19815812Yf c19815812Yf) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c19815812Yf;
    }
}
