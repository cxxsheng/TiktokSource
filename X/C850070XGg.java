package X;

import com.bytedance.ies.ezlist.adapter.footer.FooterState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850070XGg {
    public final FooterState LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EzFooterItem:%s", this.LIZ);
    }

    public C850070XGg(FooterState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C850070XGg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C850070XGg) obj).LIZ}, new Object[]{this.LIZ});
    }
}
