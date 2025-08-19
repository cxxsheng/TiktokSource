package X;

import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314181FbR {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<CompileProbeResult, Unit> LIZJ;
    public AbstractC2314191FbS LIZLLL;

    public final void LIZ(AbstractC2314231FbW failed) {
        CompileProbeResult compileProbeResult;
        Intrinsics.checkNotNullParameter(failed, "failed");
        if (Intrinsics.areEqual(this.LIZLLL, C2314211FbU.LIZ)) {
            this.LIZLLL = failed;
            Function1<CompileProbeResult, Unit> function1 = this.LIZJ;
            if (!(failed instanceof C2314281Fbb) && !(failed instanceof C2314291Fbc)) {
                if (failed instanceof C2314261FbZ) {
                    CompileProbeResult.State state = CompileProbeResult.State.ERROR;
                    int i = failed.LIZ;
                    compileProbeResult = new CompileProbeResult(new CompileProbeResult.ResultStatus(state, i, i, ((C2314261FbZ) failed).LIZIZ), null);
                } else if (failed instanceof C2314271Fba) {
                    compileProbeResult = new CompileProbeResult(new CompileProbeResult.ResultStatus(CompileProbeResult.State.CANCEL, failed.LIZ, 0, ""), null);
                } else if (Intrinsics.areEqual(failed, C2314301Fbd.LIZIZ)) {
                    C0TUH.LIZJ("OuterCancel on inner Failed");
                    CompileProbeResult.State state2 = CompileProbeResult.State.CANCEL;
                    int i2 = failed.LIZ;
                    compileProbeResult = new CompileProbeResult(new CompileProbeResult.ResultStatus(state2, i2, i2, "OuterCancel"), null);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                compileProbeResult = new CompileProbeResult(new CompileProbeResult.ResultStatus(CompileProbeResult.State.ERROR, failed.LIZ, 0, ""), null);
            }
            function1.invoke(compileProbeResult);
            return;
        }
        C0TUH.LIZJ("Failed on not running");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2314181FbR(Function0<Unit> realStart, Function0<Unit> manualCancel, Function1<? super CompileProbeResult, Unit> onResult) {
        Intrinsics.checkNotNullParameter(realStart, "realStart");
        Intrinsics.checkNotNullParameter(manualCancel, "manualCancel");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = realStart;
        this.LIZIZ = manualCancel;
        this.LIZJ = onResult;
        this.LIZLLL = C2314201FbT.LIZ;
    }
}
