package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101460eez {
    public final String LIZ;
    public final String LIZIZ;
    public final Function0<Unit> LIZJ;
    public final float LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1101460eez() {
        this((String) null, (String) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1101460eez) {
            return CheckNpe.checkEqual(((C1101460eez) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EntranceButtonConfig:%s,%s,%s,%s", LIZ());
    }

    public C1101460eez(String text, String goldText, Function0<Unit> onClick, float f) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(goldText, "goldText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.LIZ = text;
        this.LIZIZ = goldText;
        this.LIZJ = onClick;
        this.LIZLLL = f;
    }

    public /* synthetic */ C1101460eez(String str, String str2, AFLambdaS323S0000000_25 aFLambdaS323S0000000_25, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (Function0<Unit>) ((i & 4) != 0 ? AFLambdaS323S0000000_25.get$arr$(394) : aFLambdaS323S0000000_25), 0.0f);
    }
}
