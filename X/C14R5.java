package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14R5, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14R5 {

    @SerializedName("has_pre_flame")
    public final int LIZ;

    @SerializedName("expire_time")
    public final long LIZIZ;

    @SerializedName("card_info")
    public final Map<String, C1747750vTO> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14R5)) {
            return false;
        }
        C14R5 c14r5 = (C14R5) obj;
        return this.LIZ == c14r5.LIZ && this.LIZIZ == c14r5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c14r5.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, C1747750vTO> map = this.LIZJ;
        return i2 + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreFlameParenting(hasPreFlame=");
        sb.append(this.LIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZIZ);
        sb.append(", cardInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1747750vTO> LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C14R5() {
        this(0, 0L, null);
    }

    public C14R5(int i, long j, Map<String, C1747750vTO> map) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = map;
    }
}
