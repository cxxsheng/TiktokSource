package X;

import android.app.Activity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* renamed from: X.0WWZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WWZ {
    public final WeakReference<Activity> LIZ;
    public final WeakReference<InterfaceC1152050fya> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WWZ) {
            return CheckNpe.checkEqual(((C0WWZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Page:%s,%s", LIZ());
    }

    public C0WWZ(WeakReference<Activity> weakReference, WeakReference<InterfaceC1152050fya> weakReference2) {
        this.LIZ = weakReference;
        this.LIZIZ = weakReference2;
    }
}
