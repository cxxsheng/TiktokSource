package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976640bPf {

    @SerializedName("video_card_style")
    public Integer LIZ;

    @SerializedName("live_card_style")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C976640bPf)) {
            return false;
        }
        C976640bPf c976640bPf = (C976640bPf) obj;
        return Intrinsics.areEqual(this.LIZ, c976640bPf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c976640bPf.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowStyleStruct(videoCardStyle=");
        sb.append(this.LIZ);
        sb.append(", liveCardStyle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C976640bPf() {
        this(null, null);
    }

    public C976640bPf(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
