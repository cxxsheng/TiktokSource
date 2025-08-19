package X;

import android.app.Activity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* renamed from: X.0Ax7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283500Ax7 {
    public final String LIZ;
    public final WeakReference<Activity> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C283500Ax7) {
            return CheckNpe.checkEqual(((C283500Ax7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResumeActivity:%s,%s", LIZ());
    }

    public C283500Ax7(String str, WeakReference<Activity> weakReference) {
        this.LIZ = str;
        this.LIZIZ = weakReference;
    }
}
