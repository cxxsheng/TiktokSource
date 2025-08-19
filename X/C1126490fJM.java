package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126490fJM {

    @SerializedName("show_seconds")
    public final Integer LIZ;

    @SerializedName("show_millis")
    public final Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126490fJM)) {
            return false;
        }
        C1126490fJM c1126490fJM = (C1126490fJM) obj;
        return Intrinsics.areEqual(this.LIZ, c1126490fJM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1126490fJM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1126490fJM.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyControl(showSeconds=");
        sb.append(this.LIZ);
        sb.append(", showMillis=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C1126490fJM() {
        this(null, null, null);
    }

    public C1126490fJM(Integer num, Integer num2, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
    }
}
