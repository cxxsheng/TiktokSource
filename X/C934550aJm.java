package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934550aJm {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<String> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C934550aJm() {
        this(null, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C934550aJm)) {
            return false;
        }
        C934550aJm c934550aJm = (C934550aJm) obj;
        return Intrinsics.areEqual(this.LIZ, c934550aJm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c934550aJm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c934550aJm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c934550aJm.LIZLLL) && Intrinsics.areEqual(this.LJ, c934550aJm.LJ) && Intrinsics.areEqual(this.LJFF, c934550aJm.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.LJFF;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdDownloadExtObj(refer=");
        sb.append(this.LIZ);
        sb.append(", adExtraData=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(", clickTrackUrlList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C934550aJm(String str, JSONObject jSONObject, int i) {
        JSONObject jSONObject2 = jSONObject;
        this((i & 1) != 0 ? null : str, (i & 4) != 0 ? "0" : null, null, null, null, (i & 2) != 0 ? null : jSONObject2);
    }

    public C934550aJm(String str, String id, String str2, String str3, List list, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZJ = id;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = list;
    }
}
