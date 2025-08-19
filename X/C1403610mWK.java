package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403610mWK {
    public final IMomentPageFloorViewModel.FLOOR LIZ;
    public final InterfaceC1403590mWI LIZIZ;
    public final InterfaceC1403590mWI LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1403610mWK)) {
            return false;
        }
        C1403610mWK c1403610mWK = (C1403610mWK) obj;
        return this.LIZ == c1403610mWK.LIZ && Intrinsics.areEqual(this.LIZIZ, c1403610mWK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1403610mWK.LIZJ) && this.LIZLLL == c1403610mWK.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC1403590mWI interfaceC1403590mWI = this.LIZIZ;
        return ((((iHashCode + (interfaceC1403590mWI == null ? 0 : interfaceC1403590mWI.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetPageFloorEvent(floor=");
        sb.append(this.LIZ);
        sb.append(", lastContent=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", anim=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1403610mWK(IMomentPageFloorViewModel.FLOOR floor, InterfaceC1403590mWI interfaceC1403590mWI, InterfaceC1403590mWI content, boolean z) {
        Intrinsics.checkNotNullParameter(floor, "floor");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = floor;
        this.LIZIZ = interfaceC1403590mWI;
        this.LIZJ = content;
        this.LIZLLL = z;
    }
}
