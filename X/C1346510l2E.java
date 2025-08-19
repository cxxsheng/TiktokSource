package X;

import android.view.View;
import com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346510l2E {
    public final Pair<MemoriesPlaceHolderView.StatusType, View> LIZ;

    public C1346510l2E() {
        this(new Pair(MemoriesPlaceHolderView.StatusType.DEFAULT, null));
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoriesPlaceHolderState:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1346510l2E(Pair<? extends MemoriesPlaceHolderView.StatusType, ? extends View> status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1346510l2E)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1346510l2E) obj).LIZ}, new Object[]{this.LIZ});
    }
}
