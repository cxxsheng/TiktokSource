package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SOM {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final View LIZLLL;
    public final Function0<Unit> LJ;

    public C0SOM() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SOM)) {
            return false;
        }
        C0SOM c0som = (C0SOM) obj;
        return Intrinsics.areEqual(this.LIZ, c0som.LIZ) && this.LIZIZ == c0som.LIZIZ && this.LIZJ == c0som.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0som.LIZLLL) && Intrinsics.areEqual(this.LJ, c0som.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        View view = this.LIZLLL;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        Function0<Unit> function0 = this.LJ;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarConfig(panelName=");
        sb.append(this.LIZ);
        sb.append(", confirmIcon=");
        sb.append(this.LIZIZ);
        sb.append(", enableExtendFunction=");
        sb.append(this.LIZJ);
        sb.append(", extendFunctionView=");
        sb.append(this.LIZLLL);
        sb.append(", onExtendViewClick=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SOM(Object obj) {
        this.LIZ = "";
        this.LIZIZ = R.drawable.__res_0x7f081bc9;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
