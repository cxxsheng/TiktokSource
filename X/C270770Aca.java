package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270770Aca {
    public final String LIZ;
    public final WeakReference<Context> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C270770Aca) {
            return CheckNpe.checkEqual(((C270770Aca) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderSongExtraInfo:%s,%s", LIZ());
    }

    public C270770Aca(String enterFrom, WeakReference<Context> enterFromContext) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromContext, "enterFromContext");
        this.LIZ = enterFrom;
        this.LIZIZ = enterFromContext;
    }
}
