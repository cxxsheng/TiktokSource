package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223360hpb {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("timeout")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1223360hpb)) {
            return false;
        }
        C1223360hpb c1223360hpb = (C1223360hpb) obj;
        return Intrinsics.areEqual(this.LIZ, c1223360hpb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1223360hpb.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualTagPitayaConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", timeout=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C1223360hpb() {
        this(0, Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
    }

    public C1223360hpb(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
