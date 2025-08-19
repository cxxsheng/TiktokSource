package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Svc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741210Svc {
    public final View LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C741210Svc) {
            return CheckNpe.checkEqual(((C741210Svc) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfoStickerTouchLayer$MoveEvent:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C741210Svc LIZ(C741210Svc c741210Svc, View view, float f, float f2, int i) {
        int i2;
        int i3;
        int i4;
        float f3 = f2;
        float f4 = f;
        View parent = view;
        if ((i & 1) != 0) {
            parent = c741210Svc.LIZ;
        }
        if ((i & 2) != 0) {
            i2 = c741210Svc.LIZIZ;
        } else {
            i2 = 0;
        }
        if ((i & 4) != 0) {
            f4 = c741210Svc.LIZJ;
        }
        if ((i & 8) != 0) {
            f3 = c741210Svc.LIZLLL;
        }
        if ((i & 16) != 0) {
            i3 = c741210Svc.LJ;
        } else {
            i3 = 0;
        }
        if ((i & 32) != 0) {
            i4 = c741210Svc.LJFF;
        } else {
            i4 = 0;
        }
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C741210Svc(parent, i2, f4, f3, i3, i4);
    }

    public C741210Svc(View parent, int i, float f, float f2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
