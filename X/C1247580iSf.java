package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.collection.RenamedArraySet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247580iSf {
    public static final Handler LIZIZ;
    public static InterfaceC1247570iSe LIZJ;
    public static AbstractC1248690iUS LIZLLL;
    public static final C1247580iSf LJ = new C1247580iSf();
    public static final Map<String, Set<InterfaceC1247570iSe>> LIZ = new HashMap();

    static {
        FakeHandlerThread fakeHandlerThread = new FakeHandlerThread("helios.consumer", 0);
        ThreadMethodProxy.start(fakeHandlerThread);
        fakeHandlerThread.setUncaughtExceptionHandler(C1247590iSg.LIZ);
        final Looper looper = fakeHandlerThread.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "thread.looper");
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0iSE
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public static void LJII(Message message) {
                AbstractC1248690iUS abstractC1248690iUS;
                List<C1249210iVI> jsbEvents;
                Object obj = message.obj;
                if (!(obj instanceof InterfaceC1247650iSm)) {
                    obj = null;
                }
                InterfaceC1247650iSm interfaceC1247650iSm = (InterfaceC1247650iSm) obj;
                if (interfaceC1247650iSm != null) {
                    Set set = (Set) ((HashMap) C1247580iSf.LIZ).get(interfaceC1247650iSm.getTag());
                    if (interfaceC1247650iSm instanceof PrivacyEventLegacy) {
                        PrivacyEventLegacy privacyEventLegacy = (PrivacyEventLegacy) interfaceC1247650iSm;
                        C1248390iTy.LIZIZ.LIZ(5, privacyEventLegacy);
                        if (privacyEventLegacy.C1 == null && (abstractC1248690iUS = C1247580iSf.LIZLLL) != null && (jsbEvents = abstractC1248690iUS.getJsbEvents()) != null && (!jsbEvents.isEmpty())) {
                            privacyEventLegacy.H1 = jsbEvents;
                            privacyEventLegacy.C1 = "jsb";
                        }
                    }
                    if (set != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1247570iSe) it.next()).LIZIZ(interfaceC1247650iSm);
                        }
                    }
                }
            }

            public final void LJI(Message message) {
                InterfaceC1247570iSe interfaceC1247570iSe;
                super.handleMessage(message);
                try {
                    LJII(message);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.hel2.api.con37.Reporter$ConsumeHandler", "com_bytedance_helios_api_consumer_Reporter$ConsumeHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    if (message.obj != null) {
                        if ((!Intrinsics.areEqual(((InterfaceC1247650iSm) r0).getTag(), "ExceptionEvent")) && (interfaceC1247570iSe = C1247580iSf.LIZJ) != null) {
                            interfaceC1247570iSe.LIZIZ(new C1247740iSv(ThreadMethodProxy.currentThread(), th, "Reporter", (Map) null, 24));
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.Event");
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "Reporter_<clinit>");
        LIZIZ = HandlerHub.createHandler(transmitHandler);
    }

    @JvmStatic
    public static final void LIZIZ(InterfaceC1247650iSm interfaceC1247650iSm) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1000;
        messageObtain.obj = interfaceC1247650iSm;
        LIZIZ.sendMessageDelayed(messageObtain, 0L);
    }

    public final synchronized void LIZ(InterfaceC1247570iSe interfaceC1247570iSe) {
        String type = interfaceC1247570iSe.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addConsumer ");
        sb.append(type);
        sb.append(" --> ");
        sb.append(interfaceC1247570iSe);
        C1247770iSy.LJ("Reporter", StringBuilderCache.release(sb));
        Map<String, Set<InterfaceC1247570iSe>> map = LIZ;
        Set renamedArraySet = (Set) ((HashMap) map).get(type);
        if (renamedArraySet == null) {
            renamedArraySet = new RenamedArraySet();
        }
        renamedArraySet.add(interfaceC1247570iSe);
        Intrinsics.checkExpressionValueIsNotNull(type, "type");
        ((HashMap) map).put(type, renamedArraySet);
        if (Intrinsics.areEqual(type, "ExceptionEvent")) {
            LIZJ = interfaceC1247570iSe;
        }
    }
}
