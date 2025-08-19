package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284450Aye {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("gson_opt_enable")
    public final int LIZIZ;

    @SerializedName("support_sub_types")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C284450Aye)) {
            return false;
        }
        C284450Aye c284450Aye = (C284450Aye) obj;
        return this.LIZ == c284450Aye.LIZ && this.LIZIZ == c284450Aye.LIZIZ && Intrinsics.areEqual(this.LIZJ, c284450Aye.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2DitoDataDeserializerOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", gsonOptEnable=");
        sb.append(this.LIZIZ);
        sb.append(", supportSubTypes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C284450Aye() {
        this(0, 0, null);
    }

    public C284450Aye(int i, int i2, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
    }
}
