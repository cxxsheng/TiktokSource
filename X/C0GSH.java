package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GSH {
    public final AiProfileModelResponse LIZ;
    public final AiPortraitModelListResponse LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GSH)) {
            return false;
        }
        C0GSH c0gsh = (C0GSH) obj;
        return Intrinsics.areEqual(this.LIZ, c0gsh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gsh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gsh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gsh.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gsh.LJ) && Intrinsics.areEqual(this.LJFF, c0gsh.LJFF);
    }

    public final int hashCode() {
        AiProfileModelResponse aiProfileModelResponse = this.LIZ;
        int iHashCode = (aiProfileModelResponse == null ? 0 : aiProfileModelResponse.hashCode()) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraMultiPortraitSwitchPanelState(aiPortraitModel=");
        sb.append(this.LIZ);
        sb.append(", multiPortraitModelList=");
        sb.append(this.LIZIZ);
        sb.append(", aiEntrance=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", aigcType=");
        sb.append(this.LJ);
        sb.append(", stickerId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GSH() {
        this(null, null, null, null, null, null);
    }

    public C0GSH(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, String str, String str2, String str3, String str4) {
        this.LIZ = aiProfileModelResponse;
        this.LIZIZ = aiPortraitModelListResponse;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
