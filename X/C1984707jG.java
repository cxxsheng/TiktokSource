package X;

import Y.ARunnableS343S0100000_4;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07jG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1984707jG {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SafeThrowExceptionUtilKt_<clinit>_handler");
        LIZ = transmitHandler;
    }

    public static final void LIZ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            action.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.als.utilis.SafeThrowExceptionUtilKt", "invokeAndThrowExceptionToNextUILoop", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ.post(new ARunnableS343S0100000_4(th, 15));
            throw th;
        }
    }
}
