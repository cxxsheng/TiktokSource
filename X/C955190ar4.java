package X;

import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ar4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955190ar4 {
    public final Function1<NewProfileUser, Boolean> LIZ;
    public final Function0<InterfaceC955240ar9> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C955190ar4) {
            return CheckNpe.checkEqual(((C955190ar4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentLoadInfo:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C955190ar4(Function1<? super NewProfileUser, Boolean> loadPredicate, Function0<? extends InterfaceC955240ar9> generate) {
        Intrinsics.checkNotNullParameter(loadPredicate, "loadPredicate");
        Intrinsics.checkNotNullParameter(generate, "generate");
        this.LIZ = loadPredicate;
        this.LIZIZ = generate;
    }
}
