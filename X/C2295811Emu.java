package X;

import android.text.style.ImageSpan;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.1Emu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295811Emu {
    public final String LIZ;
    public final IntRange LIZIZ;
    public final ImageSpan LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2295811Emu) {
            return CheckNpe.checkEqual(((C2295811Emu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageSlice:%s,%s,%s", LIZ());
    }

    public C2295811Emu(String value, IntRange range, ImageSpan image) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(image, "image");
        this.LIZ = value;
        this.LIZIZ = range;
        this.LIZJ = image;
    }
}
