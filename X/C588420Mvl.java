package X;

import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0Mvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588420Mvl {
    public final String LIZ;
    public String LIZIZ;
    public final CoroutineScope LIZJ;
    public final InterfaceC588430Mvm LIZLLL;
    public final ECHybridRecyclerView LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C588420Mvl)) {
            return false;
        }
        C588420Mvl c588420Mvl = (C588420Mvl) obj;
        return Intrinsics.areEqual(this.LIZ, c588420Mvl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c588420Mvl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c588420Mvl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c588420Mvl.LIZLLL) && Intrinsics.areEqual(this.LJ, c588420Mvl.LJ) && this.LJFF == c588420Mvl.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC588430Mvm interfaceC588430Mvm = this.LIZLLL;
        int iHashCode2 = (iHashCode + (interfaceC588430Mvm == null ? 0 : interfaceC588430Mvm.hashCode())) * 31;
        ECHybridRecyclerView eCHybridRecyclerView = this.LJ;
        return ((iHashCode2 + (eCHybridRecyclerView != null ? eCHybridRecyclerView.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExposureTimeContext(pageName=");
        sb.append(this.LIZ);
        sb.append(", btm=");
        sb.append(this.LIZIZ);
        sb.append(", scope=");
        sb.append(this.LIZJ);
        sb.append(", shelterHelp=");
        sb.append(this.LIZLLL);
        sb.append(", recyclerView=");
        sb.append(this.LJ);
        sb.append(", isNestScene=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C588420Mvl(String pageName, String btm, CoroutineScope scope, InterfaceC588430Mvm interfaceC588430Mvm, ECHybridRecyclerView eCHybridRecyclerView, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = pageName;
        this.LIZIZ = btm;
        this.LIZJ = scope;
        this.LIZLLL = interfaceC588430Mvm;
        this.LJ = eCHybridRecyclerView;
        this.LJFF = z;
    }
}
