package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19cM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21618719cM {
    public int LIZ;
    public final String LIZIZ;
    public final CoCreatorStruct LIZJ;
    public final boolean LIZLLL;
    public final ArrayList<CoCreatorStruct> LJ;
    public final Map<String, Object> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C21618719cM() {
        this(0, (CoCreatorStruct) null, (boolean) (0 == true ? 1 : 0), (ArrayList) (0 == true ? 1 : 0), (Map) (0 == true ? 1 : 0), 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21618719cM)) {
            return false;
        }
        C21618719cM c21618719cM = (C21618719cM) obj;
        return this.LIZ == c21618719cM.LIZ && Intrinsics.areEqual(this.LIZIZ, c21618719cM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21618719cM.LIZJ) && this.LIZLLL == c21618719cM.LIZLLL && Intrinsics.areEqual(this.LJ, c21618719cM.LJ) && Intrinsics.areEqual(this.LJFF, c21618719cM.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        CoCreatorStruct coCreatorStruct = this.LIZJ;
        int iHashCode2 = (((iHashCode + (coCreatorStruct == null ? 0 : coCreatorStruct.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        ArrayList<CoCreatorStruct> arrayList = this.LJ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Map<String, Object> map = this.LJFF;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemData(viewType=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", creator=");
        sb.append(this.LIZJ);
        sb.append(", invite=");
        sb.append(this.LIZLLL);
        sb.append(", rowGroup=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21618719cM(int i, String str, CoCreatorStruct coCreatorStruct, boolean z, ArrayList<CoCreatorStruct> arrayList, Map<String, Object> map) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = coCreatorStruct;
        this.LIZLLL = z;
        this.LJ = arrayList;
        this.LJFF = map;
    }

    public /* synthetic */ C21618719cM(int i, CoCreatorStruct coCreatorStruct, boolean z, ArrayList arrayList, Map map, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (String) null, (i2 & 4) != 0 ? null : coCreatorStruct, (i2 & 8) != 0 ? false : z, (ArrayList<CoCreatorStruct>) ((i2 & 16) != 0 ? null : arrayList), (Map<String, Object>) ((i2 & 32) != 0 ? new LinkedHashMap() : map));
    }
}
