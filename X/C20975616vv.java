package X;

import com.bytedance.android.livesdk.link.model.ISurvivalConfig;
import com.bytedance.android.livesdk.link.model.ISurvivalInfoRef$IAnchorInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20975616vv {
    public final ISurvivalConfig.IStage LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final Map<String, ISurvivalInfoRef$IAnchorInfo> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20975616vv)) {
            return false;
        }
        C20975616vv c20975616vv = (C20975616vv) obj;
        return Intrinsics.areEqual(this.LIZ, c20975616vv.LIZ) && this.LIZIZ == c20975616vv.LIZIZ && this.LIZJ == c20975616vv.LIZJ && this.LIZLLL == c20975616vv.LIZLLL && Intrinsics.areEqual(this.LJ, c20975616vv.LJ);
    }

    public final int hashCode() {
        ISurvivalConfig.IStage iStage = this.LIZ;
        int iHashCode = (((iStage == null ? 0 : iStage.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        return ((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleStageInfo(stage=");
        ISurvivalConfig.IStage iStage = this.LIZ;
        if (iStage != null) {
            strLIZ = C0PH7.LIZ(iStage);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(", stageIndex=");
        sb.append(this.LIZIZ);
        sb.append(", stageEndTs=");
        sb.append(this.LIZJ);
        sb.append(", lastStage=");
        sb.append(this.LIZLLL);
        sb.append(", anchorStatusMap=");
        sb.append(C0PH7.LIZJ(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20975616vv(ISurvivalConfig.IStage iStage, int i, long j, boolean z, Map<String, ? extends ISurvivalInfoRef$IAnchorInfo> anchorStatusMap) {
        Intrinsics.checkNotNullParameter(anchorStatusMap, "anchorStatusMap");
        this.LIZ = iStage;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = z;
        this.LJ = anchorStatusMap;
    }
}
