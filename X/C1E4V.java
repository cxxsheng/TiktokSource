package X;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.bridge.method.audio.AsrStateChangeEvent;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "不支持 LLM 能力，请使用 AsrCoreWithLLM 代替")
/* renamed from: X.1E4V, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4V implements Handler.Callback {
    public static final WeakHashMap<View, C1E4V> o = new WeakHashMap<>();
    public JSBridgeManager a;
    public InterfaceC2279511E4c b;
    public CallContext c;
    public String d;
    public int e;
    public int f;
    public C637370OsW g;
    public PthreadHandlerThreadV2 h;
    public TransmitHandler i;
    public volatile String j = "";
    public volatile String k = "";
    public final AtomicInteger l = new AtomicInteger(0);

    /* renamed from: m, reason: collision with root package name */
    public final C1E4X f4765m = new InterfaceC637390OsY() { // from class: X.1E4X
        @Override // X.InterfaceC637390OsY
        public final void LIZ(byte[] pcmData) {
            Intrinsics.checkNotNullParameter(pcmData, "pcmData");
            TransmitHandler transmitHandler = this.LIZ.i;
            if (transmitHandler != null) {
                transmitHandler.sendMessage(transmitHandler.obtainMessage(104, pcmData));
            }
        }
    };
    public final C1E4S n = new InterfaceC1618390s6k() { // from class: X.1E4S
        @Override // X.InterfaceC1618390s6k
        public final void LIZLLL() {
            C1E4V.LIZLLL(this.LIZ, AsrStateChangeEvent.Type.Finished, null, 6);
            this.LIZ.LJ();
        }

        @Override // X.InterfaceC1618390s6k
        public final void LIZIZ() {
            C1E4V.LIZLLL(this.LIZ, AsrStateChangeEvent.Type.Started, null, 6);
            this.LIZ.l.compareAndSet(1, 2);
            C1E4V c1e4v = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAsrStarted--connected status ");
            sb.append(this.LIZ.l.get());
            String strRelease = StringBuilderCache.release(sb);
            c1e4v.getClass();
            C1E4V.LIZIZ(strRelease);
        }

        @Override // X.InterfaceC1618390s6k
        public final void LJ(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.LIZ.LJ();
            C1E4V.LIZLLL(this.LIZ, AsrStateChangeEvent.Type.Failed, message, 4);
            this.LIZ.LJFF();
        }

        @Override // X.InterfaceC1618390s6k
        public final void LIZ(int i) {
            if (i != 2 && i != 3) {
                return;
            }
            C1E4V c1e4v = this.LIZ;
            AsrStateChangeEvent.Type type = AsrStateChangeEvent.Type.WebSocketStateChanged;
            Boolean bool = Boolean.FALSE;
            c1e4v.getClass();
            AndroidSchedulers.mainThread().scheduleDirect(new C1E4T(c1e4v, type, null, bool));
            this.LIZ.l.set(0);
            this.LIZ.LJ();
            this.LIZ.LJFF();
        }

        @Override // X.InterfaceC1618390s6k
        public final void LIZJ(String result, boolean z) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.LIZ.k = result;
            C1E4V c1e4v = this.LIZ;
            AsrStateChangeEvent.Type type = AsrStateChangeEvent.Type.GetResulted;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.j);
            sb.append(this.LIZ.k);
            C1E4V.LIZLLL(c1e4v, type, StringBuilderCache.release(sb), 4);
            if (!z) {
                C1E4V c1e4v2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1e4v2.j);
                sb2.append(this.LIZ.k);
                c1e4v2.j = StringBuilderCache.release(sb2);
                this.LIZ.k = "";
            }
        }
    };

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

    public final void LJFF() {
        LIZIZ("updateNetworkState");
        final int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.1E4Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSBridgeManager jSBridgeManager = this.a.a;
                if (jSBridgeManager != null) {
                    jSBridgeManager.sendJSEvent("networkStatusChange", new JSONObject().put("quality", effectiveConnectionType));
                }
            }
        });
    }

    public final void LIZJ() {
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.1E4b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2279511E4c interfaceC2279511E4c = this.a.b;
                if (interfaceC2279511E4c != null) {
                    interfaceC2279511E4c.LIZIZ(true);
                }
            }
        });
        if (this.g == null) {
            C637370OsW c637370OsW = new C637370OsW();
            c637370OsW.LIZLLL = this.f4765m;
            this.g = c637370OsW;
            LIZIZ("init audio recorder");
        }
        C637370OsW c637370OsW2 = this.g;
        if (c637370OsW2 != null) {
            try {
                AudioRecord audioRecord = c637370OsW2.LIZJ;
                if (audioRecord != null) {
                    C637370OsW.LIZIZ(audioRecord);
                }
                c637370OsW2.LJFF = 2;
                TransmitHandler transmitHandler = c637370OsW2.LJ;
                if (transmitHandler != null) {
                    transmitHandler.post(c637370OsW2.LJI);
                }
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.au.aud6", "strec", "java/lang/IllegalStateException", ProfileManager.VERSION);
                List<C18N8> list = C18N3.LIZ;
                LogLevel logLevel = LogLevel.ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Start Record Exception: ");
                sb.append(e.getMessage());
                C18N3.LIZ(new C18N5("AudioRecorder", logLevel, e, StringBuilderCache.release(sb)), true);
            }
            LIZIZ("start audio recorder");
        }
    }

    public final void LJ() {
        LIZIZ("stop record");
        C637370OsW c637370OsW = this.g;
        if (c637370OsW != null) {
            try {
                AudioRecord audioRecord = c637370OsW.LIZJ;
                if (audioRecord != null) {
                    C637370OsW.LIZJ(audioRecord);
                }
                c637370OsW.LJFF = 1;
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.au.aud6", "storec", "java/lang/IllegalStateException", ProfileManager.VERSION);
                List<C18N8> list = C18N3.LIZ;
                LogLevel logLevel = LogLevel.ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Stop Record Exception: ");
                sb.append(e.getMessage());
                C18N3.LIZ(new C18N5("AudioRecorder", logLevel, e, StringBuilderCache.release(sb)), true);
            }
            c637370OsW.LIZLLL = null;
            try {
                AudioRecord audioRecord2 = c637370OsW.LIZJ;
                if (audioRecord2 != null) {
                    C637370OsW.LIZ(audioRecord2);
                }
            } catch (IllegalStateException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ann.br.met.au.aud6", "rel", "java/lang/IllegalStateException", ProfileManager.VERSION);
                List<C18N8> list2 = C18N3.LIZ;
                LogLevel logLevel2 = LogLevel.ERROR;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Release Record Exception: ");
                sb2.append(e2.getMessage());
                C18N3.LIZ(new C18N5("AudioRecorder", logLevel2, e2, StringBuilderCache.release(sb2)), true);
            }
        }
        this.g = null;
    }

    public static void LIZIZ(String str) {
        List<C18N8> list = C18N3.LIZ;
        C18N3.LIZIZ(new C18N5("AsrCore", LogLevel.DEBUG, null, str));
    }

    public final void LIZ(Message msg) {
        Object objCreateFailure;
        Object objCreateFailure2;
        View hybridView;
        Object objCreateFailure3;
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        switch (msg.what) {
            case 103:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createHandle connectState: ");
                sb.append(this.l.get());
                LIZIZ(StringBuilderCache.release(sb));
                try {
                    this.l.compareAndSet(0, 1);
                    String str2 = this.d;
                    if (str2 != null && str2.length() != 0) {
                        str = this.d;
                        Intrinsics.checkNotNull(str);
                    } else {
                        str = "KHBEDXeGDw";
                    }
                    CallContext callContext = this.c;
                    Intrinsics.checkNotNull(callContext);
                    String bizKey = callContext.getBizKey();
                    Intrinsics.checkNotNullExpressionValue(bizKey, "context!!.bizKey");
                    if (((C1E4Z) Annie.LJIIIZ(C1E4Z.class, bizKey)).LJJLIIIJL(str, this.e, this.f, this.n)) {
                        LIZJ();
                    } else {
                        this.l.set(0);
                        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.1E4a
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC2279511E4c interfaceC2279511E4c = this.a.b;
                                if (interfaceC2279511E4c != null) {
                                    interfaceC2279511E4c.LIZIZ(false);
                                }
                                this.a.LJFF();
                            }
                        });
                    }
                    objCreateFailure3 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure3);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.br.met.au.AsrCore", "createHandle", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                if (thM1869exceptionOrNullimpl != null) {
                    List<C18N8> list = C18N3.LIZ;
                    C18N3.LIZ(new C18N5("AsrCore", LogLevel.ERROR, thM1869exceptionOrNullimpl, "Failed to createHandle: IAnnieBridgeAsrService not implemented in host"), true);
                    this.l.set(0);
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.1E4a
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC2279511E4c interfaceC2279511E4c = this.a.b;
                            if (interfaceC2279511E4c != null) {
                                interfaceC2279511E4c.LIZIZ(false);
                            }
                            this.a.LJFF();
                        }
                    });
                    break;
                }
                break;
            case 104:
                try {
                    CallContext callContext2 = this.c;
                    Intrinsics.checkNotNull(callContext2);
                    String bizKey2 = callContext2.getBizKey();
                    Intrinsics.checkNotNullExpressionValue(bizKey2, "context!!.bizKey");
                    C1E4Z c1e4z = (C1E4Z) Annie.LJIIIZ(C1E4Z.class, bizKey2);
                    Object obj = msg.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
                    c1e4z.LLFII((byte[]) obj);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ann.br.met.au.AsrCore", "com_bytedance_android_annie_bridge_method_audio_AsrCore_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 != null) {
                    List<C18N8> list2 = C18N3.LIZ;
                    C18N3.LIZ(new C18N5("AsrCore", LogLevel.ERROR, thM1869exceptionOrNullimpl2, "Failed to process audio: IAnnieBridgeAsrService not implemented in host"), true);
                    break;
                }
                break;
            case 105:
                LIZIZ("=========clear======");
                LJ();
                LIZIZ("=========destroyHandle======");
                try {
                    CallContext callContext3 = this.c;
                    Intrinsics.checkNotNull(callContext3);
                    String bizKey3 = callContext3.getBizKey();
                    Intrinsics.checkNotNullExpressionValue(bizKey3, "context!!.bizKey");
                    ((C1E4Z) Annie.LJIIIZ(C1E4Z.class, bizKey3)).LJJI();
                    objCreateFailure2 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.ann.br.met.au.AsrCore", "destroyHandle", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                if (thM1869exceptionOrNullimpl3 != null) {
                    List<C18N8> list3 = C18N3.LIZ;
                    C18N3.LIZ(new C18N5("AsrCore", LogLevel.ERROR, thM1869exceptionOrNullimpl3, "Failed to destroyHandle: IAnnieBridgeAsrService not implemented in host"), true);
                }
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.h;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quit();
                }
                this.h = null;
                this.i = null;
                CallContext callContext4 = this.c;
                if (callContext4 != null && (hybridView = callContext4.getHybridView()) != null) {
                    LIZIZ("========remove instance======");
                    o.remove(hybridView);
                }
                this.c = null;
                this.b = null;
                break;
        }
    }

    public static void LIZLLL(C1E4V c1e4v, AsrStateChangeEvent.Type type, String str, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        c1e4v.getClass();
        AndroidSchedulers.mainThread().scheduleDirect(new C1E4T(c1e4v, type, str, null));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1E4X] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1E4S] */
    public C1E4V(JSBridgeManager jSBridgeManager, InterfaceC2279511E4c interfaceC2279511E4c, CallContext callContext, String str, int i, int i2, int i3) {
        this.a = jSBridgeManager;
        this.b = interfaceC2279511E4c;
        this.c = callContext;
        this.d = str;
        this.e = i;
        this.f = i2;
    }
}
