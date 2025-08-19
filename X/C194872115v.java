package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.qrcode.QRCodeParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194872115v {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final QRCodeParams LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194872115v) {
            return CheckNpe.checkEqual(((C194872115v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QRCodeCardModuleParam:%s,%s,%s,%s", LIZ());
    }

    public C194872115v(Context context, LifecycleOwner lifecycleOwner, QRCodeParams qrCodeParams, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(qrCodeParams, "qrCodeParams");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = qrCodeParams;
        this.LIZLLL = z;
    }
}
