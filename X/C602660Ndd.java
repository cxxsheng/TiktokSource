package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ndd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602660Ndd {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function0<Boolean> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C602660Ndd)) {
            return false;
        }
        C602660Ndd c602660Ndd = (C602660Ndd) obj;
        return this.LIZ == c602660Ndd.LIZ && this.LIZIZ == c602660Ndd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c602660Ndd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c602660Ndd.LIZLLL) && Intrinsics.areEqual(this.LJ, c602660Ndd.LJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Function0<Unit> function0 = this.LIZJ;
        int iHashCode = (i + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Boolean> function02 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function0<Boolean> function03 = this.LJ;
        return iHashCode2 + (function03 != null ? function03.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatLiveClickConfig(isImmersed=");
        sb.append(this.LIZ);
        sb.append(", enableCustomClick=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(", animationPredict=");
        sb.append(this.LIZLLL);
        sb.append(", customClickPredict=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C602660Ndd() {
        this(false, false, null, null, null);
    }

    public C602660Ndd(boolean z, boolean z2, Function0<Unit> function0, Function0<Boolean> function02, Function0<Boolean> function03) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = function0;
        this.LIZLLL = function02;
        this.LJ = function03;
    }
}
