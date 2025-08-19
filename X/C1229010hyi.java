package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229010hyi {
    public final WeakReference<InterfaceC2383571ICi> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoVirtualRefreshTargetActCreateEvent:%s", this.LIZ);
    }

    public C1229010hyi(WeakReference<InterfaceC2383571ICi> targetActWeakRef) {
        Intrinsics.checkNotNullParameter(targetActWeakRef, "targetActWeakRef");
        this.LIZ = targetActWeakRef;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1229010hyi)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1229010hyi) obj).LIZ}, new Object[]{this.LIZ});
    }
}
