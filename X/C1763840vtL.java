package X;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEInfo;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1763840vtL implements InterfaceC1763880vtP {
    public int LIZ;
    public boolean LIZIZ;
    public final boolean LIZJ;
    public InterfaceC1763680vt5 LJ;
    public InterfaceC1763860vtN LJFF;
    public InterfaceC1763810vtI LJI;
    public TransmitHandler LJII;
    public PthreadHandlerThreadV2 LJIIIIZZ;
    public C1770550w4A LJIIJJI;
    public C0R6G LJIIZILJ;
    public final ConditionVariable LJIIIZ = new ConditionVariable();
    public final AtomicBoolean LJIIJ = new AtomicBoolean(false);
    public int LJIIL = 3;
    public int LJIILIIL = 3;
    public Object LJIILJJIL = null;
    public final ConcurrentHashMap LJIILL = new ConcurrentHashMap();
    public final Object LJIILLIIL = new Object();
    public final int LIZLLL = VEConfigCenter.getInstance().getValue("ve_release_mic_timeout", 0);

    public final synchronized void LIZIZ() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJIIIIZZ;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
            this.LJIIIIZZ = null;
            this.LJII = null;
        }
    }

    public C1763840vtL() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_enable_background_strategy", false).booleanValue();
        this.LIZJ = zBooleanValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KEY_ENABLE_BACKGROUND_STRATEGY : ");
        sb.append(zBooleanValue);
        C1765120vvP.LIZ("TEAudioCaptureProxy", StringBuilderCache.release(sb));
    }

    public final synchronized TransmitHandler LIZ() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        TransmitHandler transmitHandler;
        try {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJIIIIZZ;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quit();
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("TEAudioCaptureProxy");
            this.LJIIIIZZ = pthreadHandlerThreadV22;
            ThreadMethodProxy.start(pthreadHandlerThreadV22);
            transmitHandler = new TransmitHandler(this.LJIIIIZZ.getLooper(), new Handler.Callback(this) { // from class: X.0vtK
                public final WeakReference<C1763840vtL> a;

                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LIZ(message);
                        StackCarrier.restore();
                        return false;
                    } catch (Throwable th) {
                        StackCarrier.restore();
                        throw th;
                    }
                }

                {
                    this.a = new WeakReference<>(this);
                }

                /* JADX WARN: Removed duplicated region for block: B:88:0x0264  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.os.Message r17) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 688
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1763830vtK.LIZ(android.os.Message):void");
                }

                public static void LIZJ(long j, String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("time", j);
                        jSONObject.put("state", 0);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.au.TEAudioCaptureProxy$HandlerCallback", "willReportApplog", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C1765520vw3.onEvent(str, jSONObject, "behavior");
                }

                public static void LIZIZ(long j, Integer num, String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        jSONObject.put("time", j);
                        jSONObject.put("state", num);
                        jSONObject.put("duration", jCurrentTimeMillis - j);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.au.TEAudioCaptureProxy$HandlerCallback", "didReportApplog", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                        C1765520vw3.onEvent(str, jSONObject, "behavior", false, true);
                    } else {
                        C1765520vw3.onEvent(str, jSONObject, "behavior");
                    }
                }
            });
            QmiHandler.setName2(transmitHandler, "TEAudioCaptureProxy_createHandler");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.au.TEAudioCaptureProxy", "chan", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CreateHandler failed!: ");
            sb.append(e.toString());
            C1765120vvP.LIZJ("TEAudioCaptureProxy", StringBuilderCache.release(sb));
            if (Looper.myLooper() != null) {
                looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = Looper.myLooper();
            } else {
                looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
            TransmitHandler transmitHandler2 = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, new Handler.Callback(this) { // from class: X.0vtK
                public final WeakReference<C1763840vtL> a;

                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LIZ(message);
                        StackCarrier.restore();
                        return false;
                    } catch (Throwable th) {
                        StackCarrier.restore();
                        throw th;
                    }
                }

                {
                    this.a = new WeakReference<>(this);
                }

                public final void LIZ(Message v) throws JSONException {
                    /*
                        Method dump skipped, instructions count: 688
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1763830vtK.LIZ(android.os.Message):void");
                }

                public static void LIZJ(long j, String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("time", j);
                        jSONObject.put("state", 0);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.ve.au.TEAudioCaptureProxy$HandlerCallback", "willReportApplog", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    C1765520vw3.onEvent(str, jSONObject, "behavior");
                }

                public static void LIZIZ(long j, Integer num, String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        jSONObject.put("time", j);
                        jSONObject.put("state", num);
                        jSONObject.put("duration", jCurrentTimeMillis - j);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.ve.au.TEAudioCaptureProxy$HandlerCallback", "didReportApplog", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                        C1765520vw3.onEvent(str, jSONObject, "behavior", false, true);
                    } else {
                        C1765520vw3.onEvent(str, jSONObject, "behavior");
                    }
                }
            });
            QmiHandler.setName2(transmitHandler2, "TEAudioCaptureProxy_createHandler");
            return transmitHandler2;
        }
        return transmitHandler;
    }

    @Override // X.InterfaceC1763880vtP
    public final int start(Object obj) {
        if (this.LJII == null) {
            C1765120vvP.LIZJ("TEAudioCaptureProxy", "start, mHandler is null!");
            return -108;
        }
        this.LJIILJJIL = obj;
        LJFF(1, obj);
        return 0;
    }

    @Override // X.InterfaceC1763880vtP
    public final int stop(Object obj) {
        if (this.LJII == null) {
            C1765120vvP.LIZJ("TEAudioCaptureProxy", "stop, mHandler is null!");
            return -108;
        }
        C1763970vtY.LJI(0, "te_record_audio_mic_start_info", this.LJIILL.toString());
        LJFF(2, obj);
        return 0;
    }

    public final void LIZJ(Object obj) {
        synchronized (this.LJIILLIIL) {
            if (this.LIZ == 2) {
                LIZLLL(obj);
            }
            C1770550w4A c1770550w4A = this.LJIIJJI;
            if (c1770550w4A != null) {
                c1770550w4A.destroy();
                this.LJIIJJI = null;
            }
            InterfaceC1763860vtN interfaceC1763860vtN = this.LJFF;
            if (interfaceC1763860vtN != null) {
                interfaceC1763860vtN.release(obj);
                this.LJFF = null;
            }
            this.LJIIJ.set(false);
            this.LJIIIZ.open();
            this.LIZ = 0;
        }
    }

    @Override // X.InterfaceC1763880vtP
    public final synchronized int init(VEAudioCaptureSettings vEAudioCaptureSettings) {
        if (this.LJII != null) {
            if (this.LIZLLL > 0) {
                this.LJIIL = 3;
                this.LJIILIIL = 3;
                LJFF(0, vEAudioCaptureSettings);
            }
            return 0;
        }
        this.LJII = LIZ();
        this.LJIIL = 3;
        this.LJIILIIL = 3;
        LJFF(0, vEAudioCaptureSettings);
        return 0;
    }

    public final int LIZLLL(Object obj) {
        synchronized (this.LJIILLIIL) {
            if (this.LIZ != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mic stop in error state: ");
                sb.append(this.LIZ);
                C1765120vvP.LIZJ("TEAudioCaptureProxy", StringBuilderCache.release(sb));
                return -105;
            }
            C1770550w4A c1770550w4A = this.LJIIJJI;
            if (c1770550w4A != null) {
                c1770550w4A.stop();
            }
            InterfaceC1763860vtN interfaceC1763860vtN = this.LJFF;
            if (interfaceC1763860vtN == null) {
                C1765120vvP.LIZJ("TEAudioCaptureProxy", "mic stop error, audio record is null");
                return -105;
            }
            int iStop = interfaceC1763860vtN.stop(obj);
            this.LJI.LIZ(VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_STOP, iStop, null);
            this.LIZ = 1;
            return iStop;
        }
    }

    @Override // X.InterfaceC1763880vtP
    public final synchronized void release(Object obj) {
        long j;
        if (this.LJII == null) {
            C1765120vvP.LJIIIIZZ("TEAudioCaptureProxy", "release, mHandler is null!");
            return;
        }
        this.LJIIJ.set(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIIIZ.close();
        QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
        LJFF(3, obj);
        int i = this.LIZLLL;
        if (i > 0) {
            j = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configured timeout is ");
            sb.append(this.LIZLLL);
            C1765120vvP.LJI("TEAudioCaptureProxy", StringBuilderCache.release(sb));
        } else {
            j = 2000;
        }
        this.LJIIIZ.block(j);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mic release cost: ");
        sb2.append(jCurrentTimeMillis2);
        sb2.append("ms");
        C1765120vvP.LJI("TEAudioCaptureProxy", StringBuilderCache.release(sb2));
        if (jCurrentTimeMillis2 >= j) {
            C1765120vvP.LIZJ("TEAudioCaptureProxy", "mic release timeout");
        }
        if (this.LIZLLL == 0) {
            if (this.LJIIJ.get() && this.LJFF != null) {
                LIZJ(obj);
            }
            LIZIZ();
        } else if (this.LJIIJ.get() && this.LJFF != null) {
            LJFF(3, obj);
            this.LJIIIZ.block();
        }
    }

    public final void LJFF(int i, Object obj) {
        LJ(i, 0L, obj);
    }

    public final synchronized void LJ(int i, long j, Object obj) {
        TransmitHandler transmitHandler = this.LJII;
        if (transmitHandler == null) {
            C1765120vvP.LJI("TEAudioCaptureProxy", "send MSG error mHandler is null");
            return;
        }
        if (QmiHandler.hasMessages2(transmitHandler, i)) {
            QmiHandler.removeMessages2(this.LJII, i);
        }
        Message messageObtain = Message.obtain();
        messageObtain.obj = obj;
        messageObtain.what = i;
        if (j <= 0) {
            this.LJII.sendMessage(messageObtain);
        } else {
            this.LJII.sendMessageDelayed(messageObtain, j);
        }
    }
}
