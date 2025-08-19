package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376420loT {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final HashMap<String, Object> LIZJ;
    public final boolean LIZLLL;
    public final InterfaceC768840Tz5<AigcEnhanceAlgorithmModel> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376420loT)) {
            return false;
        }
        C1376420loT c1376420loT = (C1376420loT) obj;
        return Intrinsics.areEqual(this.LIZ, c1376420loT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1376420loT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1376420loT.LIZJ) && this.LIZLLL == c1376420loT.LIZLLL && Intrinsics.areEqual(this.LJ, c1376420loT.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        InterfaceC768840Tz5<AigcEnhanceAlgorithmModel> interfaceC768840Tz5 = this.LJ;
        return iHashCode + (interfaceC768840Tz5 == null ? 0 : interfaceC768840Tz5.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhanceFeatureInput(creationId=");
        sb.append(this.LIZ);
        sb.append(", filePaths=");
        sb.append(this.LIZIZ);
        sb.append(", perfInfo=");
        sb.append(this.LIZJ);
        sb.append(", preloadEffects=");
        sb.append(this.LIZLLL);
        sb.append(", listener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1376420loT(String creationId, List<String> filePaths, HashMap<String, Object> perfInfo, boolean z, InterfaceC768840Tz5<AigcEnhanceAlgorithmModel> interfaceC768840Tz5) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(filePaths, "filePaths");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = creationId;
        this.LIZIZ = filePaths;
        this.LIZJ = perfInfo;
        this.LIZLLL = z;
        this.LJ = interfaceC768840Tz5;
    }

    public /* synthetic */ C1376420loT(String str, List list, HashMap map, boolean z, int i) {
        this(str, (List<String>) list, (HashMap<String, Object>) ((i & 4) != 0 ? new HashMap() : map), (i & 8) != 0 ? false : z, (InterfaceC768840Tz5<AigcEnhanceAlgorithmModel>) null);
    }
}
