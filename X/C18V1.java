package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18V1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18V1 implements C18UI {
    public final String LIZ;
    public final Integer LIZIZ;
    public final SplashStateMachine.SplashState LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18V1)) {
            return false;
        }
        C18V1 c18v1 = (C18V1) obj;
        return Intrinsics.areEqual(this.LIZ, c18v1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18v1.LIZIZ) && this.LIZJ == c18v1.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        SplashStateMachine.SplashState splashState = this.LIZJ;
        return iHashCode2 + (splashState != null ? splashState.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndBundle(endType=");
        sb.append(this.LIZ);
        sb.append(", errorType=");
        sb.append(this.LIZIZ);
        sb.append(", fromState=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C18V1(String str, Integer num, int i) {
        this(str, (i & 2) != 0 ? null : num, (SplashStateMachine.SplashState) null);
    }

    public C18V1(String endType, Integer num, SplashStateMachine.SplashState splashState) {
        Intrinsics.checkNotNullParameter(endType, "endType");
        this.LIZ = endType;
        this.LIZIZ = num;
        this.LIZJ = splashState;
    }
}
