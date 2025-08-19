package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408150Fsg {

    @SerializedName("stream_id")
    public final String LIZ;

    @SerializedName("conv_id")
    public final String LIZIZ;

    @SerializedName("msg_id")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408150Fsg)) {
            return false;
        }
        C408150Fsg c408150Fsg = (C408150Fsg) obj;
        return Intrinsics.areEqual(this.LIZ, c408150Fsg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408150Fsg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408150Fsg.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamInterruptRequestBody(streamId=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", msgId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408150Fsg() {
        this("", "", 0L);
    }

    public C408150Fsg(String str, String str2, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
    }
}
