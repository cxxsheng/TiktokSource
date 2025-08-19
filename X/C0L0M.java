package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L0M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L0M {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final EnterMobParams LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L0M)) {
            return false;
        }
        C0L0M c0l0m = (C0L0M) obj;
        return this.LIZ == c0l0m.LIZ && this.LIZIZ == c0l0m.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0l0m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0l0m.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        EnterMobParams enterMobParams = this.LIZLLL;
        return iHashCode + (enterMobParams == null ? 0 : enterMobParams.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(iconResId=");
        sb.append(this.LIZ);
        sb.append(", textResId=");
        sb.append(this.LIZIZ);
        sb.append(", buttonType=");
        sb.append(this.LIZJ);
        sb.append(", enterMobParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0L0M(int i, int i2, String buttonType, EnterMobParams enterMobParams) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = buttonType;
        this.LIZLLL = enterMobParams;
    }
}
