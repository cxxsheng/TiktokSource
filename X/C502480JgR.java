package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JgR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502480JgR {
    public final int LIZ;
    public final Bitmap LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C502480JgR) {
            return CheckNpe.checkEqual(((C502480JgR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SequenceBitmap:%s,%s", LIZ());
    }

    public C502480JgR(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = i;
        this.LIZIZ = bitmap;
    }
}
