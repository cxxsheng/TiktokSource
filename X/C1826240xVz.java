package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826240xVz {
    public boolean LIZ;
    public boolean LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public Function1<? super Float, Unit> LJFF;
    public boolean LJI;
    public boolean LJII;

    public C1826240xVz() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), this.LJFF, Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1826240xVz) {
            return CheckNpe.checkEqual(((C1826240xVz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerPanelDragConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1826240xVz(Object obj) {
        AFLambdaS356S0000000_4 onPanelHeightChanged = AFLambdaS356S0000000_4.get$arr$(582);
        Intrinsics.checkNotNullParameter(onPanelHeightChanged, "onPanelHeightChanged");
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
        this.LJ = 0.5f;
        this.LJFF = onPanelHeightChanged;
        this.LJI = false;
        this.LJII = false;
    }
}
