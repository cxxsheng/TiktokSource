package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470500IQj {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordDockBarAction:%s", this.LIZ);
    }

    public C470500IQj(Function0<Unit> triggerNoTouchEvent) {
        Intrinsics.checkNotNullParameter(triggerNoTouchEvent, "triggerNoTouchEvent");
        this.LIZ = triggerNoTouchEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470500IQj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470500IQj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
