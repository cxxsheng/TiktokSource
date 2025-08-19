package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F0I, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0I {
    public final String LIZ;
    public final C0F0K LIZIZ;
    public final C0F0J LIZJ;
    public final C0F0L LIZLLL;
    public final Function0<Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F0I)) {
            return false;
        }
        C0F0I c0f0i = (C0F0I) obj;
        return Intrinsics.areEqual(this.LIZ, c0f0i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0f0i.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0f0i.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0f0i.LIZLLL) && Intrinsics.areEqual(this.LJ, c0f0i.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0F0K c0f0k = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (c0f0k == null ? 0 : c0f0k.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        C0F0L c0f0l = this.LIZLLL;
        return ((iHashCode2 + (c0f0l != null ? c0f0l.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StaggerLiveCardInfo(uniqueKey=");
        sb.append(this.LIZ);
        sb.append(", titleConfig=");
        sb.append(this.LIZIZ);
        sb.append(", coverConfig=");
        sb.append(this.LIZJ);
        sb.append(", bottomConfig=");
        sb.append(this.LIZLLL);
        sb.append(", onClick=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0F0I() {
        this("", null, new C0F0J(180, ""), null, AFLambdaS304S0000000_8.get$arr$(105));
    }

    public C0F0I(String uniqueKey, C0F0K c0f0k, C0F0J coverConfig, C0F0L c0f0l, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(coverConfig, "coverConfig");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.LIZ = uniqueKey;
        this.LIZIZ = c0f0k;
        this.LIZJ = coverConfig;
        this.LIZLLL = c0f0l;
        this.LJ = onClick;
    }
}
