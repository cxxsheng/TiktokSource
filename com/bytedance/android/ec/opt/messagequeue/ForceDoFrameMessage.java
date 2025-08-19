package com.bytedance.android.ec.opt.messagequeue;

import android.os.MessageQueue;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.opt.messagequeue.ForceDoFrameMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ForceDoFrameMessage {
    public static boolean LIZ;
    public static final ForceDoFrameMessage INSTANCE = new ForceDoFrameMessage();
    public static final Set<Integer> LIZIZ = new LinkedHashSet();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ForceDoFrameMessage$postSyncBarrier$2) new Function0<Method>() { // from class: com.bytedance.android.ec.opt.messagequeue.ForceDoFrameMessage$postSyncBarrier$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = MessageQueue.class.getDeclaredMethod("postSyncBarrier", Long.TYPE);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.op.messagequeue.ForceDoFrameMessage$postSyncBarrier$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((ForceDoFrameMessage$removeSyncBarrier$2) new Function0<Method>() { // from class: com.bytedance.android.ec.opt.messagequeue.ForceDoFrameMessage$removeSyncBarrier$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Method invoke() throws NoSuchMethodException, SecurityException {
            try {
                Method declaredMethod = MessageQueue.class.getDeclaredMethod("removeSyncBarrier", Integer.TYPE);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.op.messagequeue.ForceDoFrameMessage$removeSyncBarrier$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    });

    public final void forceDoFrame() {
        Integer num;
        int iIntValue;
        try {
            Method method = (Method) LIZJ.getValue();
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            if (method != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue(), new Object[]{0L});
            }
            if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) && (num = (Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) != null && (iIntValue = num.intValue()) != -1) {
                LIZIZ.add(Integer.valueOf(iIntValue));
                if (!LIZ) {
                    LIZ = true;
                    Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.02aM
                        @Override // android.view.Choreographer.FrameCallback
                        public final void doFrame(long j) {
                            Iterator<Integer> it = ForceDoFrameMessage.LIZIZ.iterator();
                            while (it.hasNext()) {
                                int iIntValue2 = it.next().intValue();
                                ForceDoFrameMessage.INSTANCE.getClass();
                                try {
                                    Method method2 = (Method) ForceDoFrameMessage.LIZLLL.getValue();
                                    if (method2 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue(), new Object[]{Integer.valueOf(iIntValue2)});
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.e.op.messagequeue.for29", "remsybar1", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("[Django] >> DoFrameMessage: reflect 'removeSyncBarrier' fail: ");
                                    sb.append(e);
                                    System.out.println((Object) StringBuilderCache.release(sb));
                                }
                            }
                            ForceDoFrameMessage.LIZIZ.clear();
                            ForceDoFrameMessage.LIZ = false;
                        }
                    });
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.op.messagequeue.for29", "posybar1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Django] >> DoFrameMessage: reflect 'postSyncBarrier' fail: ");
            sb.append(e);
            System.out.println((Object) StringBuilderCache.release(sb));
        }
    }
}
