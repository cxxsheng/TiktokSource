package X;

import com.bytedance.android.livesdk.link.model.IBattleSkinConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BP {
    public final long LIZ;
    public final int LIZIZ;
    public final InterfaceC20910516lQ LIZJ;
    public final IBattleSkinConfig LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17BP)) {
            return false;
        }
        C17BP c17bp = (C17BP) obj;
        return this.LIZ == c17bp.LIZ && this.LIZIZ == c17bp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c17bp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c17bp.LIZLLL) && this.LJ == c17bp.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        IBattleSkinConfig iBattleSkinConfig = this.LIZLLL;
        return ((iHashCode + (iBattleSkinConfig == null ? 0 : iBattleSkinConfig.hashCode())) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PenalInfo(startTimeMs=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", setting=");
        sb.append(this.LIZJ);
        sb.append(", skinConfig=");
        sb.append(this.LIZLLL);
        sb.append(", skinType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17BP(long j, int i, InterfaceC20910516lQ setting, IBattleSkinConfig iBattleSkinConfig, int i2) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = setting;
        this.LIZLLL = iBattleSkinConfig;
        this.LJ = i2;
    }
}
