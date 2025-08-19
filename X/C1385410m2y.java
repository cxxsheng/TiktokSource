package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385410m2y {
    public final RedPacketInfo LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1385410m2y)) {
            return false;
        }
        C1385410m2y c1385410m2y = (C1385410m2y) obj;
        return Intrinsics.areEqual(this.LIZ, c1385410m2y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1385410m2y.LIZIZ) && this.LIZJ == c1385410m2y.LIZJ && this.LIZLLL == c1385410m2y.LIZLLL && Intrinsics.areEqual(this.LJ, c1385410m2y.LJ);
    }

    public final int hashCode() {
        RedPacketInfo redPacketInfo = this.LIZ;
        int iHashCode = (((((((redPacketInfo == null ? 0 : redPacketInfo.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketInitData(redPacketInfo=");
        sb.append(this.LIZ);
        sb.append(", creationId=");
        sb.append(this.LIZIZ);
        sb.append(", isAnswerQuestionTemplateVideo=");
        sb.append(this.LIZJ);
        sb.append(", hasFlashMobSticker=");
        sb.append(this.LIZLLL);
        sb.append(", activityMobJson=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1385410m2y() {
        this(null, "", false, false, null);
    }

    public C1385410m2y(RedPacketInfo redPacketInfo, String creationId, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = redPacketInfo;
        this.LIZIZ = creationId;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str;
    }
}
