package X;

import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222921Bsd {
    public final C1096570eX6 LIZ;
    public final RectF LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2222921Bsd) {
            return CheckNpe.checkEqual(((C2222921Bsd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComposedAttachment:%s,%s,%s", LIZ());
    }

    public C2222921Bsd(C1096570eX6 raw, RectF rect, int i) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = raw;
        this.LIZIZ = rect;
        this.LIZJ = i;
    }
}
