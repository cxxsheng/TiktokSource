package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.IALogDepend;
import com.bytedance.android.btm.api.depend.ILogDepend;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1F0S, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F0S extends TransmitHandlerThread implements Handler.Callback {
    public static volatile TransmitHandler b;
    public CallbackRunnable _d_p;
    public static final C1F0S d = new C1F0S();
    public static final ArrayList<Message> c = new ArrayList<>();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZLLL(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LJ();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public C1F0S() {
        super("BtmSDK-ALog");
    }

    public final void LJ() throws InterruptedException {
        super.onLooperPrepared();
        try {
            Thread.sleep(BtmSetting.LIZLLL.LIZIZ().LIZLLL().LIZ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.mon.alo2", "com_bytedance_android_btm_impl_monitor_ALogHandlerThread_fork_by_async_onLooperPrepared", "java/lang/Exception", ProfileManager.VERSION);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "ALogHandlerThread#onLooperPrepared", null, e, false, 20, null);
        }
        TransmitHandler transmitHandler = new TransmitHandler(getLooper(), this);
        QmiHandler.setName2(transmitHandler, "ALogHandlerThread_com_bytedance_android_btm_impl_monitor_ALogHandlerThread_fork_by_async_onLooperPrepared_handler");
        b = transmitHandler;
        ArrayList<Message> arrayList = c;
        synchronized (arrayList) {
            Iterator<Message> it = arrayList.iterator();
            while (it.hasNext()) {
                Message next = it.next();
                TransmitHandler transmitHandler2 = b;
                if (transmitHandler2 != null) {
                    transmitHandler2.sendMessage(next);
                }
            }
            c.clear();
        }
    }

    public static boolean LIZLLL(Message message) {
        String strRelease;
        ILogDepend logDepend;
        Object obj = message.obj;
        Object objInvoke = null;
        if (!(obj instanceof C2301041EvL)) {
            obj = null;
        }
        C2301041EvL c2301041EvL = (C2301041EvL) obj;
        if (c2301041EvL == null) {
            return false;
        }
        try {
            if (c2301041EvL.LIZJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delayTime: ");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = c2301041EvL.LIZJ;
                if (l == null) {
                    Intrinsics.throwNpe();
                }
                sb.append(jCurrentTimeMillis - l.longValue());
                sb.append('\n');
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            Object obj2 = c2301041EvL.LIZIZ;
            if (!TypeIntrinsics.isFunctionOfArity(obj2, 0)) {
                obj2 = null;
            }
            Function0 function0 = (Function0) obj2;
            if (function0 != null) {
                objInvoke = function0.invoke();
            }
            sb2.append(String.valueOf(objInvoke));
            String strRelease2 = StringBuilderCache.release(sb2);
            BtmHostDependManager btmHostDependManager = BtmHostDependManager.INSTANCE;
            IALogDepend aLogDepend = btmHostDependManager.getALogDepend();
            if (aLogDepend != null) {
                aLogDepend.i(c2301041EvL.LIZ, strRelease2);
            }
            if (btmHostDependManager.getDebug() && (logDepend = btmHostDependManager.getLogDepend()) != null) {
                logDepend.i(c2301041EvL.LIZ, strRelease2);
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.mon.alo2", "com_bytedance_android_btm_impl_monitor_ALogHandlerThread_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "ALogHandlerThread#handleMessage", null, e, false, 20, null);
            return true;
        }
    }

    public static void LJFF(String str, Function0 function0) {
        if (!C2302891EyK.LIZ()) {
            return;
        }
        if (b != null) {
            Message.obtain(b, 0, new C2301041EvL(str, function0, (Long) null, 12)).sendToTarget();
            return;
        }
        ArrayList<Message> arrayList = c;
        synchronized (arrayList) {
            try {
                if (b == null) {
                    arrayList.add(Message.obtain(null, 0, new C2301041EvL(str, function0, Long.valueOf(System.currentTimeMillis()), 8)));
                } else {
                    Message.obtain(b, 0, new C2301041EvL(str, function0, (Long) null, 12)).sendToTarget();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.im.mon.alo2", "senme", "java/lang/Exception", ProfileManager.VERSION);
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "ALogHandlerThread#sendMessage", null, e, false, 20, null);
            }
        }
    }
}
