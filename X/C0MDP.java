package X;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Constructor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.android.HandlerDispatcher;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* renamed from: X.0MDP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MDP {
    public static final HandlerDispatcher LIZ;

    static {
        Handler transmitHandler;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        if (Build.VERSION.SDK_INT >= 28) {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Handler.class.getDeclaredMethod("createAsync", Looper.class), null, new Object[]{looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type android.os.Handler");
            transmitHandler = (Handler) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } else {
            try {
                Constructor declaredConstructor = Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE);
                Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
                Object objNewInstance = declaredConstructor.newInstance(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, null, Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                transmitHandler = (Handler) objNewInstance;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.com.ut.coroutine.cor9", "ashan", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                QmiHandler.setName2(transmitHandler, "CoroutineExtentionKt_asHandler");
            }
        }
        LIZ = HandlerDispatcherKt.from(transmitHandler, "fast-main");
        new CoroutineDispatcher() { // from class: X.0MDQ
            @Override // kotlinx.coroutines.CoroutineDispatcher
            public final boolean isDispatchNeeded(CoroutineContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return false;
            }

            @Override // kotlinx.coroutines.CoroutineDispatcher
            /* renamed from: dispatch */
            public final void mo3551dispatch(CoroutineContext context, Runnable block) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(block, "block");
                block.run();
            }
        };
    }
}
