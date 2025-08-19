package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968470bCU implements DetailPageViewItemProps {
    public final String LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final List<CommentDetail> LIZLLL;
    public final C2553609sp LJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968470bCU)) {
            return false;
        }
        C968470bCU c968470bCU = (C968470bCU) obj;
        return Intrinsics.areEqual(this.LIZ, c968470bCU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968470bCU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968470bCU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968470bCU.LIZLLL) && Intrinsics.areEqual(this.LJ, c968470bCU.LJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 2;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<CommentDetail> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        C2553609sp c2553609sp = this.LJ;
        return iHashCode4 + (c2553609sp != null ? c2553609sp.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailCommentProps(ID=");
        sb.append(this.LIZ);
        sb.append(", totalComment=");
        sb.append(this.LIZIZ);
        sb.append(", packageName=");
        sb.append(this.LIZJ);
        sb.append(", comment=");
        sb.append(this.LIZLLL);
        sb.append(", commentEntryData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C968470bCU(String ID, Long l, String str, List<? extends CommentDetail> list, C2553609sp c2553609sp) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = list;
        this.LJ = c2553609sp;
    }
}
