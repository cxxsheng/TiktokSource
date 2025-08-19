package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.livesdk.profile.VSProgramListFragment;
import com.bytedance.livesdk.profile.view.VSProgramAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931000aE3 {
    public final InterfaceC931010aE4 LIZ;
    public final C931110aEE LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public RecyclerView LJII;
    public final VSProgramAdapter LJIIIIZZ;
    public final VSProgramListFragment LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C931000aE3)) {
            return false;
        }
        C931000aE3 c931000aE3 = (C931000aE3) obj;
        return Intrinsics.areEqual(this.LIZ, c931000aE3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c931000aE3.LIZIZ) && this.LIZJ == c931000aE3.LIZJ && this.LIZLLL == c931000aE3.LIZLLL && Intrinsics.areEqual(this.LJ, c931000aE3.LJ) && Intrinsics.areEqual(this.LJFF, c931000aE3.LJFF) && Intrinsics.areEqual(this.LJI, c931000aE3.LJI) && Intrinsics.areEqual(this.LJII, c931000aE3.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c931000aE3.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c931000aE3.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C931110aEE c931110aEE = this.LIZIZ;
        int iHashCode2 = c931110aEE == null ? 0 : c931110aEE.hashCode();
        long j = this.LIZJ;
        int i = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode3 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        RecyclerView recyclerView = this.LJII;
        int iHashCode5 = (iHashCode4 + (recyclerView == null ? 0 : recyclerView.hashCode())) * 31;
        VSProgramAdapter vSProgramAdapter = this.LJIIIIZZ;
        return ((iHashCode5 + (vSProgramAdapter != null ? vSProgramAdapter.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterLocationStrategyParam(mHostService=");
        sb.append(this.LIZ);
        sb.append(", mLocateAwemePresenter=");
        sb.append(this.LIZIZ);
        sb.append(", mVSBarSelectItemId=");
        sb.append(this.LIZJ);
        sb.append(", mIsEnterAwemeHasVSBar=");
        sb.append(this.LIZLLL);
        sb.append(", mEnterAwemeVideoId=");
        sb.append(this.LJ);
        sb.append(", mUserId=");
        sb.append(this.LJFF);
        sb.append(", mPreviousPage=");
        sb.append(this.LJI);
        sb.append(", mListView=");
        sb.append(this.LJII);
        sb.append(", mProgramAdapter=");
        sb.append(this.LJIIIIZZ);
        sb.append(", fragment=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C931000aE3(InterfaceC931010aE4 mHostService, C931110aEE c931110aEE, long j, boolean z, String str, String str2, String mPreviousPage, RecyclerView recyclerView, VSProgramAdapter vSProgramAdapter, VSProgramListFragment fragment) {
        Intrinsics.checkNotNullParameter(mHostService, "mHostService");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = mHostService;
        this.LIZIZ = c931110aEE;
        this.LIZJ = j;
        this.LIZLLL = z;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = mPreviousPage;
        this.LJII = recyclerView;
        this.LJIIIIZZ = vSProgramAdapter;
        this.LJIIIZ = fragment;
    }
}
