package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427401ef {

    @SerializedName("BaseResp")
    public final C427301ee LIZ;

    @SerializedName("results")
    public final List<C1867970ybI> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427401ef)) {
            return false;
        }
        C427401ef c427401ef = (C427401ef) obj;
        return Intrinsics.areEqual(this.LIZ, c427401ef.LIZ) && Intrinsics.areEqual(this.LIZIZ, c427401ef.LIZIZ);
    }

    public final int hashCode() {
        C427301ee c427301ee = this.LIZ;
        int iHashCode = (c427301ee == null ? 0 : c427301ee.hashCode()) * 31;
        List<C1867970ybI> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationResp(BaseResp=");
        sb.append(this.LIZ);
        sb.append(", results=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1867970ybI> LIZ() {
        return this.LIZIZ;
    }

    public C427401ef(C427301ee c427301ee, List<C1867970ybI> list) {
        this.LIZ = c427301ee;
        this.LIZIZ = list;
    }
}
