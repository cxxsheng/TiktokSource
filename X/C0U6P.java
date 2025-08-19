package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6P, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6P {
    public final C0U6Q LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoApplyTemplateConfig:%s", this.LIZ);
    }

    public C0U6P(C0U6Q callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U6P)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0U6P) obj).LIZ}, new Object[]{this.LIZ});
    }
}
