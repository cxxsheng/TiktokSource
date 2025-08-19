package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871480Y0p {
    public final String LIZ;
    public final int LIZIZ;
    public final Function0<Unit> LIZJ;

    public /* synthetic */ C871480Y0p() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C871480Y0p)) {
            return false;
        }
        C871480Y0p c871480Y0p = (C871480Y0p) obj;
        return Intrinsics.areEqual(this.LIZ, c871480Y0p.LIZ) && this.LIZIZ == c871480Y0p.LIZIZ && Intrinsics.areEqual(this.LIZJ, c871480Y0p.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Function0<Unit> function0 = this.LIZJ;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleConfig(titleName=");
        sb.append(this.LIZ);
        sb.append(", titleColor=");
        sb.append(this.LIZIZ);
        sb.append(", onClickTitle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C871480Y0p(int i, String titleName, Function0 function0) {
        Intrinsics.checkNotNullParameter(titleName, "titleName");
        this.LIZ = titleName;
        this.LIZIZ = i;
        this.LIZJ = function0;
    }
}
