package X;

import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VPX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VPX implements IAccountSwitchRestartHandler {
    public final String LIZ;
    public final String LIZIZ;
    public final IAccountSwitchRestartHandler LIZJ;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler
    public final void LIZ(C801430VPe result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZJ.LIZ(result);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountSwitchRestartHandler
    public final AvoidRestartData LIZIZ() {
        return this.LIZJ.LIZIZ();
    }

    public C0VPX(String callerUid, String callerSecUid, IAccountSwitchRestartHandler origin) {
        Intrinsics.checkNotNullParameter(callerUid, "callerUid");
        Intrinsics.checkNotNullParameter(callerSecUid, "callerSecUid");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = callerUid;
        this.LIZIZ = callerSecUid;
        this.LIZJ = origin;
    }
}
