package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715640udb {
    public final C1715560udT LIZ;
    public final C1715530udQ LIZIZ;
    public final C1715600udX LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1715640udb) {
            return CheckNpe.checkEqual(((C1715640udb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloaderRecord:%s,%s,%s", LIZ());
    }

    public C1715640udb(C1715560udT conv, C1715530udQ msgPreload, C1715600udX monitor) {
        Intrinsics.checkNotNullParameter(conv, "conv");
        Intrinsics.checkNotNullParameter(msgPreload, "msgPreload");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LIZ = conv;
        this.LIZIZ = msgPreload;
        this.LIZJ = monitor;
    }
}
