package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851920XNj {
    public final int LIZ;
    public final String LIZIZ;
    public final File LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C851920XNj) {
            return CheckNpe.checkEqual(((C851920XNj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayItem:%s,%s,%s", LIZ());
    }

    public C851920XNj(File replayFile, String str, int i) {
        Intrinsics.checkNotNullParameter(replayFile, "replayFile");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = replayFile;
    }
}
