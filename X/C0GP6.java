package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GP6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GP6 {
    public final Pair<FetchTaskStatus, List<InterfaceC419050GOm>> LIZ;
    public final Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> LIZIZ;
    public final AiPortraitModelListResponse LIZJ;
    public final Integer LIZLLL;
    public final Pair<FetchTaskStatus, List<AigcGenerationStruct>> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GP6)) {
            return false;
        }
        C0GP6 c0gp6 = (C0GP6) obj;
        return Intrinsics.areEqual(this.LIZ, c0gp6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gp6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gp6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gp6.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gp6.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LIZJ;
        int iHashCode2 = (iHashCode + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIProfilePortraitHomepageStates(loraWallData=");
        sb.append(this.LIZ);
        sb.append(", curPortraitModel=");
        sb.append(this.LIZIZ);
        sb.append(", multiPortraitModel=");
        sb.append(this.LIZJ);
        sb.append(", screenWidth=");
        sb.append(this.LIZLLL);
        sb.append(", recordList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GP6(Pair<? extends FetchTaskStatus, ? extends List<? extends InterfaceC419050GOm>> loraWallData, Pair<? extends AiPortraitTaskStatusEnum, AiProfileModelResponse> curPortraitModel, AiPortraitModelListResponse aiPortraitModelListResponse, Integer num, Pair<? extends FetchTaskStatus, ? extends List<AigcGenerationStruct>> recordList) {
        Intrinsics.checkNotNullParameter(loraWallData, "loraWallData");
        Intrinsics.checkNotNullParameter(curPortraitModel, "curPortraitModel");
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        this.LIZ = loraWallData;
        this.LIZIZ = curPortraitModel;
        this.LIZJ = aiPortraitModelListResponse;
        this.LIZLLL = num;
        this.LJ = recordList;
    }

    public static C0GP6 LIZ(C0GP6 c0gp6, Pair pair, Pair pair2, AiPortraitModelListResponse aiPortraitModelListResponse, Integer num, Pair pair3, int i) {
        Pair recordList = pair3;
        Integer num2 = num;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        Pair curPortraitModel = pair2;
        Pair loraWallData = pair;
        if ((i & 1) != 0) {
            loraWallData = c0gp6.LIZ;
        }
        if ((i & 2) != 0) {
            curPortraitModel = c0gp6.LIZIZ;
        }
        if ((i & 4) != 0) {
            aiPortraitModelListResponse2 = c0gp6.LIZJ;
        }
        if ((i & 8) != 0) {
            num2 = c0gp6.LIZLLL;
        }
        if ((i & 16) != 0) {
            recordList = c0gp6.LJ;
        }
        c0gp6.getClass();
        Intrinsics.checkNotNullParameter(loraWallData, "loraWallData");
        Intrinsics.checkNotNullParameter(curPortraitModel, "curPortraitModel");
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        return new C0GP6(loraWallData, curPortraitModel, aiPortraitModelListResponse2, num2, recordList);
    }
}
