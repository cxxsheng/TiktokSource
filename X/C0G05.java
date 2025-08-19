package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G05, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G05 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Word:%s", this.LIZ);
    }

    public C0G05(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G05)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0G05) obj).LIZ}, new Object[]{this.LIZ});
    }
}
