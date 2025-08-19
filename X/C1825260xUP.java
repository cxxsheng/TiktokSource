package X;

import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825260xUP {
    public final C0RRQ LIZ;
    public final InterfaceC699930RQu LIZIZ;
    public final InterfaceC700110RRm LIZJ;
    public LiveData<StickerViewState> LIZLLL;
    public Integer LJ;
    public Observable<Pair<Integer, Integer>> LJFF;
    public final boolean LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C1825260xUP() {
        this(null, 0 == true ? 1 : 0, false, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825260xUP)) {
            return false;
        }
        C1825260xUP c1825260xUP = (C1825260xUP) obj;
        return Intrinsics.areEqual(this.LIZ, c1825260xUP.LIZ) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZIZ, c1825260xUP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1825260xUP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1825260xUP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1825260xUP.LJ) && Intrinsics.areEqual(this.LJFF, c1825260xUP.LJFF) && this.LJI == c1825260xUP.LJI;
    }

    public final int hashCode() {
        C0RRQ c0rrq = this.LIZ;
        int iHashCode = (c0rrq == null ? 0 : c0rrq.hashCode()) * 31 * 31;
        InterfaceC699930RQu interfaceC699930RQu = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC699930RQu == null ? 0 : interfaceC699930RQu.hashCode())) * 31;
        InterfaceC700110RRm interfaceC700110RRm = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (interfaceC700110RRm == null ? 0 : interfaceC700110RRm.hashCode())) * 31;
        LiveData<StickerViewState> liveData = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (liveData == null ? 0 : liveData.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Observable<Pair<Integer, Integer>> observable = this.LJFF;
        return ((iHashCode5 + (observable != null ? observable.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Optional(viewMob=");
        sb.append(this.LIZ);
        sb.append(", lockStickerProcessor=");
        sb.append((Object) null);
        sb.append(", logger=");
        sb.append(this.LIZIZ);
        sb.append(", autoUseStickerMatcherController=");
        sb.append(this.LIZJ);
        sb.append(", stickerViewStateLiveData=");
        sb.append(this.LIZLLL);
        sb.append(", curSelectedPagerPosition=");
        sb.append(this.LJ);
        sb.append(", stickerCategoryFragmentSelectedObserver=");
        sb.append(this.LJFF);
        sb.append(", loadStickersOnCategoryVisible=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1825260xUP(C0RRQ c0rrq, InterfaceC699930RQu interfaceC699930RQu, boolean z, int i) {
        this((i & 1) != 0 ? null : c0rrq, (i & 4) != 0 ? null : interfaceC699930RQu, null, null, null, null, (i & 128) != 0 ? false : z);
    }

    public C1825260xUP(C0RRQ c0rrq, InterfaceC699930RQu interfaceC699930RQu, InterfaceC700110RRm interfaceC700110RRm, LiveData liveData, Integer num, Observable observable, boolean z) {
        this.LIZ = c0rrq;
        this.LIZIZ = interfaceC699930RQu;
        this.LIZJ = interfaceC700110RRm;
        this.LIZLLL = liveData;
        this.LJ = num;
        this.LJFF = observable;
        this.LJI = z;
    }
}
