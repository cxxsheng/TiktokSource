package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986370bfM {
    public final RecyclerView.ViewHolder LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2FeedPrerenderPoolManager$Entity:%s", this.LIZ);
    }

    public C986370bfM(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = viewHolder;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C986370bfM)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C986370bfM) obj).LIZ}, new Object[]{this.LIZ});
    }
}
