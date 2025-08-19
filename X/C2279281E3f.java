package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1E3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279281E3f implements Handler.Callback {

    /* renamed from: m, reason: collision with root package name */
    public static final TokenCert f4764m;
    public static final TokenCert n;
    public static final TokenCert o;
    public static final TokenCert p;
    public final C0Q9P a;
    public C0QFX b;
    public C1E3N c;
    public PthreadHandlerThreadV2 d;
    public TransmitHandler e;
    public volatile boolean f;
    public volatile boolean g;
    public InterfaceC2279441E3v h;
    public String i;
    public final Integer j;
    public final C1E3U k;
    public final C2279311E3i l;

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

    static {
        TokenCert.Companion companion = TokenCert.Companion;
        f4764m = companion.with("bpea-live_audiocomment_check_permssion_v1");
        n = companion.with("bpea-live_audiocomment_req_permssion");
        o = companion.with("bpea-live_audio_comment_record");
        p = companion.with("bpea-live_audio_comment_record_stop");
        companion.with("bpea-live_audio_comment_record_release");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1E3U] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1E3i] */
    public C2279281E3f(C0Q9P params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.g = true;
        this.i = "";
        this.j = AnonymousClass0838.LIZ.getValue();
        this.k = new C0QFZ() { // from class: X.1E3U
            @Override // X.C0QFZ
            public final void LIZ(int i, byte[] pcmData) {
                C1E3N c1e3n;
                C1E3N c1e3n2;
                int length;
                String str;
                Intrinsics.checkNotNullParameter(pcmData, "pcmData");
                if (!this.LIZ.g && this.LIZ.f && (c1e3n = this.LIZ.c) != null && c1e3n.LJI && c1e3n.LIZIZ() && (c1e3n2 = this.LIZ.c) != null) {
                    Integer numValueOf = Integer.valueOf(i);
                    if (c1e3n2.LJ && c1e3n2.LJI && c1e3n2.LIZIZ()) {
                        if (numValueOf != null) {
                            length = numValueOf.intValue();
                        } else {
                            length = pcmData.length;
                        }
                        int iFeedAudio = c1e3n2.LIZLLL.feedAudio(pcmData, length);
                        if (iFeedAudio != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("feed audio error. ret=");
                            sb.append(iFeedAudio);
                            sb.append(" state=");
                            int i2 = c1e3n2.LIZIZ.get();
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        if (i2 != 3) {
                                            if (i2 != 4) {
                                                str = "unknown";
                                            } else {
                                                str = "stopping";
                                            }
                                        } else {
                                            str = "running";
                                        }
                                    } else {
                                        str = "starting";
                                    }
                                } else {
                                    str = "idle";
                                }
                            } else {
                                str = "invalid";
                            }
                            sb.append(str);
                            c1e3n2.LIZLLL(StringBuilderCache.release(sb));
                        }
                    }
                }
            }
        };
        this.l = new C1E3T() { // from class: X.1E3i
            @Override // X.C1E3S
            public final void LIZJ(final C671420QFd err) {
                Intrinsics.checkNotNullParameter(err, "err");
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                final C2279281E3f c2279281E3f = this.LIZ;
                schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.1E3s
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2279441E3v interfaceC2279441E3v = c2279281E3f.h;
                        if (interfaceC2279441E3v != null) {
                            interfaceC2279441E3v.LIZIZ(err);
                        }
                    }
                });
            }

            @Override // X.C1E3S
            public final void onStart(final String reqId) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                C1E3N c1e3n = this.LIZ.c;
                if (c1e3n != null) {
                    c1e3n.LJI = true;
                }
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                final C2279281E3f c2279281E3f = this.LIZ;
                schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.1E3w
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2279441E3v interfaceC2279441E3v = c2279281E3f.h;
                        if (interfaceC2279441E3v != null) {
                            interfaceC2279441E3v.onStart(reqId);
                        }
                    }
                });
                TransmitHandler transmitHandler = this.LIZ.e;
                if (transmitHandler != null) {
                    transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(24, reqId), r1.j.intValue() * 1000);
                }
            }

            @Override // X.C1E3S
            public final void onStop(final String reqId) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                C1E3N c1e3n = this.LIZ.c;
                if (c1e3n != null) {
                    c1e3n.LJI = false;
                }
                C2279281E3f c2279281E3f = this.LIZ;
                c2279281E3f.i = "";
                TransmitHandler transmitHandler = c2279281E3f.e;
                if (transmitHandler != null) {
                    QmiHandler.removeMessages2(transmitHandler, 24);
                }
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                final C2279281E3f c2279281E3f2 = this.LIZ;
                schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.1E3x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2279441E3v interfaceC2279441E3v = c2279281E3f2.h;
                        if (interfaceC2279441E3v != null) {
                            interfaceC2279441E3v.onStop(reqId);
                        }
                    }
                });
            }

            @Override // X.C1E3T
            public final void LIZ(String reqId, final String result) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                Intrinsics.checkNotNullParameter(result, "result");
                if (this.LIZ.i.equals(result)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPartialResult: ");
                sb.append(result);
                ALogger.d("MultiLinkAsrEngine", StringBuilderCache.release(sb));
                this.LIZ.i = result;
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                final C2279281E3f c2279281E3f = this.LIZ;
                schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.1E3u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2279441E3v interfaceC2279441E3v = c2279281E3f.h;
                        if (interfaceC2279441E3v != null) {
                            interfaceC2279441E3v.LIZ(result);
                        }
                    }
                });
            }

            @Override // X.C1E3T
            public final void LIZIZ(String reqId, final String result) {
                Intrinsics.checkNotNullParameter(reqId, "reqId");
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCompleteResult: ");
                sb.append(result);
                ALogger.d("MultiLinkAsrEngine", StringBuilderCache.release(sb));
                this.LIZ.i = result;
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                final C2279281E3f c2279281E3f = this.LIZ;
                schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.1E3t
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2279441E3v interfaceC2279441E3v = c2279281E3f.h;
                        if (interfaceC2279441E3v != null) {
                            interfaceC2279441E3v.LIZJ(result);
                        }
                    }
                });
            }
        };
    }

    public final void LIZ(Message msg) {
        C1E3N c1e3n;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == 103) {
            C1E42 c1e42 = new C1E42();
            c1e42.LIZ = "radio_user_asr_audio";
            final C1E3N c1e3n2 = this.c;
            if (c1e3n2 != null) {
                String strLIZ = this.a.LIZ();
                if (strLIZ == null) {
                    strLIZ = "qhlmASv0ZqsxPE2o";
                }
                String strLIZIZ = this.a.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "Wkj5kLd-EPaB6ntGdeZ7Ljgu7ED_NKCj";
                }
                String strLIZJ = this.a.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "volc_input_common";
                }
                if (!c1e3n2.LJ) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        SpeechEngine speechEngine = c1e3n2.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start create ");
                        sb.append(c1e3n2.LIZ);
                        c1e3n2.LIZJ(StringBuilderCache.release(sb));
                        c1e3n2.LIZLLL.setContext(C442650HHg.LIZ());
                        speechEngine.createEngine();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("create ");
                        sb2.append(c1e3n2.LIZ);
                        sb2.append(" done");
                        c1e3n2.LIZJ(StringBuilderCache.release(sb2));
                        speechEngine.setOptionString("engine_name", "asr");
                        speechEngine.setOptionString("appid", strLIZ);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Bearer;");
                        sb3.append(strLIZIZ);
                        speechEngine.setOptionString("token", StringBuilderCache.release(sb3));
                        speechEngine.setOptionString("asr_address", "wss://speech.bytedance.com");
                        speechEngine.setOptionString("asr_uri", "/api/v2/asr");
                        speechEngine.setOptionString("asr_cluster", strLIZJ);
                        speechEngine.setOptionString("uid", C307660Buz.LIZJ());
                        String serverDeviceId = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId();
                        if (serverDeviceId != null) {
                            speechEngine.setOptionString("device_id", serverDeviceId);
                        }
                        speechEngine.setOptionBoolean("asr_auto_stop", false);
                        speechEngine.setOptionBoolean("asr_show_punctuation", true);
                        speechEngine.setOptionBoolean("asr_enable_itn", true);
                        File fileLIZ = C1E3Q.LIZ(null);
                        if (fileLIZ != null) {
                            speechEngine.setOptionString("log_level", "TRACE");
                            speechEngine.setOptionString("debug_path", fileLIZ.getPath());
                        }
                        File fileLIZ2 = C1E3Q.LIZ(c1e42.LIZ);
                        if (fileLIZ2 != null) {
                            speechEngine.setOptionInt("rec_file_type", 1);
                            speechEngine.setOptionString("rec_path", fileLIZ2.getPath());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(fileLIZ2);
                        }
                        speechEngine.setOptionString("recorder_data_source_type", "Stream");
                        speechEngine.setOptionBoolean("enable_resampler", true);
                        speechEngine.setOptionInt("custom_channel", 2);
                        speechEngine.setOptionInt("custom_sample_rate", 0);
                        speechEngine.setOptionInt("channel", 1);
                        speechEngine.setOptionInt("sample_rate", 16000);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("start init ");
                        sb4.append(c1e3n2.LIZ);
                        c1e3n2.LIZJ(StringBuilderCache.release(sb4));
                        int iInitEngine = c1e3n2.LIZLLL.initEngine();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("init engine cost ");
                        sb5.append(jCurrentTimeMillis2);
                        sb5.append(" ms. sampleRate=");
                        sb5.append(0);
                        c1e3n2.LIZJ(StringBuilderCache.release(sb5));
                        if (iInitEngine == 0) {
                            c1e3n2.LJ = true;
                            c1e3n2.LIZIZ.set(1);
                            c1e3n2.LIZLLL.setListener(new SpeechEngine.SpeechListener() { // from class: X.1E3R
                                @Override // com.bytedance.speech.speechengine.SpeechEngine.SpeechListener
                                public final void onSpeechMessage(int i2, byte[] data, int i3) {
                                    C1E3T c1e3t;
                                    C1E3N c1e3n3 = c1e3n2;
                                    Intrinsics.checkNotNull(data);
                                    c1e3n3.getClass();
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    switch (i2) {
                                        case 1001:
                                            String str = new String(data, Charsets.UTF_8);
                                            c1e3n3.LIZJ = str;
                                            c1e3n3.LIZIZ.set(3);
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append(c1e3n3.LIZ);
                                            sb6.append(" on engine start. req=");
                                            sb6.append(str);
                                            c1e3n3.LIZJ(StringBuilderCache.release(sb6));
                                            T t2 = c1e3n3.LJFF;
                                            if (t2 != 0) {
                                                t2.onStart(str);
                                            }
                                            c1e3n3.LIZJ("on engine start");
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("recorder_");
                                            sb7.append(c1e3n3.LIZJ);
                                            sb7.append(".aac");
                                            StringBuilderCache.release(sb7);
                                            break;
                                        case 1002:
                                            String str2 = new String(data, Charsets.UTF_8);
                                            c1e3n3.LIZIZ.set(1);
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append(c1e3n3.LIZ);
                                            sb8.append(" on engine stop. reqId=");
                                            sb8.append(str2);
                                            c1e3n3.LIZJ(StringBuilderCache.release(sb8));
                                            T t3 = c1e3n3.LJFF;
                                            if (t3 != 0) {
                                                t3.onStop(str2);
                                            }
                                            c1e3n3.LIZJ = null;
                                            c1e3n3.LIZJ("on engine stop");
                                            break;
                                        case 1003:
                                            try {
                                                C671420QFd c671420QFd = (C671420QFd) GsonHelper.get().fromJson(new String(data, Charsets.UTF_8), C671420QFd.class);
                                                if (c671420QFd != null) {
                                                    c1e3n3.LIZIZ.set(4);
                                                    StringBuilder sb9 = StringBuilderCache.get();
                                                    sb9.append(c1e3n3.LIZ);
                                                    sb9.append(" on engine error. ");
                                                    sb9.append(GsonProtectorUtils.toJson(GsonHelper.get(), c671420QFd));
                                                    c1e3n3.LIZLLL(StringBuilderCache.release(sb9));
                                                    T t4 = c1e3n3.LJFF;
                                                    if (t4 != 0) {
                                                        t4.LIZJ(c671420QFd);
                                                    }
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.rad.asr.bas69", "ger", "java/lang/Exception", ProfileManager.VERSION);
                                                SafetyGuard.ensureNotReachHere("AnchorAsr get engine error failed", null, e);
                                            }
                                            StringBuilder sb10 = StringBuilderCache.get();
                                            sb10.append("on engine error:");
                                            sb10.append(new String(data, Charsets.UTF_8));
                                            c1e3n3.LIZJ(StringBuilderCache.release(sb10));
                                            break;
                                        default:
                                            if (i2 != 1201) {
                                                if (i2 == 1204) {
                                                    Pair pairLJFF = C1E3N.LJFF(data);
                                                    if (pairLJFF != null) {
                                                        c1e3n3.LIZIZ.set(4);
                                                        C1E3T c1e3t2 = (C1E3T) c1e3n3.LJFF;
                                                        if (c1e3t2 != null) {
                                                            c1e3t2.LIZIZ((String) pairLJFF.getFirst(), (String) pairLJFF.getSecond());
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    switch (i2) {
                                                        case 1001:
                                                            c1e3n3.LIZJ("on engine start");
                                                            StringBuilder sb72 = StringBuilderCache.get();
                                                            sb72.append("recorder_");
                                                            sb72.append(c1e3n3.LIZJ);
                                                            sb72.append(".aac");
                                                            StringBuilderCache.release(sb72);
                                                            break;
                                                        case 1002:
                                                            c1e3n3.LIZJ("on engine stop");
                                                            break;
                                                        case 1003:
                                                            StringBuilder sb102 = StringBuilderCache.get();
                                                            sb102.append("on engine error:");
                                                            sb102.append(new String(data, Charsets.UTF_8));
                                                            c1e3n3.LIZJ(StringBuilderCache.release(sb102));
                                                            break;
                                                    }
                                                }
                                            } else {
                                                Pair pairLJFF2 = C1E3N.LJFF(data);
                                                if (pairLJFF2 != null && (c1e3t = (C1E3T) c1e3n3.LJFF) != null) {
                                                    c1e3t.LIZ((String) pairLJFF2.getFirst(), (String) pairLJFF2.getSecond());
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("init engine failed. code=");
                            sb6.append(iInitEngine);
                            c1e3n2.LIZLLL(StringBuilderCache.release(sb6));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.rad.asr.MultiLinkAsrEngine", "in", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("AnchorAsr create ");
                        sb7.append(c1e3n2.LIZ);
                        sb7.append(" error");
                        SafetyGuard.ensureNotReachHere(StringBuilderCache.release(sb7), null, e);
                    }
                }
            }
            C1E3N c1e3n3 = this.c;
            if (c1e3n3 != null && c1e3n3.LJ) {
                if (c1e3n3.LJ) {
                    c1e3n3.LIZLLL.sendDirective(2001, "");
                }
                c1e3n3.LIZIZ.set(2);
                int iSendDirective = c1e3n3.LIZLLL.sendDirective(1000, "");
                if (iSendDirective == 0) {
                    c1e3n3.LIZJ("start engine success");
                    c1e3n3.LIZIZ();
                    return;
                }
                c1e3n3.LIZIZ.set(1);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("start engine failed. code=");
                sb8.append(iSendDirective);
                c1e3n3.LIZLLL(StringBuilderCache.release(sb8));
                return;
            }
            return;
        }
        if (i == 105) {
            C1E3N c1e3n4 = this.c;
            if (c1e3n4 != null) {
                c1e3n4.LJI = false;
            }
            C1E3N c1e3n5 = this.c;
            if (c1e3n5 != null) {
                c1e3n5.LJ();
            }
            C1E3N c1e3n6 = this.c;
            if (c1e3n6 != null && c1e3n6.LJ) {
                c1e3n6.LIZLLL.sendDirective(2001, "");
                return;
            }
            return;
        }
        if (i == 24 && (c1e3n = this.c) != null) {
            c1e3n.LJ();
        }
    }
}
