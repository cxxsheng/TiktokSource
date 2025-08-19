package X;

import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileStep;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796050V4m {
    public static BaseAccountFlowFragment LIZ(ModifyMobileStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        int i = C796040V4l.LIZ[step.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return new C797450V9w();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return new C0V4D();
                }
                return new C0V4D();
            }
            return new ModifyMobileInputPhoneFragment();
        }
        return new ModifyMobileInputPhoneFragment();
    }
}
