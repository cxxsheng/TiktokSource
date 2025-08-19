package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12CX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12CX {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12CX) {
            return CheckNpe.checkEqual(((C12CX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloudGameShareParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C12CX() {
        this("", "", "", "", "", new LinkedHashMap());
    }

    public C12CX(String msgContent, String gameIconUrl, String gameId, String gameName, String gameDec, Map<String, String> requestMap) {
        Intrinsics.checkNotNullParameter(msgContent, "msgContent");
        Intrinsics.checkNotNullParameter(gameIconUrl, "gameIconUrl");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameDec, "gameDec");
        Intrinsics.checkNotNullParameter(requestMap, "requestMap");
        this.LIZ = msgContent;
        this.LIZIZ = gameIconUrl;
        this.LIZJ = gameId;
        this.LIZLLL = gameName;
        this.LJ = gameDec;
        this.LJFF = requestMap;
    }
}
