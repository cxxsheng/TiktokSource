package X;

import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825820xVJ extends SearchPropMobEvent {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPropMobEvent$PropSearchCancel:%s", this.LIZ);
    }

    public C1825820xVJ(String panelUnfold) {
        Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
        this.LIZ = panelUnfold;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825820xVJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1825820xVJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
