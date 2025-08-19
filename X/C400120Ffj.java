package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400120Ffj {

    @SerializedName("key_last_click_time")
    public final Long LIZ;

    @SerializedName("key_click_close_count")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400120Ffj)) {
            return false;
        }
        C400120Ffj c400120Ffj = (C400120Ffj) obj;
        return Intrinsics.areEqual(this.LIZ, c400120Ffj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400120Ffj.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMPushBusinessModel(lastClickTime=");
        sb.append(this.LIZ);
        sb.append(", clickCloseCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public C400120Ffj() {
        this(null, null);
    }

    public C400120Ffj(Long l, Integer num) {
        this.LIZ = l;
        this.LIZIZ = num;
    }
}
