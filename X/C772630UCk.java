package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772630UCk {
    public final Function0<Boolean> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewConfig:%s", this.LIZ);
    }

    public C772630UCk(Function0<Boolean> needSpaceView) {
        Intrinsics.checkNotNullParameter(needSpaceView, "needSpaceView");
        this.LIZ = needSpaceView;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C772630UCk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C772630UCk) obj).LIZ}, new Object[]{this.LIZ});
    }
}
