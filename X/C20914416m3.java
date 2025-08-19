package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16m3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20914416m3 {
    public final IBattleConfigSetting LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final IClientAttachedInfo LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20914416m3)) {
            return false;
        }
        C20914416m3 c20914416m3 = (C20914416m3) obj;
        return Intrinsics.areEqual(this.LIZ, c20914416m3.LIZ) && this.LIZIZ == c20914416m3.LIZIZ && this.LIZJ == c20914416m3.LIZJ && this.LIZLLL == c20914416m3.LIZLLL && Intrinsics.areEqual(this.LJ, c20914416m3.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        int i2 = this.LIZJ ? 1231 : 1237;
        long j2 = this.LIZLLL;
        int i3 = (((i + i2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        IClientAttachedInfo iClientAttachedInfo = this.LJ;
        return i3 + (iClientAttachedInfo == null ? 0 : iClientAttachedInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleInviteParam(battleConfigSetting=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", isOnceMore=");
        sb.append(this.LIZJ);
        sb.append(", decideDuration=");
        sb.append(this.LIZLLL);
        sb.append(", clientAttachedInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20914416m3(IBattleConfigSetting battleConfigSetting, IClientAttachedInfo iClientAttachedInfo) {
        long jLJII = AnonymousClass1768.LJII();
        Intrinsics.checkNotNullParameter(battleConfigSetting, "battleConfigSetting");
        this.LIZ = battleConfigSetting;
        this.LIZIZ = jLJII;
        this.LIZJ = false;
        this.LIZLLL = 0L;
        this.LJ = iClientAttachedInfo;
    }
}
