package X;

import android.content.Intent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0joF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299400joF {
    public final String LIZ;
    public final Intent LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1299400joF) {
            return CheckNpe.checkEqual(((C1299400joF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NavigationData:%s,%s", LIZ());
    }

    public C1299400joF(String name, Intent intent) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.LIZ = name;
        this.LIZIZ = intent;
    }
}
