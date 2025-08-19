package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yEI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853710yEI {
    public final C1847130y3g LIZ;
    public ObservableEmitter<C1847620y4T> LIZIZ;
    public Map<String, Boolean> LIZJ;
    public Disposable LIZLLL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareStateRecord:%s", this.LIZ);
    }

    public C1853710yEI(C1847130y3g context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1853710yEI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1853710yEI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
