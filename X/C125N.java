package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.125N, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C125N {
    public final C125K LIZ;
    public final C125L LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C125N) {
            return CheckNpe.checkEqual(((C125N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GamePopupCacheWrapper:%s,%s", LIZ());
    }

    public C125N(C125K gamePopup, C125L configTimes) {
        Intrinsics.checkNotNullParameter(gamePopup, "gamePopup");
        Intrinsics.checkNotNullParameter(configTimes, "configTimes");
        this.LIZ = gamePopup;
        this.LIZIZ = configTimes;
    }
}
