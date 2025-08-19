package X;

import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0lFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354860lFh {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (EComABUtils.enableEcomLiveSmallWindowCustomized() != 1) {
            z = false;
        }
        LIZ = z;
    }

    public static boolean LIZ(Function0 function0) {
        EcomLiveBizWindowAbilityEnv ecomLiveBizWindowAbilityEnv;
        Function1<Integer, Boolean> function1IsShowingOnToolbar;
        if (!LIZ || function0 == null || (ecomLiveBizWindowAbilityEnv = (EcomLiveBizWindowAbilityEnv) function0.invoke()) == null || (function1IsShowingOnToolbar = ecomLiveBizWindowAbilityEnv.isShowingOnToolbar()) == null || !function1IsShowingOnToolbar.invoke(1).booleanValue()) {
            return false;
        }
        return true;
    }
}
