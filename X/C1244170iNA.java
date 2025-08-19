package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEALogUtil;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iNA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244170iNA {
    public static final Set<InterfaceC1244280iNL> LIZ = new LinkedHashSet();
    public static final Map<String, Set<InterfaceC1244280iNL>> LIZIZ = new LinkedHashMap();
    public static final HandlerThreadC1244180iNB LIZJ;
    public static Handler LIZLLL;
    public static final ConcurrentLinkedQueue<C1244290iNM> LJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0iNB, java.lang.Thread] */
    static {
        ?? r1 = new TransmitHandlerThread() { // from class: X.0iNB
            public CallbackRunnable _d_p;

            @Override // android.os.HandlerThread
            public final void onLooperPrepared() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public final void LIZLLL() {
                super.onLooperPrepared();
                if (C1244220iNF.LIZ) {
                    BPEALogUtil.INSTANCE.d("EventHandlerThread onLooperPrepared.");
                }
                Set<InterfaceC1244280iNL> set = C1244170iNA.LIZ;
                TransmitHandler transmitHandler = new TransmitHandler(C1244170iNA.LIZJ.getLooper(), new Handler.Callback() { // from class: X.0iNC
                    @Override // android.os.Handler.Callback
                    public final boolean handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LIZ(message);
                            StackCarrier.restore();
                            return true;
                        } catch (Throwable th) {
                            StackCarrier.restore();
                            throw th;
                        }
                    }

                    public static void LIZ(Message message) {
                        try {
                            if (message.what == 1) {
                                Object obj = message.obj;
                                if (obj instanceof C1244290iNM) {
                                    if (obj != null) {
                                        C1244290iNM c1244290iNM = (C1244290iNM) obj;
                                        C1244290iNM c1244290iNMLIZ = c1244290iNM.LIZ();
                                        c1244290iNM.LIZIZ();
                                        Iterator<InterfaceC1244280iNL> it = C1244170iNA.LIZ.iterator();
                                        while (it.hasNext()) {
                                            try {
                                                it.next().onEvent(c1244290iNMLIZ);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.bp.co.ev.EventCenter$EventHandlerThread$onLooperPrepared$2", "com_bytedance_bpea_core_event_EventCenter$EventHandlerThread$onLooperPrepared$2_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            }
                                        }
                                        Set set2 = (Set) ((LinkedHashMap) C1244170iNA.LIZIZ).get(c1244290iNMLIZ.LIZIZ);
                                        if (set2 != null) {
                                            Iterator it2 = set2.iterator();
                                            while (it2.hasNext()) {
                                                ((InterfaceC1244280iNL) it2.next()).onEvent(c1244290iNMLIZ);
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.bpea.core.event.Event");
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.bp.co.ev.EventCenter$EventHandlerThread$onLooperPrepared$2", "com_bytedance_bpea_core_event_EventCenter$EventHandlerThread$onLooperPrepared$2_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                });
                QmiHandler.setName2(transmitHandler, "EventCenter$EventHandlerThread_com_bytedance_bpea_core_event_EventCenter$EventHandlerThread_fork_by_async_onLooperPrepared");
                C1244170iNA.LIZLLL = transmitHandler;
                try {
                    if (C1244220iNF.LIZ) {
                        BPEALogUtil.INSTANCE.d("send cache event,cache size = " + C1244170iNA.LJ.size());
                    }
                    if (C1244170iNA.LIZLLL != null) {
                        Iterator<C1244290iNM> it = C1244170iNA.LJ.iterator();
                        while (it.hasNext()) {
                            C1244290iNM event = it.next();
                            Set<InterfaceC1244280iNL> set2 = C1244170iNA.LIZ;
                            Intrinsics.checkExpressionValueIsNotNull(event, "event");
                            C1244170iNA.LIZ(event);
                        }
                    }
                    C1244170iNA.LJ.clear();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bp.co.ev.EventCenter", "sendCacheEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        };
        LIZJ = r1;
        LJ = new ConcurrentLinkedQueue<>();
        ThreadMethodProxy.start(r1);
    }

    public static void LIZ(C1244290iNM c1244290iNM) {
        String strCertToken;
        Cert cert;
        if (C1244220iNF.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            CertContext certContext = c1244290iNM.LIZ;
            if (certContext != null && (cert = certContext.getCert()) != null) {
                strCertToken = cert.certToken();
            } else {
                strCertToken = null;
            }
            sb.append(strCertToken);
            sb.append('|');
            sb.append(c1244290iNM.LIZIZ);
            sb.append('|');
            sb.append(c1244290iNM.LIZJ);
            sb.append(" >> ");
            sb.append(c1244290iNM);
            String strRelease = StringBuilderCache.release(sb);
            int i = C1244270iNK.LIZ[c1244290iNM.LJFF.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    BPEALogUtil.INSTANCE.i("BPEAEventCenter", strRelease);
                } else {
                    BPEALogUtil.INSTANCE.e("BPEAEventCenter", strRelease);
                }
            } else {
                BPEALogUtil.INSTANCE.w("BPEAEventCenter", strRelease);
            }
        }
        Handler handler = LIZLLL;
        if (handler == null) {
            if (C1244220iNF.LIZ) {
                BPEALogUtil bPEALogUtil = BPEALogUtil.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("event handler is not ready now ,save event in cacheQueue. current cache queue size is ");
                sb2.append(LJ.size());
                bPEALogUtil.d(StringBuilderCache.release(sb2));
            }
            ConcurrentLinkedQueue<C1244290iNM> concurrentLinkedQueue = LJ;
            if (concurrentLinkedQueue.size() >= 1024) {
                BPEALogUtil.INSTANCE.d("current cached event size is over limit,drop the new event.");
                return;
            } else {
                concurrentLinkedQueue.add(c1244290iNM);
                return;
            }
        }
        handler.sendMessage(handler.obtainMessage(1, c1244290iNM));
    }
}
