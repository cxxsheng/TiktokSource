package X;

import android.view.View;
import android.view.ViewStub;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252481CzD {
    public final ViewStub LIZ;
    public View LIZIZ;
    public Disposable LIZJ;
    public InterfaceC2213241Bd1 LIZLLL;
    public boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2252481CzD)) {
            return false;
        }
        C2252481CzD c2252481CzD = (C2252481CzD) obj;
        return Intrinsics.areEqual(this.LIZ, c2252481CzD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2252481CzD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2252481CzD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2252481CzD.LIZLLL) && this.LJ == c2252481CzD.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        Disposable disposable = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (disposable == null ? 0 : disposable.hashCode())) * 31;
        InterfaceC2213241Bd1 interfaceC2213241Bd1 = this.LIZLLL;
        return ((iHashCode3 + (interfaceC2213241Bd1 != null ? interfaceC2213241Bd1.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntranceInfo(entrance=");
        sb.append(this.LIZ);
        sb.append(", inflate=");
        sb.append(this.LIZIZ);
        sb.append(", queryTask=");
        sb.append(this.LIZJ);
        sb.append(", draftCountObserver=");
        sb.append(this.LIZLLL);
        sb.append(", hasShown=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2252481CzD(ViewStub entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LIZ = entrance;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = false;
    }
}
