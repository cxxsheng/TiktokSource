package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322640kPj {
    public final List<Integer> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Drawable LJ;
    public final Drawable LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322640kPj) {
            return CheckNpe.checkEqual(((C1322640kPj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptionModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1322640kPj(List<Integer> options, int i, int i2, int i3, Drawable selectedBgDrawable, Drawable unSelectedBgDrawable) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(selectedBgDrawable, "selectedBgDrawable");
        Intrinsics.checkNotNullParameter(unSelectedBgDrawable, "unSelectedBgDrawable");
        this.LIZ = options;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = selectedBgDrawable;
        this.LJFF = unSelectedBgDrawable;
    }
}
