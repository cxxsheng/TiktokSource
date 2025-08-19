package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U1P, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U1P implements C0U1B {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateActionModify:%s", this.LIZ);
    }

    public C0U1P(Function0<Unit> revertAction) {
        Intrinsics.checkNotNullParameter(revertAction, "revertAction");
        this.LIZ = revertAction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U1P)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0U1P) obj).LIZ}, new Object[]{this.LIZ});
    }
}
