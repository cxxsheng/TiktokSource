package X;

import android.os.Bundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ipn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482800Ipn {
    public final String LIZ;
    public final Bundle LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C482800Ipn) {
            return CheckNpe.checkEqual(((C482800Ipn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExternalAccessServiceImpl$CacheEvent:%s,%s", LIZ());
    }

    public C482800Ipn(String event, Bundle params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = event;
        this.LIZIZ = params;
    }
}
