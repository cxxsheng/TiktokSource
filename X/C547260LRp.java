package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547260LRp implements InterfaceC534800KrT {
    public final List<Aweme> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FirstRefreshSuccessEvent:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C547260LRp(List<? extends Aweme> awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        this.LIZ = awemes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C547260LRp)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C547260LRp) obj).LIZ}, new Object[]{this.LIZ});
    }
}
