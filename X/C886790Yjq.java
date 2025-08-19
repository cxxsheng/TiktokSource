package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886790Yjq {
    public final Rect LIZ;
    public final int LIZIZ;

    public C886790Yjq() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C886790Yjq) {
            return CheckNpe.checkEqual(((C886790Yjq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WaterfallCardRectData:%s,%s", LIZ());
    }

    public /* synthetic */ C886790Yjq(int i) {
        this(0, new Rect());
    }

    public C886790Yjq(int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = rect;
        this.LIZIZ = i;
    }
}
