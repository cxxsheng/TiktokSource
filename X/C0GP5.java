package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GP5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GP5 {
    public final Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> LIZ;
    public final AiPortraitModelListResponse LIZIZ;
    public final Integer LIZJ;
    public final C0GP4 LIZLLL;
    public final boolean LJ;
    public final C0GP9 LJFF;
    public final boolean LJI;
    public final List<String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GP5)) {
            return false;
        }
        C0GP5 c0gp5 = (C0GP5) obj;
        return Intrinsics.areEqual(this.LIZ, c0gp5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gp5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gp5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gp5.LIZLLL) && this.LJ == c0gp5.LJ && Intrinsics.areEqual(this.LJFF, c0gp5.LJFF) && this.LJI == c0gp5.LJI && Intrinsics.areEqual(this.LJII, c0gp5.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (((((((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        List<String> list = this.LJII;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIProfilePortraitArchivesStates(curPortraitModel=");
        sb.append(this.LIZ);
        sb.append(", multiPortraitModelList=");
        sb.append(this.LIZIZ);
        sb.append(", screenWidth=");
        sb.append(this.LIZJ);
        sb.append(", recordList=");
        sb.append(this.LIZLLL);
        sb.append(", loraListHasMore=");
        sb.append(this.LJ);
        sb.append(", loraMultiPortraitStates=");
        sb.append(this.LJFF);
        sb.append(", isFromInspireBanner=");
        sb.append(this.LJI);
        sb.append(", unreadRecordList=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GP5(Pair<? extends AiPortraitTaskStatusEnum, AiProfileModelResponse> curPortraitModel, AiPortraitModelListResponse aiPortraitModelListResponse, Integer num, C0GP4 recordList, boolean z, C0GP9 loraMultiPortraitStates, boolean z2, List<String> list) {
        Intrinsics.checkNotNullParameter(curPortraitModel, "curPortraitModel");
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        Intrinsics.checkNotNullParameter(loraMultiPortraitStates, "loraMultiPortraitStates");
        this.LIZ = curPortraitModel;
        this.LIZIZ = aiPortraitModelListResponse;
        this.LIZJ = num;
        this.LIZLLL = recordList;
        this.LJ = z;
        this.LJFF = loraMultiPortraitStates;
        this.LJI = z2;
        this.LJII = list;
    }

    public static C0GP5 LIZ(C0GP5 c0gp5, Pair pair, AiPortraitModelListResponse aiPortraitModelListResponse, Integer num, C0GP4 c0gp4, boolean z, List list, int i) {
        C0GP9 loraMultiPortraitStates;
        boolean z2;
        boolean z3 = z;
        List list2 = list;
        C0GP4 recordList = c0gp4;
        Integer num2 = num;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        Pair curPortraitModel = pair;
        if ((i & 1) != 0) {
            curPortraitModel = c0gp5.LIZ;
        }
        if ((i & 2) != 0) {
            aiPortraitModelListResponse2 = c0gp5.LIZIZ;
        }
        if ((i & 4) != 0) {
            num2 = c0gp5.LIZJ;
        }
        if ((i & 8) != 0) {
            recordList = c0gp5.LIZLLL;
        }
        if ((i & 16) != 0) {
            z3 = c0gp5.LJ;
        }
        if ((i & 32) != 0) {
            loraMultiPortraitStates = c0gp5.LJFF;
        } else {
            loraMultiPortraitStates = null;
        }
        if ((i & 64) != 0) {
            z2 = c0gp5.LJI;
        } else {
            z2 = false;
        }
        if ((i & 128) != 0) {
            list2 = c0gp5.LJII;
        }
        c0gp5.getClass();
        Intrinsics.checkNotNullParameter(curPortraitModel, "curPortraitModel");
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        Intrinsics.checkNotNullParameter(loraMultiPortraitStates, "loraMultiPortraitStates");
        return new C0GP5(curPortraitModel, aiPortraitModelListResponse2, num2, recordList, z3, loraMultiPortraitStates, z2, list2);
    }
}
