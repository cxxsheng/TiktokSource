package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613840Nvf<V extends View> {
    public final Class<V> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final C612600Ntf<V> LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C613840Nvf) {
            return CheckNpe.checkEqual(((C613840Nvf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECWindowProductCardTagInfoElementPresenter$TagParam:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C613840Nvf(Class<V> clazz, int i, int i2, int i3, C612600Ntf<V> viewPool, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        this.LIZ = clazz;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = viewPool;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = i6;
    }
}
