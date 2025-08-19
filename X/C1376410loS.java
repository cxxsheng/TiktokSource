package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376410loS {
    public final String LIZ;
    public final String LIZIZ;
    public final AigcEnhanceAlgorithmModel LIZJ;
    public final HashMap<String, Object> LIZLLL;
    public final InterfaceC768840Tz5<AIEnhanceApplyResourceModel> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376410loS)) {
            return false;
        }
        C1376410loS c1376410loS = (C1376410loS) obj;
        return Intrinsics.areEqual(this.LIZ, c1376410loS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1376410loS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1376410loS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1376410loS.LIZLLL) && Intrinsics.areEqual(this.LJ, c1376410loS.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5 = this.LJ;
        return iHashCode + (interfaceC768840Tz5 == null ? 0 : interfaceC768840Tz5.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhanceApplyResourceInput(creationId=");
        sb.append(this.LIZ);
        sb.append(", filePath=");
        sb.append(this.LIZIZ);
        sb.append(", feature=");
        sb.append(this.LIZJ);
        sb.append(", perfInfo=");
        sb.append(this.LIZLLL);
        sb.append(", listener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1376410loS(String str, String str2, AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel, HashMap map) {
        this(str, str2, aigcEnhanceAlgorithmModel, map, null);
    }

    public C1376410loS(String creationId, String filePath, AigcEnhanceAlgorithmModel feature, HashMap<String, Object> perfInfo, InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = creationId;
        this.LIZIZ = filePath;
        this.LIZJ = feature;
        this.LIZLLL = perfInfo;
        this.LJ = interfaceC768840Tz5;
    }
}
