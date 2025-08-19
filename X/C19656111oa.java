package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19656111oa implements DetailPageViewItemProps {
    public final String LIZ;
    public final String LIZIZ;
    public final C19656011oZ LIZJ;
    public final Integer LIZLLL;
    public final C19659011p3<DetailPageViewItemProps> LJ;
    public final C19656211ob LJFF;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19656111oa)) {
            return false;
        }
        C19656111oa c19656111oa = (C19656111oa) obj;
        return Intrinsics.areEqual(this.LIZ, c19656111oa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19656111oa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19656111oa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19656111oa.LIZLLL) && Intrinsics.areEqual(this.LJ, c19656111oa.LJ) && Intrinsics.areEqual(this.LJFF, c19656111oa.LJFF);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 101;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C19659011p3<DetailPageViewItemProps> c19659011p3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (c19659011p3 == null ? 0 : c19659011p3.hashCode())) * 31;
        C19656211ob c19656211ob = this.LJFF;
        return iHashCode3 + (c19656211ob != null ? c19656211ob.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColListProp(ID=");
        sb.append(this.LIZ);
        sb.append(", _id=");
        sb.append(this.LIZIZ);
        sb.append(", selfProps=");
        sb.append(this.LIZJ);
        sb.append(", listSize=");
        sb.append(this.LIZLLL);
        sb.append(", list=");
        sb.append(this.LJ);
        sb.append(", style=");
        sb.append(this.LJFF);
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

    public C19656111oa(String ID, String _id, C19656011oZ selfProps, Integer num, C19659011p3<DetailPageViewItemProps> c19659011p3, C19656211ob c19656211ob) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(_id, "_id");
        Intrinsics.checkNotNullParameter(selfProps, "selfProps");
        this.LIZ = ID;
        this.LIZIZ = _id;
        this.LIZJ = selfProps;
        this.LIZLLL = num;
        this.LJ = c19659011p3;
        this.LJFF = c19656211ob;
    }
}
