package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0au2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957030au2 {
    public final int LIZ;
    public final Bitmap LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C957030au2) {
            return CheckNpe.checkEqual(((C957030au2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransitionDialogInfo:%s,%s", LIZ());
    }

    public C957030au2(int i, Bitmap srcBitmap) {
        Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
        this.LIZ = i;
        this.LIZIZ = srcBitmap;
    }
}
