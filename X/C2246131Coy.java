package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Coy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246131Coy {
    public String LIZ;
    public String LIZIZ;
    public final List<? extends TextExtraStruct> LIZJ;
    public final Emoji LIZLLL;
    public final String LJ;
    public final String LJFF;
    public Integer LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Function0<Unit> LJIIIZ;

    public C2246131Coy() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2246131Coy)) {
            return false;
        }
        C2246131Coy c2246131Coy = (C2246131Coy) obj;
        return Intrinsics.areEqual(this.LIZ, c2246131Coy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2246131Coy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2246131Coy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2246131Coy.LIZLLL) && Intrinsics.areEqual(this.LJ, c2246131Coy.LJ) && Intrinsics.areEqual(this.LJFF, c2246131Coy.LJFF) && Intrinsics.areEqual(this.LJI, c2246131Coy.LJI) && Intrinsics.areEqual(this.LJII, c2246131Coy.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2246131Coy.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2246131Coy.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<? extends TextExtraStruct> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Emoji emoji = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (emoji == null ? 0 : emoji.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIIZ;
        return iHashCode9 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentParams(aid=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", textExtraList=");
        sb.append(this.LIZJ);
        sb.append(", emoji=");
        sb.append(this.LIZLLL);
        sb.append(", channelId=");
        sb.append(this.LJ);
        sb.append(", city=");
        sb.append(this.LJFF);
        sb.append(", commentLevel=");
        sb.append(this.LJI);
        sb.append(", commentId=");
        sb.append(this.LJII);
        sb.append(", parentCommentId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", commentCallback=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2246131Coy(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = 0;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }
}
