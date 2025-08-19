package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nt3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612220Nt3<S extends QModel, T extends QModel> {
    public final QIPresenter LIZ;
    public final Function1<S, T> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C612220Nt3) {
            return CheckNpe.checkEqual(((C612220Nt3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECGroupElement:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C612220Nt3(QIPresenter presenter, Function1<? super S, ? extends T> transformer) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.LIZ = presenter;
        this.LIZIZ = transformer;
    }
}
