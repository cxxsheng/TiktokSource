package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Efb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374560Efb {
    public final String LIZ;

    public C374560Efb() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorTrimGestureState:%s", this.LIZ);
    }

    public C374560Efb(String debug) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        this.LIZ = debug;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C374560Efb)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C374560Efb) obj).LIZ}, new Object[]{this.LIZ});
    }
}
