package X;

import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.password.UpdatePasswordFragment;
import com.ss.android.ugc.aweme.account.business.password.VerifyPasswordFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V1E, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V1E {
    public static final /* synthetic */ int LIZ = 0;

    public static BaseAccountFlowFragment LIZ(Step step) {
        Intrinsics.checkNotNullParameter(step, "step");
        int i = C0V1D.LIZ[step.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new UpdatePasswordFragment();
            }
            return new VerifyPasswordFragment();
        }
        return new UpdatePasswordFragment();
    }
}
