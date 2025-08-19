package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04u5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1287404u5 {
    public final C1402430mUQ LIZ;
    public final Fragment LIZIZ;
    public final Function3<View, C1402430mUQ, Fragment, Unit> LIZJ;
    public final Function3<View, C1402430mUQ, Fragment, Unit> LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public C1287404u5() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1287404u5)) {
            return false;
        }
        C1287404u5 c1287404u5 = (C1287404u5) obj;
        return Intrinsics.areEqual(this.LIZ, c1287404u5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1287404u5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1287404u5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1287404u5.LIZLLL) && this.LJ == c1287404u5.LJ && this.LJFF == c1287404u5.LJFF;
    }

    public final int hashCode() {
        C1402430mUQ c1402430mUQ = this.LIZ;
        int iHashCode = (c1402430mUQ == null ? 0 : c1402430mUQ.hashCode()) * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        Function3<View, C1402430mUQ, Fragment, Unit> function3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function3<View, C1402430mUQ, Fragment, Unit> function32 = this.LIZLLL;
        return ((((iHashCode3 + (function32 != null ? function32.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentBrowseRecordParams(momentModel=");
        sb.append(this.LIZ);
        sb.append(", fragment=");
        sb.append(this.LIZIZ);
        sb.append(", clickMomentPartSee=");
        sb.append(this.LIZJ);
        sb.append(", clickBrowseRecordBar=");
        sb.append(this.LIZLLL);
        sb.append(", hasPartSeeBg=");
        sb.append(this.LJ);
        sb.append(", changeColor=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1287404u5(C1402430mUQ c1402430mUQ, Fragment fragment, Function3 function3) {
        this.LIZ = c1402430mUQ;
        this.LIZIZ = fragment;
        this.LIZJ = function3;
        this.LIZLLL = null;
        this.LJ = true;
        this.LJFF = 0;
    }
}
