package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMP {
    public final AICreationLoraCreatePortraitOnly LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final AICreationLoraCustomBusinessParams LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GMP)) {
            return false;
        }
        C0GMP c0gmp = (C0GMP) obj;
        return Intrinsics.areEqual(this.LIZ, c0gmp.LIZ) && this.LIZIZ == c0gmp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0gmp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gmp.LIZLLL) && this.LJ == c0gmp.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = this.LIZLLL;
        return ((iHashCode2 + (aICreationLoraCustomBusinessParams != null ? aICreationLoraCustomBusinessParams.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCLoraCreatePortraitOnlyJumperBizData(aiCreatePortraitOnly=");
        sb.append(this.LIZ);
        sb.append(", loraAIMaterialType=");
        sb.append(this.LIZIZ);
        sb.append(", aiRoleEnterMethod=");
        sb.append(this.LIZJ);
        sb.append(", aiLoraCustomParams=");
        sb.append(this.LIZLLL);
        sb.append(", forceDark=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GMP(AICreationLoraCreatePortraitOnly aiCreatePortraitOnly, int i, String str, AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams, boolean z, int i2) {
        i = (i2 & 2) != 0 ? 1 : i;
        str = (i2 & 4) != 0 ? null : str;
        aICreationLoraCustomBusinessParams = (i2 & 8) != 0 ? null : aICreationLoraCustomBusinessParams;
        z = (i2 & 16) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(aiCreatePortraitOnly, "aiCreatePortraitOnly");
        this.LIZ = aiCreatePortraitOnly;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = aICreationLoraCustomBusinessParams;
        this.LJ = z;
    }
}
