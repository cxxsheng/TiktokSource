package X;

import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1138030fby extends SimpleCustomPopViewTask implements InterfaceC856540Xc9 {
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.AbstractC19821912aE
    public abstract void dismiss();
}
