package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959890aye {

    @SerializedName("this_circle_info")
    public final C959870ayc LIZ;

    @SerializedName("next_circle_info")
    public final C959870ayc LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959890aye)) {
            return false;
        }
        C959890aye c959890aye = (C959890aye) obj;
        return Intrinsics.areEqual(this.LIZ, c959890aye.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959890aye.LIZIZ);
    }

    public final int hashCode() {
        C959870ayc c959870ayc = this.LIZ;
        int iHashCode = (c959870ayc == null ? 0 : c959870ayc.hashCode()) * 31;
        C959870ayc c959870ayc2 = this.LIZIZ;
        return iHashCode + (c959870ayc2 != null ? c959870ayc2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantSpeedInfo(thisCircleInfo=");
        sb.append(this.LIZ);
        sb.append(", nextCircleInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C959870ayc LIZ() {
        return this.LIZIZ;
    }

    public final C959870ayc LIZIZ() {
        return this.LIZ;
    }

    public C959890aye() {
        this(null, null);
    }

    public C959890aye(C959870ayc c959870ayc, C959870ayc c959870ayc2) {
        this.LIZ = c959870ayc;
        this.LIZIZ = c959870ayc2;
    }
}
