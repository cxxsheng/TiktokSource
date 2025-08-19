package X;

import O.O;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.interactivity.api.IAudioController;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.SAMICoreCallBackListener;
import com.mammon.audiosdk.enums.SAMICoreAudioFormat;
import com.mammon.audiosdk.enums.SAMICoreCallBackEventType;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.enums.SAMICoreTokenType;
import com.mammon.audiosdk.structures.SAMICoreAsrContextCreateParameter;
import com.mammon.audiosdk.structures.SAMICoreAudioBin;
import com.mammon.audiosdk.structures.SAMICoreAudioBuffer;
import com.mammon.audiosdk.structures.SAMICoreAudioEncodeContextParameter;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreServerEvent;
import com.mammon.audiosdk.structures.SAMICoreWebSocketConnectionEvent;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0s6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618310s6c implements IAudioController, Handler.Callback {
    public final DataCenter a;
    public C671430QFe b;
    public PthreadHandlerThreadV2 e;
    public TransmitHandler f;
    public float[] g;
    public String h;
    public String i;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f3506m;
    public InterfaceC1618280s6Z p;
    public final AtomicReference<SAMICore> c = new AtomicReference<>();
    public final AtomicReference<SAMICore> d = new AtomicReference<>();
    public volatile String j = "";
    public volatile String k = "";
    public volatile boolean n = true;
    public final AtomicInteger o = new AtomicInteger(0);
    public final C1618410s6m q = new InterfaceC671450QFg() { // from class: X.0s6m
        @Override // X.InterfaceC671450QFg
        public final void LIZ(final byte[] pcmData) {
            SAMICore sAMICore;
            SAMICore sAMICore2;
            Intrinsics.checkNotNullParameter(pcmData, "pcmData");
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            final C1618310s6c c1618310s6c = this.LIZ;
            schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0s6a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1618280s6Z interfaceC1618280s6Z = c1618310s6c.p;
                    if (interfaceC1618280s6Z != null) {
                        interfaceC1618280s6Z.LIZ(pcmData);
                    }
                }
            });
            C1618310s6c c1618310s6c2 = this.LIZ;
            if (c1618310s6c2.g == null) {
                c1618310s6c2.g = new float[pcmData.length / 2];
            }
            if (!c1618310s6c2.n) {
                if (this.LIZ.f3506m && (sAMICore2 = this.LIZ.d.get()) != null && sAMICore2.getHandle() != 0) {
                    SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
                    sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_AudioBin;
                    SAMICoreAudioBin sAMICoreAudioBin = new SAMICoreAudioBin();
                    sAMICoreAudioBin.audioData = (byte[]) pcmData.clone();
                    sAMICoreBlock.audioData = new SAMICoreAudioBin[]{sAMICoreAudioBin};
                    sAMICoreBlock.numberAudioData = 1;
                    TransmitHandler transmitHandler = this.LIZ.f;
                    if (transmitHandler != null) {
                        transmitHandler.sendMessage(transmitHandler.obtainMessage(104, sAMICoreBlock));
                        return;
                    }
                    return;
                }
                if (this.LIZ.f3506m || (sAMICore = this.LIZ.c.get()) == null || sAMICore.getHandle() == 0) {
                    return;
                }
                SAMICoreBlock sAMICoreBlock2 = new SAMICoreBlock();
                sAMICoreBlock2.dataType = SAMICoreDataType.SAMICoreDataType_AudioBuffer;
                SAMICoreAudioBuffer[] sAMICoreAudioBufferArr = new SAMICoreAudioBuffer[1];
                float[] fArr = this.LIZ.g;
                SAMICoreAudioBuffer sAMICoreAudioBuffer = new SAMICoreAudioBuffer();
                sAMICoreAudioBuffer.numberChannels = 1;
                int length = pcmData.length >> 1;
                sAMICoreAudioBuffer.numberSamples = length;
                sAMICoreAudioBuffer.isInterleave = 0;
                sAMICoreAudioBuffer.data = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, length);
                for (int i = 0; i < fArr.length; i++) {
                    int i2 = i * 2;
                    short s = (short) ((pcmData[i2] & 255) | (pcmData[i2 + 1] << 8));
                    if (s == Short.MAX_VALUE) {
                        fArr[i] = 1.0f;
                    } else {
                        fArr[i] = s / 32768.0f;
                    }
                }
                sAMICoreAudioBuffer.data[0] = fArr;
                sAMICoreAudioBufferArr[0] = sAMICoreAudioBuffer;
                sAMICoreBlock2.audioData = sAMICoreAudioBufferArr;
                sAMICoreBlock2.numberAudioData = 1;
                TransmitHandler transmitHandler2 = this.LIZ.f;
                if (transmitHandler2 == null) {
                    return;
                }
                transmitHandler2.sendMessage(transmitHandler2.obtainMessage(101, sAMICoreBlock2));
            }
        }
    };
    public final C1618330s6e r = new SAMICoreCallBackListener() { // from class: X.0s6e
        @Override // com.mammon.audiosdk.SAMICoreCallBackListener
        public final void onMessageReceived(SAMICoreCallBackEventType sAMICoreCallBackEventType, SAMICoreBlock sAMICoreBlock) throws JSONException {
            int i;
            SAMICoreServerEvent sAMICoreServerEvent;
            Object[] objArr;
            SAMICoreServerEvent sAMICoreServerEvent2;
            String str;
            final List<C1618340s6f> list;
            Object[] objArr2;
            Object obj;
            IRoom iRoomMiddlewareRoom;
            SAMICoreServerEvent sAMICoreServerEvent3;
            Object[] objArr3;
            SAMICoreWebSocketConnectionEvent sAMICoreWebSocketConnectionEvent;
            Object[] objArr4;
            if (sAMICoreCallBackEventType == null) {
                i = -1;
            } else {
                i = C1618470s6s.LIZ[sAMICoreCallBackEventType.ordinal()];
            }
            Object obj2 = null;
            obj = null;
            obj = null;
            Object obj3 = null;
            IRoom iRoomMiddlewareRoom2 = null;
            obj = null;
            obj = null;
            Object obj4 = null;
            obj2 = null;
            obj2 = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i == 5) {
                            if (sAMICoreBlock != null && (objArr4 = sAMICoreBlock.audioData) != null && objArr4.length != 0) {
                                obj3 = objArr4[0];
                            }
                            if ((obj3 instanceof SAMICoreWebSocketConnectionEvent) && (sAMICoreWebSocketConnectionEvent = (SAMICoreWebSocketConnectionEvent) obj3) != null) {
                                final C1618310s6c c1618310s6c = this.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ASR_WebSocketStateChanged:");
                                sb.append(sAMICoreWebSocketConnectionEvent.state);
                                C944170aZI.LIZJ(StringBuilderCache.release(sb));
                                int i2 = sAMICoreWebSocketConnectionEvent.state;
                                if (i2 != 2 && i2 != 3) {
                                    return;
                                }
                                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0rDp
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c1618310s6c.o.set(0);
                                        SAMICore andSet = c1618310s6c.d.getAndSet(null);
                                        if (andSet != null) {
                                            C1618310s6c c1618310s6c2 = c1618310s6c;
                                            andSet.setListener(null);
                                            c1618310s6c2.getClass();
                                            C1618310s6c.LIZJ(andSet);
                                        }
                                    }
                                });
                                return;
                            }
                            C944170aZI.LIZ(sAMICoreCallBackEventType.getValue(), GsonProtectorUtils.toJson(GsonHelper.get(), sAMICoreBlock));
                            return;
                        }
                        return;
                    }
                    if (sAMICoreBlock != null && (objArr3 = sAMICoreBlock.audioData) != null && objArr3.length != 0) {
                        obj = objArr3[0];
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof SAMICoreServerEvent) && (sAMICoreServerEvent3 = (SAMICoreServerEvent) obj) != null) {
                        C1618310s6c c1618310s6c2 = this.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("event:");
                        sb2.append(sAMICoreServerEvent3.event);
                        sb2.append(", status_code:");
                        sb2.append(sAMICoreServerEvent3.statusCode);
                        sb2.append(", status_text: ");
                        sb2.append(sAMICoreServerEvent3.statusText);
                        sb2.append(", task_id:");
                        sb2.append(sAMICoreServerEvent3.taskId);
                        sb2.append(", message_id:");
                        sb2.append(sAMICoreServerEvent3.messageId);
                        C944170aZI.LIZJ(StringBuilderCache.release(sb2));
                        InteractivityMonitor.Event event = InteractivityMonitor.Event.AudioTransferError;
                        DataCenter dataCenter = c1618310s6c2.a;
                        if (dataCenter != null) {
                            iRoomMiddlewareRoom2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ResponseCode ");
                        sb3.append(sAMICoreServerEvent3.statusCode);
                        InteractivityMonitor.LIZIZ(event, iRoomMiddlewareRoom2, 2, StringBuilderCache.release(sb3), 16);
                    } else {
                        C1618310s6c c1618310s6c3 = this.LIZ;
                        C944170aZI.LIZ(sAMICoreCallBackEventType.getValue(), GsonProtectorUtils.toJson(GsonHelper.get(), sAMICoreBlock));
                        InteractivityMonitor.Event event2 = InteractivityMonitor.Event.AudioTransferError;
                        DataCenter dataCenter2 = c1618310s6c3.a;
                        if (dataCenter2 != null) {
                            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2);
                        } else {
                            iRoomMiddlewareRoom = null;
                        }
                        InteractivityMonitor.LIZIZ(event2, iRoomMiddlewareRoom, 3, null, 24);
                    }
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final C1618310s6c c1618310s6c4 = this.LIZ;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0rDq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1618310s6c4.o.compareAndSet(1, 0);
                            InterfaceC1618280s6Z interfaceC1618280s6Z = c1618310s6c4.p;
                            if (interfaceC1618280s6Z != null) {
                                interfaceC1618280s6Z.LJ();
                            }
                            SAMICore andSet = c1618310s6c4.d.getAndSet(null);
                            if (andSet != null) {
                                C1618310s6c c1618310s6c5 = c1618310s6c4;
                                andSet.setListener(null);
                                c1618310s6c5.getClass();
                                C1618310s6c.LIZJ(andSet);
                            }
                        }
                    });
                    return;
                }
                if (sAMICoreBlock != null && (objArr2 = sAMICoreBlock.audioData) != null && objArr2.length != 0) {
                    obj4 = objArr2[0];
                }
                if ((obj4 instanceof SAMICoreServerEvent) && (sAMICoreServerEvent2 = (SAMICoreServerEvent) obj4) != null && (str = sAMICoreServerEvent2.textMsg) != null) {
                    final C1618310s6c c1618310s6c5 = this.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Receive Asr Result:");
                    sb4.append(str);
                    sb4.append(" Asr Result:");
                    sb4.append(c1618310s6c5.j);
                    sb4.append(" + Term:");
                    sb4.append(c1618310s6c5.k);
                    C944170aZI.LIZJ(StringBuilderCache.release(sb4));
                    C1618350s6g c1618350s6g = (C1618350s6g) GsonProtectorUtils.fromJson(GsonHelper.get(), str, C1618350s6g.class);
                    if (c1618350s6g != null && (list = c1618350s6g.LIZ) != null && list.size() > 0 && c1618310s6c5.f3506m && AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0s6d
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2 = list.get(0).LIZ;
                            if (str2 != null && c1618310s6c5.f3506m && str2.length() > 0) {
                                C1618310s6c c1618310s6c6 = c1618310s6c5;
                                List<C1618340s6f> list2 = list;
                                c1618310s6c6.k = str2;
                                InterfaceC1618280s6Z interfaceC1618280s6Z = c1618310s6c6.p;
                                if (interfaceC1618280s6Z != null) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(c1618310s6c6.j);
                                    sb5.append(c1618310s6c6.k);
                                    interfaceC1618280s6Z.LIZIZ(StringBuilderCache.release(sb5));
                                }
                                if (!list2.get(0).LIZLLL) {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append(c1618310s6c6.j);
                                    sb6.append(c1618310s6c6.k);
                                    c1618310s6c6.j = StringBuilderCache.release(sb6);
                                    c1618310s6c6.k = "";
                                }
                            }
                        }
                    }) != null) {
                        return;
                    }
                }
                C944170aZI.LIZ(sAMICoreCallBackEventType.getValue(), GsonProtectorUtils.toJson(GsonHelper.get(), sAMICoreBlock));
                return;
            }
            if (sAMICoreBlock != null && (objArr = sAMICoreBlock.audioData) != null && objArr.length != 0) {
                obj2 = objArr[0];
            }
            if ((obj2 instanceof SAMICoreServerEvent) && (sAMICoreServerEvent = (SAMICoreServerEvent) obj2) != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("event:");
                sb5.append(sAMICoreServerEvent.event);
                sb5.append(", status_code:");
                sb5.append(sAMICoreServerEvent.statusCode);
                sb5.append(", status_text: ");
                sb5.append(sAMICoreServerEvent.statusText);
                sb5.append(", task_id:");
                sb5.append(sAMICoreServerEvent.taskId);
                sb5.append(", message_id:");
                sb5.append(sAMICoreServerEvent.messageId);
                C944170aZI.LIZJ(StringBuilderCache.release(sb5));
            } else {
                C944170aZI.LIZ(sAMICoreCallBackEventType.getValue(), GsonProtectorUtils.toJson(GsonHelper.get(), sAMICoreBlock));
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("audioAsrListener ASR_Started: ");
            sb6.append(this.LIZ.o.get());
            C944170aZI.LIZJ(StringBuilderCache.release(sb6));
            Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
            final C1618310s6c c1618310s6c6 = this.LIZ;
            schedulerMainThread2.scheduleDirect(new Runnable() { // from class: X.0rZ6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1618310s6c6.o.compareAndSet(1, 2);
                }
            });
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

    public final void LIZIZ() {
        if (this.e == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Audio_Process");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "BaseAudioKernel_createRecorderAndSamiCore_processHandler");
            this.f = transmitHandler;
            this.e = pthreadHandlerThreadV2;
        }
        if (this.b == null) {
            C671430QFe c671430QFe = new C671430QFe();
            c671430QFe.LIZLLL = this.q;
            this.b = c671430QFe;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createRecorderAndSamiCore: ");
        sb.append(this.d.get());
        C944170aZI.LIZJ(StringBuilderCache.release(sb));
        AtomicReference<SAMICore> atomicReference = this.c;
        SAMICore sAMICore = new SAMICore();
        while (!atomicReference.compareAndSet(null, sAMICore) && atomicReference.get() == null) {
        }
        AtomicReference<SAMICore> atomicReference2 = this.d;
        SAMICore sAMICore2 = new SAMICore();
        sAMICore2.setListener(this.r);
        while (!atomicReference2.compareAndSet(null, sAMICore2) && atomicReference2.get() == null) {
        }
    }

    public final void LIZLLL() {
        if (this.e == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Audio_Process");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "BaseAudioKernel_samiCoreConnectWebsocket_processHandler");
            this.f = transmitHandler;
            this.e = pthreadHandlerThreadV2;
        }
        AtomicReference<SAMICore> atomicReference = this.d;
        SAMICore sAMICore = new SAMICore();
        sAMICore.setListener(this.r);
        while (!atomicReference.compareAndSet(null, sAMICore) && atomicReference.get() == null) {
        }
        TransmitHandler transmitHandler2 = this.f;
        if (transmitHandler2 != null) {
            transmitHandler2.sendMessage(transmitHandler2.obtainMessage(103));
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAudioController
    public final void clear() {
        this.f3506m = false;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.e;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
        }
        this.e = null;
        this.f = null;
        C671430QFe c671430QFe = this.b;
        if (c671430QFe != null) {
            c671430QFe.LIZLLL = null;
            TokenCert cert = C1583280rC7.LJ;
            Intrinsics.checkNotNullParameter(cert, "cert");
            try {
                AudioRecord audioRecord = c671430QFe.LIZJ;
                if (audioRecord != null) {
                    C671470QFi.LIZ(audioRecord, cert);
                }
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.au.aud6", "rel", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                C944170aZI.LIZJ(O.C("Release Record BPEAException: ", e.getMessage()));
            } catch (IllegalStateException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.int.com4.au.aud6", "rel", "java/lang/IllegalStateException", ProfileManager.VERSION);
                C944170aZI.LIZJ(O.C("Release Record Exception: ", e2.getMessage()));
            }
        }
        this.b = null;
        SAMICore andSet = this.c.getAndSet(null);
        if (andSet != null) {
            LIZJ(andSet);
        }
        SAMICore andSet2 = this.d.getAndSet(null);
        if (andSet2 != null) {
            andSet2.setListener(null);
            LIZJ(andSet2);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAudioController
    public final boolean startAsrAudio() {
        this.f3506m = true;
        this.n = false;
        LIZIZ();
        this.j = "";
        this.k = "";
        C671430QFe c671430QFe = this.b;
        if (c671430QFe != null) {
            c671430QFe.LIZ(C1583280rC7.LIZJ);
        }
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.muteLivePlayerClient();
        }
        RxBus.LIZJ().LIZ(new C1529005rx());
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_comment_is_audio_recording", Boolean.TRUE);
        }
        TransmitHandler transmitHandler = this.f;
        if (transmitHandler != null) {
            transmitHandler.sendMessage(transmitHandler.obtainMessage(103));
        }
        HashMap map = new HashMap();
        map.put("entrance", "asr_pannel");
        IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService2 != null) {
            iInteractivityInjectService2.buildVsRoomLog(this.a, map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_voice_comment_click", map, IRoom.class, C274780Aj3.class);
        C944170aZI.LIZJ("startAsrAudio");
        return true;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAudioController
    public final boolean stopAsrAudio() {
        IInteractivityInjectService iInteractivityInjectService;
        IRoom iRoomMiddlewareRoom;
        this.n = true;
        DataCenter dataCenter = this.a;
        if ((dataCenter == null || !((Boolean) dataCenter.get("data_game_screen_cast_tv", (String) Boolean.FALSE)).booleanValue()) && (iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)) != null) {
            iInteractivityInjectService.unmuteLivePlayerClient();
        }
        C671430QFe c671430QFe = this.b;
        if (c671430QFe != null) {
            c671430QFe.LIZIZ(C1583280rC7.LIZLLL);
        }
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_room_comment_is_audio_recording", Boolean.FALSE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(this.k);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1618280s6Z interfaceC1618280s6Z = this.p;
        if (interfaceC1618280s6Z != null) {
            interfaceC1618280s6Z.LJFF(strRelease);
        }
        if (strRelease.length() == 0) {
            InteractivityMonitor.Event event = InteractivityMonitor.Event.AudioTransferError;
            DataCenter dataCenter3 = this.a;
            if (dataCenter3 != null) {
                iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter3);
            } else {
                iRoomMiddlewareRoom = null;
            }
            InteractivityMonitor.LIZIZ(event, iRoomMiddlewareRoom, 1, null, 24);
        }
        TransmitHandler transmitHandler = this.f;
        if (transmitHandler != null) {
            transmitHandler.sendMessage(transmitHandler.obtainMessage(105));
        }
        C944170aZI.LIZJ("stopAsrAudio");
        return true;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAudioController
    public final boolean startRecordAudio() throws JSONException {
        int iIntValue;
        this.f3506m = false;
        this.n = false;
        LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C442650HHg.LIZ()).getAbsolutePath());
        sb.append("/audio/");
        this.h = StringBuilderCache.release(sb);
        File file = new File(this.h);
        Integer numValueOf = null;
        if (!file.exists()) {
            file.mkdir();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.h);
        sb2.append(DigestUtils.md5Hex(String.valueOf(System.currentTimeMillis())));
        sb2.append(".aac");
        this.i = StringBuilderCache.release(sb2);
        SAMICoreAudioEncodeContextParameter sAMICoreAudioEncodeContextParameter = new SAMICoreAudioEncodeContextParameter();
        sAMICoreAudioEncodeContextParameter.sampleRate = 16000;
        sAMICoreAudioEncodeContextParameter.channel = 1;
        sAMICoreAudioEncodeContextParameter.inputFormat = SAMICoreAudioFormat.PCM;
        sAMICoreAudioEncodeContextParameter.outputFormat = SAMICoreAudioFormat.AAC;
        sAMICoreAudioEncodeContextParameter.outputPath = this.i;
        sAMICoreAudioEncodeContextParameter.bitRate = 16000;
        SAMICore sAMICore = this.c.get();
        if (sAMICore != null) {
            numValueOf = Integer.valueOf(sAMICore.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_Audio_Encode, sAMICoreAudioEncodeContextParameter));
        }
        this.l = SystemClock.elapsedRealtime();
        if (numValueOf == null || numValueOf.intValue() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create encoder handle failed, ret ");
            sb3.append(numValueOf);
            C944170aZI.LIZJ(StringBuilderCache.release(sb3));
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -10086;
            }
            C944170aZI.LIZIZ(1, iIntValue);
        }
        C671430QFe c671430QFe = this.b;
        if (c671430QFe != null) {
            c671430QFe.LIZ(C1583280rC7.LIZJ);
        }
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.muteLivePlayerClient();
        }
        RxBus.LIZJ().LIZ(new C1529005rx());
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_comment_is_audio_recording", Boolean.TRUE);
        }
        HashMap map = new HashMap();
        map.put("entrance", "voice_pannel");
        IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService2 != null) {
            iInteractivityInjectService2.buildVsRoomLog(this.a, map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_voice_comment_click", map, IRoom.class, C274780Aj3.class);
        C944170aZI.LIZJ("startRecordAudio");
        return true;
    }

    public static void LIZJ(SAMICore sAMICore) {
        if (sAMICore.getHandle() != 0) {
            sAMICore.SAMICoreDestroyHandle();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0s6m] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0s6e] */
    public C1618310s6c(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    public final void LIZ(Message msg) throws JSONException {
        SAMICore sAMICore;
        SAMICoreBlock sAMICoreBlock;
        SAMICore sAMICore2;
        SAMICore sAMICore3;
        String str;
        SAMICoreBlock sAMICoreBlock2;
        SAMICore sAMICore4;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == 101) {
            Object obj = msg.obj;
            if ((obj instanceof SAMICoreBlock) && (sAMICoreBlock2 = (SAMICoreBlock) obj) != null && (sAMICore4 = this.c.get()) != null) {
                sAMICore4.SAMICoreProcess(sAMICoreBlock2, null);
                return;
            }
            return;
        }
        if (i == 102) {
            TransmitHandler transmitHandler = this.f;
            if (transmitHandler != null) {
                QmiHandler.removeMessages2(transmitHandler, 101);
            }
            SAMICore andSet = this.c.getAndSet(null);
            if (andSet != null) {
                LIZJ(andSet);
            }
            if (msg.arg1 != 1001) {
                return;
            }
            final long j = msg.arg2;
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0s6b
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1618310s6c c1618310s6c = this.a;
                    InterfaceC1618280s6Z interfaceC1618280s6Z = c1618310s6c.p;
                    if (interfaceC1618280s6Z != null) {
                        interfaceC1618280s6Z.LIZLLL(j, c1618310s6c.i);
                    }
                }
            });
            return;
        }
        if (i == 103) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initOnlineAsrSamiCore connectState: ");
            sb.append(this.o.get());
            C944170aZI.LIZJ(StringBuilderCache.release(sb));
            if (!this.o.compareAndSet(0, 1) || (sAMICore3 = this.d.get()) == null || sAMICore3.getHandle() != 0) {
                return;
            }
            Pair<String, JSONObject> pairCreateSamiTokenParams = ((IInteractivityInjectService) ServiceManager.LJIIJ(IInteractivityInjectService.class)).createSamiTokenParams();
            if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isBoe()) {
                str = "sami-api-boe.byted.org";
            } else {
                str = "sami.bytedance.com";
            }
            SAMICoreAsrContextCreateParameter sAMICoreAsrContextCreateParameter = new SAMICoreAsrContextCreateParameter();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("wss://");
            sb2.append(str);
            sb2.append("/api/v1/ws");
            sAMICoreAsrContextCreateParameter.url = StringBuilderCache.release(sb2);
            sAMICoreAsrContextCreateParameter.appKey = pairCreateSamiTokenParams.getFirst();
            sAMICoreAsrContextCreateParameter.tokenType = SAMICoreTokenType.TOKEN_TO_C_D;
            sAMICoreAsrContextCreateParameter.token = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(pairCreateSamiTokenParams.getSecond());
            sAMICoreAsrContextCreateParameter.format = "pcm";
            sAMICoreAsrContextCreateParameter.sampleRate = 16000;
            sAMICoreAsrContextCreateParameter.channel = 1;
            int iSAMICoreCreateHandleByIdentify = sAMICore3.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_Streaming_ASR_Online, sAMICoreAsrContextCreateParameter);
            if (iSAMICoreCreateHandleByIdentify == 0) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create asr handle failed, ret ");
            sb3.append(iSAMICoreCreateHandleByIdentify);
            C944170aZI.LIZJ(StringBuilderCache.release(sb3));
            C944170aZI.LIZIZ(2, iSAMICoreCreateHandleByIdentify);
            return;
        }
        if (i == 104) {
            Object obj2 = msg.obj;
            if (!(obj2 instanceof SAMICoreBlock) || (sAMICoreBlock = (SAMICoreBlock) obj2) == null || (sAMICore2 = this.d.get()) == null) {
                return;
            }
            sAMICore2.SAMICoreProcess(sAMICoreBlock, null);
            return;
        }
        if (i != 105 || (sAMICore = this.d.get()) == null) {
            return;
        }
        SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyId_ASR_Online_Reset_Recognition;
        if (sAMICore.getHandle() == 0) {
            return;
        }
        sAMICore.SAMICoreSetProperty(sAMICorePropertyId, null);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAudioController
    public final boolean stopRecordAudio(boolean z, boolean z2) {
        IInteractivityInjectService iInteractivityInjectService;
        TransmitHandler transmitHandler;
        this.n = true;
        DataCenter dataCenter = this.a;
        if ((dataCenter == null || !((Boolean) dataCenter.get("data_game_screen_cast_tv", (String) Boolean.FALSE)).booleanValue()) && (iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)) != null) {
            iInteractivityInjectService.unmuteLivePlayerClient();
        }
        C671430QFe c671430QFe = this.b;
        if (c671430QFe != null) {
            c671430QFe.LIZIZ(C1583280rC7.LIZLLL);
        }
        DataCenter dataCenter2 = this.a;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_room_comment_is_audio_recording", Boolean.FALSE);
        }
        if (z2) {
            TransmitHandler transmitHandler2 = this.f;
            if (transmitHandler2 != null) {
                transmitHandler2.sendEmptyMessage(102);
            }
            return true;
        }
        if (z && (transmitHandler = this.f) != null) {
            transmitHandler.sendMessage(transmitHandler.obtainMessage(102, 1001, (int) (SystemClock.elapsedRealtime() - this.l)));
        }
        C944170aZI.LIZJ("stopRecordAudio");
        return true;
    }
}
