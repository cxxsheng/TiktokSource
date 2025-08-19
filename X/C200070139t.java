package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.139t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200070139t {
    public long LIZ;
    public final C13AI LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AITrainManager$Config:%s", this.LIZIZ);
    }

    public C200070139t(C13AB factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZIZ = factory;
        this.LIZ = 10L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C200070139t)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C200070139t) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
