package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964410b5w {

    @SerializedName("max_autotranslate_limit")
    public Integer LIZ;

    @SerializedName("max_request_time")
    public Long LIZIZ;

    @SerializedName("translate_fail_toast")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964410b5w)) {
            return false;
        }
        C964410b5w c964410b5w = (C964410b5w) obj;
        return Intrinsics.areEqual(this.LIZ, c964410b5w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964410b5w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964410b5w.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceTextConfig(autoToTextLimit=");
        sb.append(this.LIZ);
        sb.append(", maxReqTime=");
        sb.append(this.LIZIZ);
        sb.append(", failText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public C964410b5w() {
        this(null, null, null);
    }

    public C964410b5w(Integer num, Long l, String str) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = str;
    }
}
