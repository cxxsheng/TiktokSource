package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0HJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443200HJj {
    public final Activity LIZ;
    public final Bundle LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C443200HJj) {
            return CheckNpe.checkEqual(((C443200HJj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppLifeMonitor$ActivityEvent:%s,%s", LIZ());
    }

    public C443200HJj(Activity activity, Bundle bundle) {
        this.LIZ = activity;
        this.LIZIZ = bundle;
    }
}
