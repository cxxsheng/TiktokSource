package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aH6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932890aH6 implements InterfaceC932940aHB {
    public final List<FeedItem> LIZ;
    public final FeedExtra LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C930420aD7 LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C932890aH6() {
        boolean z = false;
        this(null, 0 == true ? 1 : 0, z, z, z, z, 0 == true ? 1 : 0, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C932890aH6)) {
            return false;
        }
        C932890aH6 c932890aH6 = (C932890aH6) obj;
        return Intrinsics.areEqual(this.LIZ, c932890aH6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c932890aH6.LIZIZ) && this.LIZJ == c932890aH6.LIZJ && this.LIZLLL == c932890aH6.LIZLLL && this.LJ == c932890aH6.LJ && this.LJFF == c932890aH6.LJFF && Intrinsics.areEqual(this.LJI, c932890aH6.LJI);
    }

    public final int hashCode() {
        List<FeedItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FeedExtra feedExtra = this.LIZIZ;
        int iHashCode2 = (((((((((iHashCode + (feedExtra == null ? 0 : feedExtra.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C930420aD7 c930420aD7 = this.LJI;
        return iHashCode2 + (c930420aD7 != null ? c930420aD7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalFeedData(previewDataList=");
        sb.append(this.LIZ);
        sb.append(", previewDataExtra=");
        sb.append(this.LIZIZ);
        sb.append(", consumed=");
        sb.append(this.LIZJ);
        sb.append(", fromInit=");
        sb.append(this.LIZLLL);
        sb.append(", needDiff=");
        sb.append(this.LJ);
        sb.append(", scrollToFirst=");
        sb.append(this.LJFF);
        sb.append(", historyData=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C932890aH6(List<? extends FeedItem> list, FeedExtra feedExtra, boolean z, boolean z2, boolean z3, boolean z4, C930420aD7 c930420aD7) {
        this.LIZ = list;
        this.LIZIZ = feedExtra;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = c930420aD7;
    }

    public static C932890aH6 LIZ(C932890aH6 c932890aH6, List list, FeedExtra feedExtra, boolean z, boolean z2, boolean z3, int i) {
        boolean z4;
        C930420aD7 c930420aD7;
        boolean z5 = z3;
        boolean z6 = z2;
        boolean z7 = z;
        FeedExtra feedExtra2 = feedExtra;
        List list2 = list;
        if ((i & 1) != 0) {
            list2 = c932890aH6.LIZ;
        }
        if ((i & 2) != 0) {
            feedExtra2 = c932890aH6.LIZIZ;
        }
        if ((i & 4) != 0) {
            z7 = c932890aH6.LIZJ;
        }
        if ((i & 8) != 0) {
            z4 = c932890aH6.LIZLLL;
        } else {
            z4 = false;
        }
        if ((i & 16) != 0) {
            z6 = c932890aH6.LJ;
        }
        if ((i & 32) != 0) {
            z5 = c932890aH6.LJFF;
        }
        if ((i & 64) != 0) {
            c930420aD7 = c932890aH6.LJI;
        } else {
            c930420aD7 = null;
        }
        return new C932890aH6(list2, feedExtra2, z7, z4, z6, z5, c930420aD7);
    }

    public /* synthetic */ C932890aH6(List list, FeedExtra feedExtra, boolean z, boolean z2, boolean z3, boolean z4, C930420aD7 c930420aD7, int i) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : feedExtra, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4, (i & 64) == 0 ? c930420aD7 : null);
    }
}
