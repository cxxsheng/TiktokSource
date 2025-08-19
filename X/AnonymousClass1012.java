package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1012, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1012 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final int LIZLLL;

    public AnonymousClass1012() {
        this(false, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1012) {
            return CheckNpe.checkEqual(((AnonymousClass1012) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NativeTextConfig:%s,%s,%s,%s", LIZ());
    }

    public AnonymousClass1012(boolean z, int i) {
        String scene;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            scene = "";
        } else {
            scene = null;
        }
        AFLambdaS336S0000000_38 enableBigPanel = (i & 4) != 0 ? AFLambdaS336S0000000_38.get$arr$(719) : null;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enableBigPanel, "enableBigPanel");
        this.LIZ = z;
        this.LIZIZ = scene;
        this.LIZJ = enableBigPanel;
        this.LIZLLL = 0;
    }
}
