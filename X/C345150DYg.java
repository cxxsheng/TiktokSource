package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345150DYg {

    @SerializedName("biz_identity")
    public final C0E6F LIZ;

    @SerializedName("feed")
    public final List<C20620615fl> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C345150DYg)) {
            return false;
        }
        C345150DYg c345150DYg = (C345150DYg) obj;
        return Intrinsics.areEqual(this.LIZ, c345150DYg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c345150DYg.LIZIZ);
    }

    public final int hashCode() {
        C0E6F c0e6f = this.LIZ;
        int iHashCode = (c0e6f == null ? 0 : c0e6f.hashCode()) * 31;
        List<C20620615fl> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeepFeedImpressionRequestData(bizIdentity=");
        sb.append(this.LIZ);
        sb.append(", feedList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C345150DYg() {
        this(new C0E6F(null, null), new ArrayList());
    }

    public C345150DYg(C0E6F c0e6f, List<C20620615fl> list) {
        this.LIZ = c0e6f;
        this.LIZIZ = list;
    }
}
