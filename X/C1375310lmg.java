package X;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375310lmg {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final Function0<Unit> LJ;

    public C1375310lmg() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1375310lmg) {
            return CheckNpe.checkEqual(((C1375310lmg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlideEffectGuideUIConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1375310lmg(int i) {
        this(PageSessionHandleDelay.DEFAULT, "", AFLambdaS327S0000000_29.get$arr$(751), false, true);
    }

    public C1375310lmg(long j, String guideResourceURL, Function0 showGuideAction, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(guideResourceURL, "guideResourceURL");
        Intrinsics.checkNotNullParameter(showGuideAction, "showGuideAction");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = guideResourceURL;
        this.LJ = showGuideAction;
    }
}
