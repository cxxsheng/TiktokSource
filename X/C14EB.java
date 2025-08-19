package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tablandback.BackComponentConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14EB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14EB {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("preload_size")
    public Integer LIZIZ;

    @SerializedName("support_enter_from")
    public List<String> LIZJ;

    @SerializedName("roll_back_config")
    public BackComponentConfig LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14EB)) {
            return false;
        }
        C14EB c14eb = (C14EB) obj;
        return Intrinsics.areEqual(this.LIZ, c14eb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14eb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14eb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14eb.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        BackComponentConfig backComponentConfig = this.LIZLLL;
        return iHashCode3 + (backComponentConfig != null ? backComponentConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTabGuideConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", preload_size=");
        sb.append(this.LIZIZ);
        sb.append(", supportEnterFrom=");
        sb.append(this.LIZJ);
        sb.append(", backComponentConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackComponentConfig LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C14EB() {
        this(0, 0, null, null);
    }

    public final void LJ(BackComponentConfig backComponentConfig) {
        this.LIZLLL = backComponentConfig;
    }

    public final void LJFF(Integer num) {
        this.LIZ = num;
    }

    public final void LJI(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJII(List<String> list) {
        this.LIZJ = list;
    }

    public C14EB(Integer num, Integer num2, List<String> list, BackComponentConfig backComponentConfig) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
        this.LIZLLL = backComponentConfig;
    }
}
