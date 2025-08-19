package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vjy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758030vjy {
    public final String LIZ;
    public final Function0<Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758030vjy) {
            return CheckNpe.checkEqual(((C1758030vjy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonFailDialogRetryInfo:%s,%s", LIZ());
    }

    public C1758030vjy(String retryText, Function0<Unit> retryAction) {
        Intrinsics.checkNotNullParameter(retryText, "retryText");
        Intrinsics.checkNotNullParameter(retryAction, "retryAction");
        this.LIZ = retryText;
        this.LIZIZ = retryAction;
    }
}
