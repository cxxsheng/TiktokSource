package X;

import android.app.Activity;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360200DxX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, String enterFrom, Function0 successCallBack, Function0 errorCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(errorCallBack, "errorCallBack");
        ECUserService eCUserService = ECUserService.INSTANCE;
        if (eCUserService.isLogin()) {
            successCallBack.invoke();
        } else {
            eCUserService.showLogin(activity, enterFrom, "cart_router", "", new ALambdaS838S0100000_7(successCallBack, 732), new ALambdaS838S0100000_7(errorCallBack, 733));
        }
    }
}
