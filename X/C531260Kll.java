package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531260Kll {
    public final String LIZ;
    public final InfiniPackData LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C531260Kll) {
            return CheckNpe.checkEqual(((C531260Kll) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniEditSceneSaveLocalTask$CompileResult:%s,%s", LIZ());
    }

    public C531260Kll(InfiniPackData fromPack, String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fromPack, "fromPack");
        this.LIZ = filePath;
        this.LIZIZ = fromPack;
    }
}
