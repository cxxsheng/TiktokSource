package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376500lob {
    public final String LIZ;

    public C1376500lob() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskConfig$SaveConfig:%s", this.LIZ);
    }

    public /* synthetic */ C1376500lob(int i) {
        this("");
    }

    public C1376500lob(String saveDirPath) {
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        this.LIZ = saveDirPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376500lob)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1376500lob) obj).LIZ}, new Object[]{this.LIZ});
    }
}
