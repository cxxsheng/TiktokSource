package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagCommonModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0urm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724430urm {
    public final TagCommonModel LIZ;
    public final TagCommonModel LIZIZ;
    public final TagCommonModel LIZJ;
    public final TagCommonModel LIZLLL;
    public final TagCommonModel LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1724430urm)) {
            return false;
        }
        C1724430urm c1724430urm = (C1724430urm) obj;
        return Intrinsics.areEqual(this.LIZ, c1724430urm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1724430urm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1724430urm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1724430urm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1724430urm.LJ);
    }

    public final int hashCode() {
        TagCommonModel tagCommonModel = this.LIZ;
        int iHashCode = (tagCommonModel == null ? 0 : tagCommonModel.hashCode()) * 31;
        TagCommonModel tagCommonModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (tagCommonModel2 == null ? 0 : tagCommonModel2.hashCode())) * 31;
        TagCommonModel tagCommonModel3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (tagCommonModel3 == null ? 0 : tagCommonModel3.hashCode())) * 31;
        TagCommonModel tagCommonModel4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (tagCommonModel4 == null ? 0 : tagCommonModel4.hashCode())) * 31;
        TagCommonModel tagCommonModel5 = this.LJ;
        return iHashCode4 + (tagCommonModel5 != null ? tagCommonModel5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansValueTagState(purseClub=");
        sb.append(this.LIZ);
        sb.append(", highFans=");
        sb.append(this.LIZIZ);
        sb.append(", newClub=");
        sb.append(this.LIZJ);
        sb.append(", liveSubscribe=");
        sb.append(this.LIZLLL);
        sb.append(", ecomSubscribe=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1724430urm() {
        this(null, null, null, null, null);
    }

    public C1724430urm(TagCommonModel tagCommonModel, TagCommonModel tagCommonModel2, TagCommonModel tagCommonModel3, TagCommonModel tagCommonModel4, TagCommonModel tagCommonModel5) {
        this.LIZ = tagCommonModel;
        this.LIZIZ = tagCommonModel2;
        this.LIZJ = tagCommonModel3;
        this.LIZLLL = tagCommonModel4;
        this.LJ = tagCommonModel5;
    }
}
