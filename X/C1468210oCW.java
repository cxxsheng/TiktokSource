package X;

import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468210oCW {
    public final LittleWindowPos LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final float LIZLLL;
    public final float LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1468210oCW) {
            return CheckNpe.checkEqual(((C1468210oCW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LittleWindowState:%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C1468210oCW(LittleWindowPos littleWindowPos, boolean z) {
        this(littleWindowPos, z, false, 0.0f, 0.0f);
    }

    public static C1468210oCW LIZ(C1468210oCW c1468210oCW, LittleWindowPos littleWindowPos, boolean z, int i) {
        boolean z2;
        float f;
        float f2;
        boolean z3 = z;
        LittleWindowPos position = littleWindowPos;
        if ((i & 1) != 0) {
            position = c1468210oCW.LIZ;
        }
        if ((i & 2) != 0) {
            z3 = c1468210oCW.LIZIZ;
        }
        if ((i & 4) != 0) {
            z2 = c1468210oCW.LIZJ;
        } else {
            z2 = false;
        }
        if ((i & 8) != 0) {
            f = c1468210oCW.LIZLLL;
        } else {
            f = 0.0f;
        }
        if ((i & 16) != 0) {
            f2 = c1468210oCW.LJ;
        } else {
            f2 = 0.0f;
        }
        c1468210oCW.getClass();
        Intrinsics.checkNotNullParameter(position, "position");
        return new C1468210oCW(position, z3, z2, f, f2);
    }

    public C1468210oCW(LittleWindowPos position, boolean z, boolean z2, float f, float f2) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZ = position;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = f;
        this.LJ = f2;
    }
}
