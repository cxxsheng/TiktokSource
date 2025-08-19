package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959870ayc {

    @SerializedName("new_time")
    public final Integer LIZ;

    @SerializedName("playlet_ad_token")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959870ayc)) {
            return false;
        }
        C959870ayc c959870ayc = (C959870ayc) obj;
        return Intrinsics.areEqual(this.LIZ, c959870ayc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959870ayc.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CircleItem(newTime=");
        sb.append(this.LIZ);
        sb.append(", playletAdToken=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C959870ayc() {
        this(null, null);
    }

    public C959870ayc(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
