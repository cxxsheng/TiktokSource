package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409230FuQ {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("condition")
    public final List<String> LIZIZ;

    @SerializedName("disable")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409230FuQ)) {
            return false;
        }
        C409230FuQ c409230FuQ = (C409230FuQ) obj;
        return Intrinsics.areEqual(this.LIZ, c409230FuQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409230FuQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409230FuQ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfig(name=");
        sb.append(this.LIZ);
        sb.append(", condition=");
        sb.append(this.LIZIZ);
        sb.append(", disable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C409230FuQ() {
        this(null, null, null);
    }

    public C409230FuQ(String str, List<String> list, List<String> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
