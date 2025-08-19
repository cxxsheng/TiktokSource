package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515500K3l {

    @SerializedName("teen_profile_edit_guide_enable")
    public final boolean LIZ;

    @SerializedName("teen_profile_edit_guide_interval_use_server_time")
    public final boolean LIZIZ;

    @SerializedName("teen_profile_edit_guide_interval_list")
    public final List<Long> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C515500K3l)) {
            return false;
        }
        C515500K3l c515500K3l = (C515500K3l) obj;
        return this.LIZ == c515500K3l.LIZ && this.LIZIZ == c515500K3l.LIZIZ && Intrinsics.areEqual(this.LIZJ, c515500K3l.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<Long> list = this.LIZJ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenProfileEditGuide(enable=");
        sb.append(this.LIZ);
        sb.append(", useServerTime=");
        sb.append(this.LIZIZ);
        sb.append(", intervalList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<Long> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C515500K3l() {
        this(true, true, CollectionsKt__CollectionsKt.emptyList());
    }

    public C515500K3l(boolean z, boolean z2, List<Long> list) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
    }
}
