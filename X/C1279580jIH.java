package X;

import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279580jIH {
    public static boolean LIZ(IDynamicPopViewHandler iDynamicPopViewHandler, DynamicPopViewDialogStyle buttonStyle, C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(param, "param");
        int i = C1255240if1.LIZ[buttonStyle.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iDynamicPopViewHandler.LLILLJJLI(param);
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        iDynamicPopViewHandler.LLILII(param);
        return false;
    }
}
