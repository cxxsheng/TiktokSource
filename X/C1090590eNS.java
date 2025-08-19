package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090590eNS {

    @SerializedName("interactive")
    public List<String> LIZ;

    @SerializedName("share")
    public List<String> LIZIZ;

    @SerializedName("feedback_control")
    public List<String> LIZJ;

    @SerializedName("config")
    public List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1090590eNS)) {
            return false;
        }
        C1090590eNS c1090590eNS = (C1090590eNS) obj;
        return Intrinsics.areEqual(this.LIZ, c1090590eNS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1090590eNS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1090590eNS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1090590eNS.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LIZLLL;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(interactive=");
        sb.append(this.LIZ);
        sb.append(", share=");
        sb.append(this.LIZIZ);
        sb.append(", feedbackAndControl=");
        sb.append(this.LIZJ);
        sb.append(", config=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public C1090590eNS() {
        this(null, null, null, null);
    }

    public final void LJ(List<String> list) {
        this.LIZLLL = list;
    }

    public final void LJFF(List<String> list) {
        this.LIZJ = list;
    }

    public final void LJI(List<String> list) {
        this.LIZ = list;
    }

    public final void LJII(List<String> list) {
        this.LIZIZ = list;
    }

    public C1090590eNS(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
    }
}
