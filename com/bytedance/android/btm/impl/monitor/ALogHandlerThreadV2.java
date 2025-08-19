package com.bytedance.android.btm.impl.monitor;

import X.C2301041EvL;
import X.C2302891EyK;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.IALogDepend;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes47.dex */
public final class ALogHandlerThreadV2 extends TransmitThread {
    public CallbackRunnable _d_p;
    public static final ALogHandlerThreadV2 v = new ALogHandlerThreadV2();
    public static final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(122));

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public ALogHandlerThreadV2() {
        super("BtmSDK-ALog");
    }

    public final void LIZLLL() throws InterruptedException {
        Integer num;
        super.run();
        if (!C2302891EyK.LIZ() || BtmHostDependManager.INSTANCE.getALogDepend() == null) {
            return;
        }
        while (true) {
            IALogDepend aLogDepend = BtmHostDependManager.INSTANCE.getALogDepend();
            if (aLogDepend == null || !aLogDepend.isReady()) {
                try {
                    Thread.sleep(1000L);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.bt.im.mon.alo3", "com_bytedance_android_btm_impl_monitor_ALogHandlerThreadV2_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                while (true) {
                    try {
                        break;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.bt.im.mon.alo3", "com_bytedance_android_btm_impl_monitor_ALogHandlerThreadV2_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                        IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "ALogHandlerThreadV2#run", null, e2, false, 20, null);
                    }
                }
            }
        }
        Object objTake = ((LinkedBlockingDeque) u.getValue()).take();
        if (objTake != null) {
            C2301041EvL c2301041EvL = (C2301041EvL) objTake;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strRelease = "";
            Long l = c2301041EvL.LIZJ;
            if (l != null) {
                long jLongValue = jCurrentTimeMillis - l.longValue();
                if (jLongValue > CameraPositionSearchWaitTime.DEFAULT) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delayTime: ");
                    sb.append(jLongValue);
                    sb.append('\n');
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            Object obj = c2301041EvL.LIZIZ;
            Object objInvoke = null;
            if (!TypeIntrinsics.isFunctionOfArity(obj, 0)) {
                obj = null;
            }
            Function0 function0 = (Function0) obj;
            if (function0 != null) {
                objInvoke = function0.invoke();
            }
            sb2.append(String.valueOf(objInvoke));
            String strRelease2 = StringBuilderCache.release(sb2);
            if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIIZ().LJ() == 1 && (num = c2301041EvL.LIZLLL) != null && num.intValue() <= 1) {
                IALogDepend aLogDepend2 = BtmHostDependManager.INSTANCE.getALogDepend();
                if (aLogDepend2 != null) {
                    aLogDepend2.e(c2301041EvL.LIZ, strRelease2);
                }
            } else {
                IALogDepend aLogDepend3 = BtmHostDependManager.INSTANCE.getALogDepend();
                if (aLogDepend3 != null) {
                    aLogDepend3.i(c2301041EvL.LIZ, strRelease2);
                }
            }
            BtmDebugTool.INSTANCE.onLogReceived(c2301041EvL.LIZ, strRelease2);
        } else {
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.btm.impl.monitor.LogData");
        }
    }

    public static void LJ(String str, Integer num, Function0 function0) {
        if (!C2302891EyK.LIZ()) {
            return;
        }
        try {
            ((LinkedBlockingDeque) u.getValue()).offer(new C2301041EvL(str, function0, Long.valueOf(System.currentTimeMillis()), num));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.mon.alo3", "senme", "java/lang/Exception", ProfileManager.VERSION);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "ALogHandlerThreadV2#sendMessage", null, e, false, 20, null);
        }
    }
}
