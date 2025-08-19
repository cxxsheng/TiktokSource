package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SV3, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SV3 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final Function0<Unit> LJ;

    public C0SV3() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SV3)) {
            return false;
        }
        C0SV3 c0sv3 = (C0SV3) obj;
        return this.LIZ == c0sv3.LIZ && this.LIZIZ == c0sv3.LIZIZ && this.LIZJ == c0sv3.LIZJ && this.LIZLLL == c0sv3.LIZLLL && Intrinsics.areEqual(this.LJ, c0sv3.LJ);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        Function0<Unit> function0 = this.LJ;
        return i + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomItemConfig(addCustomItemInFirst=");
        sb.append(this.LIZ);
        sb.append(", customItemResource=");
        sb.append(this.LIZIZ);
        sb.append(", enableCustomSelector=");
        sb.append(this.LIZJ);
        sb.append(", customItemIcon=");
        sb.append(this.LIZLLL);
        sb.append(", onClearButtonClick=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SV3(Object obj) {
        this.LIZ = false;
        this.LIZIZ = R.drawable.__res_0x7f081bcf;
        this.LIZJ = false;
        this.LIZLLL = R.drawable.__res_0x7f081bc6;
        this.LJ = null;
    }
}
