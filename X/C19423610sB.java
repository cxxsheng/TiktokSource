package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10sB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19423610sB {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19423610sB)) {
            return false;
        }
        C19423610sB c19423610sB = (C19423610sB) obj;
        return Intrinsics.areEqual(this.LIZ, c19423610sB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19423610sB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19423610sB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19423610sB.LIZLLL) && this.LJ == c19423610sB.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobFollowCardBindParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", recReason=");
        sb.append(this.LIZJ);
        sb.append(", cardType=");
        sb.append(this.LIZLLL);
        sb.append(", imprOrder=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19423610sB(int i, Aweme aweme, String eventType, String str, String cardType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.LIZ = aweme;
        this.LIZIZ = eventType;
        this.LIZJ = str;
        this.LIZLLL = cardType;
        this.LJ = i;
    }
}
