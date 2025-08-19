package X;

import com.bytedance.ies.ugc.aweme.dito.base.AwemeDitoBaseActivity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hyj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229020hyj {
    public final WeakReference<AwemeDitoBaseActivity> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoVirtualRefreshTargetActCreateEvent:%s", this.LIZ);
    }

    public C1229020hyj(WeakReference<AwemeDitoBaseActivity> targetActWeakRef) {
        Intrinsics.checkNotNullParameter(targetActWeakRef, "targetActWeakRef");
        this.LIZ = targetActWeakRef;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1229020hyj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1229020hyj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
