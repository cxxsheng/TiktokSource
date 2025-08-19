package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20299014Ob {
    public Function0<Boolean> LIZ;

    public C20299014Ob() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DragViewFunction:%s", this.LIZ);
    }

    public C20299014Ob(Function0<Boolean> allowDrag) {
        Intrinsics.checkNotNullParameter(allowDrag, "allowDrag");
        this.LIZ = allowDrag;
    }

    public /* synthetic */ C20299014Ob(int i) {
        this(AFLambdaS339S0000000_41.get$arr$(164));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20299014Ob)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C20299014Ob) obj).LIZ}, new Object[]{this.LIZ});
    }
}
