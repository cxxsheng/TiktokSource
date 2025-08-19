package X;

import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204121B8d {
    public Function0<SightBuilder> LIZ;
    public boolean LIZIZ;
    public Function1<? super SightBuilder, Unit> LIZJ;
    public boolean LIZLLL;

    public C2204121B8d() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2204121B8d)) {
            return false;
        }
        C2204121B8d c2204121B8d = (C2204121B8d) obj;
        return Intrinsics.areEqual(this.LIZ, c2204121B8d.LIZ) && this.LIZIZ == c2204121B8d.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2204121B8d.LIZJ) && Intrinsics.areEqual((Object) null, (Object) null) && this.LIZLLL == c2204121B8d.LIZLLL;
    }

    public final int hashCode() {
        Function0<SightBuilder> function0 = this.LIZ;
        int iHashCode = (((function0 == null ? 0 : function0.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Function1<? super SightBuilder, Unit> function1 = this.LIZJ;
        return ((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31 * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SightConfig(builderForShow=");
        sb.append(this.LIZ);
        sb.append(", enableCardDuration=");
        sb.append(this.LIZIZ);
        sb.append(", durationConfig=");
        sb.append(this.LIZJ);
        sb.append(", sightReasonListener=");
        sb.append((Object) null);
        sb.append(", enablePercentReport=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2204121B8d(Object obj) {
        this.LIZ = null;
        this.LIZIZ = false;
        this.LIZJ = null;
        this.LIZLLL = false;
    }
}
