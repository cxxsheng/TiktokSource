package X;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.util.CoroutineExtKt$launchInMainImmediate$1;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.0MDK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MDK {
    public static final Handler LIZ(Looper looper) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 28) {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Handler.class.getDeclaredMethod("createAsync", Looper.class), null, new Object[]{looper});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        }
        try {
            Constructor declaredConstructor = Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE);
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
            Object objNewInstance = declaredConstructor.newInstance(looper, null, Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            return (Handler) objNewInstance;
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.uti.cor10", "ashan", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            TransmitHandler transmitHandler = new TransmitHandler(looper);
            QmiHandler.setName2(transmitHandler, "CoroutineExtKt_asHandler");
            return transmitHandler;
        }
    }

    public static final void LIZIZ(Flow flow, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        BuildersKt__Builders_commonKt.launch$default(scope, C0MDJ.LIZIZ, null, new CoroutineExtKt$launchInMainImmediate$1(flow, null), 2, null);
    }
}
