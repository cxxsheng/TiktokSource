package X;

import android.app.Activity;
import com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500830Jdm {
    public static final C500830Jdm LIZ = new C500830Jdm();
    public static final boolean LIZIZ = XrtcHostInquireServiceImpl.LIZ().LJFF();

    public static boolean LIZ() {
        if (!LIZIZ) {
            return true;
        }
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.getOrNull() != null) {
            return true;
        }
        companion.loadPlugin();
        if (companion.getOrNull() != null) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(C500830Jdm c500830Jdm, Function0 onSuccess) {
        c500830Jdm.getClass();
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (!LIZIZ) {
            onSuccess.invoke();
            return;
        }
        if (IExternalService.Companion.getOrNull() != null) {
            onSuccess.invoke();
            return;
        }
        AsyncService asyncServiceFrom = AsyncService.Companion.from(IExternalService.class);
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            asyncServiceFrom.withDialog(topActivity);
        }
        asyncServiceFrom.execute(new ALambdaS896S0100000_12(onSuccess, (Function0<Unit>) 59)).onFailure(new ALambdaS886S0100000_2((Function0) null, (Function0<Unit>) 157));
    }
}
