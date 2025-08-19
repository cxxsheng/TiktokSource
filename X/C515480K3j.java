package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515480K3j {

    @SerializedName("teen_publish_guide_enable")
    public final boolean LIZ;

    @SerializedName("teen_publish_guide_use_server_time")
    public final boolean LIZIZ;

    @SerializedName("teen_publish_guide_interval_list")
    public final List<Long> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C515480K3j)) {
            return false;
        }
        C515480K3j c515480K3j = (C515480K3j) obj;
        return this.LIZ == c515480K3j.LIZ && this.LIZIZ == c515480K3j.LIZIZ && Intrinsics.areEqual(this.LIZJ, c515480K3j.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<Long> list = this.LIZJ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenPublishGuide(enable=");
        sb.append(this.LIZ);
        sb.append(", useServerTime=");
        sb.append(this.LIZIZ);
        sb.append(", intervalList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C515480K3j() {
        this(true, false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C515480K3j(boolean z, boolean z2, List<Long> list) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
    }
}
