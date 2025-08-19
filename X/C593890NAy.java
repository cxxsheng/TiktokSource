package X;

import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593890NAy {
    public final String LIZ;
    public final String LIZIZ;
    public final C593900NAz LIZJ;
    public final ECLynxCardPerfSession LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C593890NAy)) {
            return false;
        }
        C593890NAy c593890NAy = (C593890NAy) obj;
        return Intrinsics.areEqual(this.LIZ, c593890NAy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c593890NAy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c593890NAy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c593890NAy.LIZLLL) && this.LJ == c593890NAy.LJ && Intrinsics.areEqual(this.LJFF, c593890NAy.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        ECLynxCardPerfSession eCLynxCardPerfSession = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (eCLynxCardPerfSession == null ? 0 : eCLynxCardPerfSession.hashCode())) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxPreCreateExtraParams(alreadySetData=");
        sb.append(this.LIZ);
        sb.append(", loadSchema=");
        sb.append(this.LIZIZ);
        sb.append(", loadSession=");
        sb.append(this.LIZJ);
        sb.append(", perfSession=");
        sb.append(this.LIZLLL);
        sb.append(", itemType=");
        sb.append(this.LJ);
        sb.append(", sceneId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C593890NAy(String str, String loadSchema, C593900NAz loadSession, ECLynxCardPerfSession eCLynxCardPerfSession, int i, String str2) {
        Intrinsics.checkNotNullParameter(loadSchema, "loadSchema");
        Intrinsics.checkNotNullParameter(loadSession, "loadSession");
        this.LIZ = str;
        this.LIZIZ = loadSchema;
        this.LIZJ = loadSession;
        this.LIZLLL = eCLynxCardPerfSession;
        this.LJ = i;
        this.LJFF = str2;
    }
}
