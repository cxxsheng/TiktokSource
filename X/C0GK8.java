package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GK8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GK8 {
    public final boolean LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final AIGCUgcFusionToolsData LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GK8)) {
            return false;
        }
        C0GK8 c0gk8 = (C0GK8) obj;
        return this.LIZ == c0gk8.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gk8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gk8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gk8.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gk8.LJ) && Intrinsics.areEqual(this.LJFF, c0gk8.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.LJFF;
        return iHashCode4 + (aIGCUgcFusionToolsData != null ? aIGCUgcFusionToolsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyAIGCLoadingModel(isLoraNewPipeline=");
        sb.append(this.LIZ);
        sb.append(", isLoraUgc=");
        sb.append(this.LIZIZ);
        sb.append(", hasRole=");
        sb.append(this.LIZJ);
        sb.append(", personNum=");
        sb.append(this.LIZLLL);
        sb.append(", generateResourceType=");
        sb.append(this.LJ);
        sb.append(", ugcFusionData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GK8() {
        this(false, null, null, null, AigcMediaEnum.Image.getValue(), null);
    }

    public C0GK8(boolean z, Boolean bool, Boolean bool2, Integer num, String str, AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        this.LIZ = z;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = num;
        this.LJ = str;
        this.LJFF = aIGCUgcFusionToolsData;
    }
}
