package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.LoadallType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840480xsx {
    public final boolean LIZ;
    public final LoadallType LIZIZ;
    public final boolean LIZJ;
    public final List<IMContact> LIZLLL;
    public final List<C1840570xt6> LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840480xsx)) {
            return false;
        }
        C1840480xsx c1840480xsx = (C1840480xsx) obj;
        return this.LIZ == c1840480xsx.LIZ && this.LIZIZ == c1840480xsx.LIZIZ && this.LIZJ == c1840480xsx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1840480xsx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1840480xsx.LJ) && this.LJFF == c1840480xsx.LJFF;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        List<C1840570xt6> list = this.LJ;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactData(isFromRefresh=");
        sb.append(this.LIZ);
        sb.append(", loadallType=");
        sb.append(this.LIZIZ);
        sb.append(", isFromSearch=");
        sb.append(this.LIZJ);
        sb.append(", contactList=");
        sb.append(this.LIZLLL);
        sb.append(", sectionList=");
        sb.append(this.LJ);
        sb.append(", hasMore=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840480xsx(boolean z, LoadallType loadallType, boolean z2, List<IMContact> contactList, List<C1840570xt6> list, boolean z3) {
        Intrinsics.checkNotNullParameter(loadallType, "loadallType");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        this.LIZ = z;
        this.LIZIZ = loadallType;
        this.LIZJ = z2;
        this.LIZLLL = contactList;
        this.LJ = list;
        this.LJFF = z3;
    }
}
