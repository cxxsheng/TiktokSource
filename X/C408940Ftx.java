package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ftx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408940Ftx {

    @SerializedName("item_list")
    public final List<C370201Pd> LIZ;

    @SerializedName("activity_expire_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408940Ftx)) {
            return false;
        }
        C408940Ftx c408940Ftx = (C408940Ftx) obj;
        return Intrinsics.areEqual(this.LIZ, c408940Ftx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408940Ftx.LIZIZ);
    }

    public final int hashCode() {
        List<C370201Pd> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiImageStaticResource(itemList=");
        sb.append(this.LIZ);
        sb.append(", activityExpireTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final List<C370201Pd> LIZIZ() {
        return this.LIZ;
    }

    public C408940Ftx() {
        this(null, null);
    }

    public C408940Ftx(List<C370201Pd> list, Long l) {
        this.LIZ = list;
        this.LIZIZ = l;
    }
}
