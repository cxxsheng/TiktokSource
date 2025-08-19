package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301031EvK {
    public final Function0<Boolean> LIZ;
    public final String LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final int LIZLLL;

    public C2301031EvK() {
        this(15, null, null, null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301031EvK) {
            return CheckNpe.checkEqual(((C2301031EvK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OneClickFilmConfig:%s,%s,%s,%s", LIZ());
    }

    public C2301031EvK(int i, String scene, Function0 enableSlide, Function0 enableBigPanel) {
        enableSlide = (i & 1) != 0 ? AFLambdaS348S0000000_50.get$arr$(536) : enableSlide;
        scene = (i & 2) != 0 ? "" : scene;
        enableBigPanel = (i & 4) != 0 ? AFLambdaS348S0000000_50.get$arr$(537) : enableBigPanel;
        Intrinsics.checkNotNullParameter(enableSlide, "enableSlide");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enableBigPanel, "enableBigPanel");
        this.LIZ = enableSlide;
        this.LIZIZ = scene;
        this.LIZJ = enableBigPanel;
        this.LIZLLL = 0;
    }
}
