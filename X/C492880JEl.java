package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492880JEl {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C492880JEl) {
            return CheckNpe.checkEqual(((C492880JEl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameLaunchInfo:%s,%s,%s,%s", LIZ());
    }

    public C492880JEl(String gameName, String gameIconUrl, String LoadingViewBackGroundIconUrl, int i) {
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameIconUrl, "gameIconUrl");
        Intrinsics.checkNotNullParameter(LoadingViewBackGroundIconUrl, "LoadingViewBackGroundIconUrl");
        this.LIZ = gameName;
        this.LIZIZ = gameIconUrl;
        this.LIZJ = LoadingViewBackGroundIconUrl;
        this.LIZLLL = i;
    }
}
