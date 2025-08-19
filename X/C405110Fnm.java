package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405110Fnm {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseSearchPageEvent:%s", this.LIZ);
    }

    public C405110Fnm(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405110Fnm)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C405110Fnm) obj).LIZ}, new Object[]{this.LIZ});
    }
}
