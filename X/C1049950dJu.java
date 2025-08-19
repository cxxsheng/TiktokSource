package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049950dJu {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final CommentRoot<?> LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;

    public C1049950dJu() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1049950dJu)) {
            return false;
        }
        C1049950dJu c1049950dJu = (C1049950dJu) obj;
        return Intrinsics.areEqual(this.LIZ, c1049950dJu.LIZ) && this.LIZIZ == c1049950dJu.LIZIZ && this.LIZJ == c1049950dJu.LIZJ && this.LIZLLL == c1049950dJu.LIZLLL && Intrinsics.areEqual(this.LJ, c1049950dJu.LJ) && this.LJFF == c1049950dJu.LJFF && Intrinsics.areEqual(this.LJI, c1049950dJu.LJI) && Intrinsics.areEqual(this.LJII, c1049950dJu.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        CommentRoot<?> commentRoot = this.LJ;
        int iHashCode2 = (((iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentDeleteParameters(cid=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", channelId=");
        sb.append(this.LIZJ);
        sb.append(", isMultiDelete=");
        sb.append(this.LIZLLL);
        sb.append(", commentRoot=");
        sb.append(this.LJ);
        sb.append(", needBlock=");
        sb.append(this.LJFF);
        sb.append(", serviceId=");
        sb.append(this.LJI);
        sb.append(", commentScene=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1049950dJu(String str, int i, int i2, boolean z, CommentRoot commentRoot, boolean z2, String str2, String str3, int i3) {
        z = (i3 & 8) != 0 ? false : z;
        commentRoot = (i3 & 16) != 0 ? null : commentRoot;
        z2 = (i3 & 32) != 0 ? false : z2;
        str2 = (i3 & 64) != 0 ? null : str2;
        str3 = (i3 & 128) != 0 ? null : str3;
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = commentRoot;
        this.LJFF = z2;
        this.LJI = str2;
        this.LJII = str3;
    }
}
