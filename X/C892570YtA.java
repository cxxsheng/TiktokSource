package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.cachalot.core.async.Mode;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YtA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892570YtA {
    public final Mode LIZ;
    public final Mode LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C892570YtA) {
            return CheckNpe.checkEqual(((C892570YtA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardPreloadConfig:%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C892570YtA() {
        Mode mode = Mode.NO_PRELOAD;
        this(mode, mode);
    }

    public C892570YtA(Mode cardCreateMode, Mode cardBindMode) {
        Intrinsics.checkNotNullParameter(cardCreateMode, "cardCreateMode");
        Intrinsics.checkNotNullParameter(cardBindMode, "cardBindMode");
        this.LIZ = cardCreateMode;
        this.LIZIZ = cardBindMode;
    }
}
