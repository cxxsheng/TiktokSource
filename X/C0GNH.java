package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GNH {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final AiGenerationTaskMediaEnum LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final Integer LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C0GNH() {
        this((String) null, (Integer) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (AiGenerationTaskMediaEnum) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GNH)) {
            return false;
        }
        C0GNH c0gnh = (C0GNH) obj;
        return Intrinsics.areEqual(this.LIZ, c0gnh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gnh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gnh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gnh.LIZLLL) && this.LJ == c0gnh.LJ && Intrinsics.areEqual(this.LJFF, c0gnh.LJFF) && Intrinsics.areEqual(this.LJI, c0gnh.LJI) && Intrinsics.areEqual(this.LJII, c0gnh.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum = this.LJ;
        int iHashCode5 = (iHashCode4 + (aiGenerationTaskMediaEnum == null ? 0 : aiGenerationTaskMediaEnum.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num3 = this.LJII;
        return iHashCode7 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAICreationLoadingMobParams(taskId=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", serverTaskId=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(", aigcMediaEnum=");
        sb.append(this.LJ);
        sb.append(", aigcType=");
        sb.append(this.LJFF);
        sb.append(", isAsync=");
        sb.append(this.LJI);
        sb.append(", refImageCnt=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GNH(String str, Integer num, String str2, Integer num2, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, String str3, Boolean bool, Integer num3) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = num2;
        this.LJ = aiGenerationTaskMediaEnum;
        this.LJFF = str3;
        this.LJI = bool;
        this.LJII = num3;
    }

    public /* synthetic */ C0GNH(String str, Integer num, String str2, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, String str3, Boolean bool, Integer num2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (Integer) null, (i & 16) != 0 ? null : aiGenerationTaskMediaEnum, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? null : num2);
    }
}
