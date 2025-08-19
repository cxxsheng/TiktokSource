package X;

import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NB4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NB4 implements C0NBG {
    public int LIZ;

    @Override // X.C0NBG
    public final boolean LIZ(IECLynxCardLifeCycle lifeCycle) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        if (this.LIZ != 1) {
            return false;
        }
        lifeCycle.onLoadSuccess();
        return true;
    }
}
