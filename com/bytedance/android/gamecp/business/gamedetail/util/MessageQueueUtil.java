package com.bytedance.android.gamecp.business.gamedetail.util;

import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MessageQueueUtil {
    public static final MessageQueueUtil LIZ = new MessageQueueUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MessageQueueUtil$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.gamecp.business.gamedetail.util.MessageQueueUtil$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MessageQueueUtil$handler$2_invoke");
            return transmitHandler;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MessageQueueUtil$postSyncBarrier$2) new Function0<Method>() { // from class: com.bytedance.android.gamecp.business.gamedetail.util.MessageQueueUtil$postSyncBarrier$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = MessageQueue.class.getDeclaredMethod("postSyncBarrier", Long.TYPE);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.uti.MessageQueueUtil$postSyncBarrier$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MessageQueueUtil$removeSyncBarrier$2) new Function0<Method>() { // from class: com.bytedance.android.gamecp.business.gamedetail.util.MessageQueueUtil$removeSyncBarrier$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = MessageQueue.class.getDeclaredMethod("removeSyncBarrier", Integer.TYPE);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.uti.MessageQueueUtil$removeSyncBarrier$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    });

    public static int LIZIZ() {
        Integer num;
        try {
            Method method = (Method) LIZJ.getValue();
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            if (method != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue(), new Object[]{0L});
            }
            if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) && (num = (Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) != null) {
                return num.intValue();
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.uti.mes9", "posybar1", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static void LIZJ(int i) {
        try {
            Method method = (Method) LIZLLL.getValue();
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue(), new Object[]{Integer.valueOf(i)});
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.uti.mes9", "remsybar1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZ(final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Message messageObtain = Message.obtain((Handler) LIZIZ.getValue(), new Runnable() { // from class: X.02aQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                action.invoke();
            }
        });
        messageObtain.obj = this;
        try {
            messageObtain.setAsynchronous(true);
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.uti.mes9", "poasme", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
        }
        ((Handler) LIZIZ.getValue()).sendMessageDelayed(messageObtain, 50L);
    }
}
