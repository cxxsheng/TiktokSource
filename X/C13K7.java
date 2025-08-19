package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13K7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13K7 {

    @SerializedName("music")
    public final C1EE1 LIZ;

    @SerializedName("aweme_list")
    public final List<C404850FnM> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13K7)) {
            return false;
        }
        C13K7 c13k7 = (C13K7) obj;
        return Intrinsics.areEqual(this.LIZ, c13k7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c13k7.LIZIZ);
    }

    public final int hashCode() {
        C1EE1 c1ee1 = this.LIZ;
        int iHashCode = (c1ee1 == null ? 0 : c1ee1.hashCode()) * 31;
        List<C404850FnM> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartDetail(music=");
        sb.append(this.LIZ);
        sb.append(", awemeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C404850FnM> LIZ() {
        return this.LIZIZ;
    }

    public final C1EE1 LIZIZ() {
        return this.LIZ;
    }

    public C13K7(C1EE1 c1ee1, List<C404850FnM> list) {
        this.LIZ = c1ee1;
        this.LIZIZ = list;
    }
}
