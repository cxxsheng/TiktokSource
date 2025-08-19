package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21085117Wk {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C21085117Wk() {
        this(0L, (String) null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21085117Wk)) {
            return false;
        }
        C21085117Wk c21085117Wk = (C21085117Wk) obj;
        return this.LIZ == c21085117Wk.LIZ && Intrinsics.areEqual(this.LIZIZ, c21085117Wk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21085117Wk.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansClubParticipateIncentive(goldCoinsCount=");
        sb.append(this.LIZ);
        sb.append(", awardUnit=");
        sb.append(this.LIZIZ);
        sb.append(", popupData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C21085117Wk(long j, String str, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (String) null);
    }

    public C21085117Wk(long j, String str, String str2) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
