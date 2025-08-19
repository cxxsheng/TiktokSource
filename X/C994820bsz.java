package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.SendLaunchResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994820bsz {

    @SerializedName("request")
    public String LIZ;

    @SerializedName("response")
    public SendLaunchResponse LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994820bsz)) {
            return false;
        }
        C994820bsz c994820bsz = (C994820bsz) obj;
        return Intrinsics.areEqual(this.LIZ, c994820bsz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c994820bsz.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SendLaunchResponse sendLaunchResponse = this.LIZIZ;
        return iHashCode + (sendLaunchResponse != null ? sendLaunchResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawCouponInfo(request=");
        sb.append(this.LIZ);
        sb.append(", response=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C994820bsz() {
        this(null, null);
    }

    public C994820bsz(String str, SendLaunchResponse sendLaunchResponse) {
        this.LIZ = str;
        this.LIZIZ = sendLaunchResponse;
    }
}
