package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967130bAK {

    @SerializedName("scenes")
    public final List<C969690bES> LIZ;

    @SerializedName("recall_scenes")
    public final List<String> LIZIZ;

    @SerializedName("delay_request_bubble_data")
    public final C967120bAJ LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967130bAK)) {
            return false;
        }
        C967130bAK c967130bAK = (C967130bAK) obj;
        return Intrinsics.areEqual(this.LIZ, c967130bAK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967130bAK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967130bAK.LIZJ);
    }

    public final int hashCode() {
        List<C969690bES> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C967120bAJ c967120bAJ = this.LIZJ;
        return iHashCode2 + (c967120bAJ != null ? c967120bAJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachData(scenes=");
        sb.append(this.LIZ);
        sb.append(", recallScenes=");
        sb.append(this.LIZIZ);
        sb.append(", delayRequestBubbleData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C967120bAJ LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C969690bES> LIZJ() {
        return this.LIZ;
    }

    public C967130bAK() {
        this(null, null, null);
    }

    public C967130bAK(List<C969690bES> list, List<String> list2, C967120bAJ c967120bAJ) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c967120bAJ;
    }
}
