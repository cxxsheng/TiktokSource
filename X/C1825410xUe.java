package X;

import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825410xUe extends SearchPropMobEvent {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPropMobEvent$ClickSearchIcon:%s", this.LIZ);
    }

    public C1825410xUe(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterMethod;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825410xUe)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1825410xUe) obj).LIZ}, new Object[]{this.LIZ});
    }
}
