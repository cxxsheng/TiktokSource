package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959880ayd {

    @SerializedName("this_circle_info")
    public final C959860ayb LIZ;

    @SerializedName("next_circle_info")
    public final C959860ayb LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959880ayd)) {
            return false;
        }
        C959880ayd c959880ayd = (C959880ayd) obj;
        return Intrinsics.areEqual(this.LIZ, c959880ayd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959880ayd.LIZIZ);
    }

    public final int hashCode() {
        C959860ayb c959860ayb = this.LIZ;
        int iHashCode = (c959860ayb == null ? 0 : c959860ayb.hashCode()) * 31;
        C959860ayb c959860ayb2 = this.LIZIZ;
        return iHashCode + (c959860ayb2 != null ? c959860ayb2.hashCode() : 0);
    }

    public C959880ayd() {
        this(null, null);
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

    public C959880ayd(C959860ayb c959860ayb, C959860ayb c959860ayb2) {
        this.LIZ = c959860ayb;
        this.LIZIZ = c959860ayb2;
    }
}
