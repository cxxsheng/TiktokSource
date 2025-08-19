package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283570AxE<T> {

    @SerializedName("value")
    public final T LIZ;

    @SerializedName("ad_from")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C283570AxE)) {
            return false;
        }
        C283570AxE c283570AxE = (C283570AxE) obj;
        return Intrinsics.areEqual(this.LIZ, c283570AxE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c283570AxE.LIZIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbTestAdFromParams(value=");
        sb.append(this.LIZ);
        sb.append(", adFromList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final T LIZIZ() {
        return this.LIZ;
    }

    public C283570AxE(T t2, List<String> list) {
        this.LIZ = t2;
        this.LIZIZ = list;
    }
}
