package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503050JhM {
    public final Bitmap LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C503050JhM) {
            return CheckNpe.checkEqual(((C503050JhM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewFrame:%s,%s", LIZ());
    }

    public C503050JhM(Bitmap bitmap, String from) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = bitmap;
        this.LIZIZ = from;
    }
}
