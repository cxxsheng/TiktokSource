package X;

import com.bytedance.android.live.liveinteract.linkpanel.viewbinder.ApplyTitlePanelType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BYL {
    public final int LIZ;
    public final ApplyTitlePanelType LIZIZ;
    public final Pair<Integer, Integer> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0BYL) {
            return CheckNpe.checkEqual(((C0BYL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuestApplyPaidQueueViewBinder$GuestApplyPaidQueueData:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0BYL(int i, Pair pair) {
        this(i, ApplyTitlePanelType.UNKNOWN, pair);
    }

    public C0BYL(int i, ApplyTitlePanelType panelType, Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.LIZ = i;
        this.LIZIZ = panelType;
        this.LIZJ = pair;
    }
}
