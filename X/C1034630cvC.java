package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034630cvC {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C12IZ LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1034630cvC)) {
            return false;
        }
        C1034630cvC c1034630cvC = (C1034630cvC) obj;
        return Intrinsics.areEqual(this.LIZ, c1034630cvC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1034630cvC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1034630cvC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1034630cvC.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C12IZ c12iz = this.LIZLLL;
        return iHashCode + (c12iz == null ? 0 : c12iz.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePromoteGameInfo(gameId=");
        sb.append(this.LIZ);
        sb.append(", gameName=");
        sb.append(this.LIZIZ);
        sb.append(", commentText=");
        sb.append(this.LIZJ);
        sb.append(", reportParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1034630cvC(String gameId, String gameName, String commentText, C12IZ c12iz) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(commentText, "commentText");
        this.LIZ = gameId;
        this.LIZIZ = gameName;
        this.LIZJ = commentText;
        this.LIZLLL = c12iz;
    }
}
