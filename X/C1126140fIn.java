package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126140fIn {

    @SerializedName("show_millis")
    public final Integer LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126140fIn)) {
            return false;
        }
        C1126140fIn c1126140fIn = (C1126140fIn) obj;
        return Intrinsics.areEqual(this.LIZ, c1126140fIn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1126140fIn.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C1126140fIn() {
        this(null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyControl(showMillis=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1126140fIn(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
