package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325030kTa {

    @SerializedName("BaseResp")
    public final C428101em LIZ;

    @SerializedName("ComplianceInfo")
    public final C19815712Ye LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1325030kTa)) {
            return false;
        }
        C1325030kTa c1325030kTa = (C1325030kTa) obj;
        return Intrinsics.areEqual(this.LIZ, c1325030kTa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1325030kTa.LIZIZ);
    }

    public final int hashCode() {
        C428101em c428101em = this.LIZ;
        int iHashCode = (c428101em == null ? 0 : c428101em.hashCode()) * 31;
        C19815712Ye c19815712Ye = this.LIZIZ;
        return iHashCode + (c19815712Ye != null ? c19815712Ye.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCutComplianceInfoResponse(baseResp=");
        sb.append(this.LIZ);
        sb.append(", complianceInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C428101em LIZ() {
        return this.LIZ;
    }

    public final C19815712Ye LIZIZ() {
        return this.LIZIZ;
    }

    public C1325030kTa(C428101em c428101em, C19815712Ye c19815712Ye) {
        this.LIZ = c428101em;
        this.LIZIZ = c19815712Ye;
    }
}
