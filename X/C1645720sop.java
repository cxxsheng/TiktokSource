package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645720sop {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1645720sop)) {
            return false;
        }
        C1645720sop c1645720sop = (C1645720sop) obj;
        return Intrinsics.areEqual(this.LIZ, c1645720sop.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1645720sop.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1645720sop.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1645720sop.LIZLLL) && Intrinsics.areEqual(this.LJ, c1645720sop.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiRecommendInfoModel(sliceId=");
        sb.append(this.LIZ);
        sb.append(", strategyScene=");
        sb.append(this.LIZIZ);
        sb.append(", giftInsertStatus=");
        sb.append(this.LIZJ);
        sb.append(", roomLiveScene=");
        sb.append(this.LIZLLL);
        sb.append(", strategyStickerContent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1645720sop() {
        this(null, null, "not_strategy", null, "");
    }

    public C1645720sop(String str, String str2, String giftInsertStatus, String str3, String strategyStickerContent) {
        Intrinsics.checkNotNullParameter(giftInsertStatus, "giftInsertStatus");
        Intrinsics.checkNotNullParameter(strategyStickerContent, "strategyStickerContent");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = giftInsertStatus;
        this.LIZLLL = str3;
        this.LJ = strategyStickerContent;
    }
}
