package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0taU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675270taU {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Function2<Aweme, C1675280taV, Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1675270taU)) {
            return false;
        }
        C1675270taU c1675270taU = (C1675270taU) obj;
        return this.LIZ == c1675270taU.LIZ && this.LIZIZ == c1675270taU.LIZIZ && this.LIZJ == c1675270taU.LIZJ && this.LIZLLL == c1675270taU.LIZLLL && Intrinsics.areEqual(this.LJ, c1675270taU.LJ);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Function2<Aweme, C1675280taV, Unit> function2 = this.LJ;
        return i + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTGradientLayerConfig(topEnable=");
        sb.append(this.LIZ);
        sb.append(", bottomEnable=");
        sb.append(this.LIZIZ);
        sb.append(", topLayerHeight=");
        sb.append(this.LIZJ);
        sb.append(", bottomLayerHeight=");
        sb.append(this.LIZLLL);
        sb.append(", gradientInit=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1675270taU() {
        this(false, false, 0, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1675270taU(boolean z, boolean z2, int i, int i2, Function2<? super Aweme, ? super C1675280taV, Unit> function2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = function2;
    }
}
