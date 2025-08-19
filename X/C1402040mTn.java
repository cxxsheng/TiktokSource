package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402040mTn {
    public final FragmentActivity LIZ;
    public final Aweme LIZIZ;
    public final List<BrowseItem> LIZJ;
    public final long LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Function3<List<BrowseItem>, Long, Boolean, Unit> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1402040mTn)) {
            return false;
        }
        C1402040mTn c1402040mTn = (C1402040mTn) obj;
        return Intrinsics.areEqual(this.LIZ, c1402040mTn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1402040mTn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1402040mTn.LIZJ) && this.LIZLLL == c1402040mTn.LIZLLL && Intrinsics.areEqual(this.LJ, c1402040mTn.LJ) && Intrinsics.areEqual(this.LJFF, c1402040mTn.LJFF) && Intrinsics.areEqual(this.LJI, c1402040mTn.LJI) && Intrinsics.areEqual(this.LJII, c1402040mTn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1402040mTn.LJIIIIZZ);
    }

    public final int hashCode() {
        FragmentActivity fragmentActivity = this.LIZ;
        int iHashCode = (fragmentActivity == null ? 0 : fragmentActivity.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        List<BrowseItem> list = this.LIZJ;
        int iHashCode3 = list == null ? 0 : list.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LJ;
        int iHashCode4 = (i + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        return ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentBrowseClickParams(activity=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", visitorList=");
        sb.append(this.LIZJ);
        sb.append(", playUvCount=");
        sb.append(this.LIZLLL);
        sb.append(", expireTime=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(", enterFrom=");
        sb.append(this.LJI);
        sb.append(", insertUid=");
        sb.append(this.LJII);
        sb.append(", updateBrowseRecordCallBack=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1402040mTn(FragmentActivity fragmentActivity, Aweme aweme, List list, long j, Long l, String str, String str2, Function3 function3) {
        this(fragmentActivity, aweme, list, j, l, str, str2, null, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1402040mTn(FragmentActivity fragmentActivity, Aweme aweme, List<BrowseItem> list, long j, Long l, String str, String str2, String str3, Function3<? super List<BrowseItem>, ? super Long, ? super Boolean, Unit> updateBrowseRecordCallBack) {
        Intrinsics.checkNotNullParameter(updateBrowseRecordCallBack, "updateBrowseRecordCallBack");
        this.LIZ = fragmentActivity;
        this.LIZIZ = aweme;
        this.LIZJ = list;
        this.LIZLLL = j;
        this.LJ = l;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = updateBrowseRecordCallBack;
    }
}
