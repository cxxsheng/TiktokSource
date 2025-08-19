package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502040Jfj {
    public final String LIZ;
    public final File LIZIZ;
    public final boolean LIZJ;

    public C502040Jfj() {
        this(null, null, false, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C502040Jfj) {
            return CheckNpe.checkEqual(((C502040Jfj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelayDumpResult:%s,%s,%s", LIZ());
    }

    public C502040Jfj(String msg, File file, boolean z, int i) {
        msg = (i & 1) != 0 ? "" : msg;
        file = (i & 2) != 0 ? null : file;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
        this.LIZIZ = file;
        this.LIZJ = z;
    }
}
