package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876270yog {
    public final C0REL LIZ;
    public final Context LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1876270yog) {
            return CheckNpe.checkEqual(((C1876270yog) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourcePrepareTaskConfig:%s,%s", LIZ());
    }

    public C1876270yog(C0REL materials, Context context) {
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = materials;
        this.LIZIZ = context;
    }
}
