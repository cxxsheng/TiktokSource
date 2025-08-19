package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.base.model.GroupJoinStatus;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19691811uL implements DetailPageViewItemProps {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final ImageModel LJI;
    public final GroupJoinStatus LJII;
    public final List<C2511709m4> LJIIIIZZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19691811uL)) {
            return false;
        }
        C19691811uL c19691811uL = (C19691811uL) obj;
        return Intrinsics.areEqual(this.LIZ, c19691811uL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19691811uL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19691811uL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19691811uL.LIZLLL) && Intrinsics.areEqual(this.LJ, c19691811uL.LJ) && Intrinsics.areEqual(this.LJFF, c19691811uL.LJFF) && Intrinsics.areEqual(this.LJI, c19691811uL.LJI) && this.LJII == c19691811uL.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c19691811uL.LJIIIIZZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 7;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ImageModel imageModel = this.LJI;
        int iHashCode7 = (((iHashCode6 + (imageModel == null ? 0 : imageModel.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        List<C2511709m4> list = this.LJIIIIZZ;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceGamePlayGroupProps(ID=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", groupName=");
        sb.append(this.LIZJ);
        sb.append(", groupOwnerId=");
        sb.append(this.LIZLLL);
        sb.append(", groupMembersNum=");
        sb.append(this.LJ);
        sb.append(", groupDes=");
        sb.append(this.LJFF);
        sb.append(", portrait=");
        sb.append(this.LJI);
        sb.append(", groupJoinStatus=");
        sb.append(this.LJII);
        sb.append(", joinLimit=");
        sb.append(this.LJIIIIZZ);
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

    public C19691811uL(String ID, String str, String str2, String str3, Long l, String str4, ImageModel imageModel, GroupJoinStatus groupJoinStatus, List<C2511709m4> list) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(groupJoinStatus, "groupJoinStatus");
        this.LIZ = ID;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = l;
        this.LJFF = str4;
        this.LJI = imageModel;
        this.LJII = groupJoinStatus;
        this.LJIIIIZZ = list;
    }
}
