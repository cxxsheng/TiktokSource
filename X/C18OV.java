package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.log.SplashAdClickMonitor;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18OV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18OV {
    public final SplashAdClickMonitor.PageStateMachine LIZ;
    public C18OU LIZIZ;
    public C18OU LIZJ;
    public InterfaceC787820Uob LIZLLL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdClickMonitor$PageStateContext:%s", this.LIZ);
    }

    public C18OV(SplashAdClickMonitor.PageStateMachine stateMachine) {
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.LIZ = stateMachine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18OV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C18OV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
