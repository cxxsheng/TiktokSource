package X;

import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.utils.AudioFrame;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Owp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640040Owp implements InterfaceC639950Owg, ILiveStream.IAudioFrameAvailableListener {
    public InterfaceC640060Owr a;
    public final int b;
    public final int c;
    public boolean d;
    public long e;
    public final C640070Ows f = new C640070Ows();

    public C640040Owp(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioFrameAvailableListener
    public final void onAudioFrameAvailable(Buffer buffer, int i, int i2, int i3, long j) {
        long jCurrentTimeMillis;
        InterfaceC639960Owh interfaceC639960Owh;
        boolean z;
        C640070Ows c640070Ows = this.f;
        if (c640070Ows != null) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        InterfaceC640060Owr interfaceC640060Owr = this.a;
        if (this.d && interfaceC640060Owr != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 - this.e > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Input interact audio frame: sample_rate ");
                sb.append(i2);
                sb.append(", channel ");
                sb.append(i3);
                AVLog.ioi("InteractAudioClient", StringBuilderCache.release(sb));
                this.e = jCurrentTimeMillis2;
            }
            if (this.b == i3 && this.c == i2) {
                C640050Owq c640050Owq = (C640050Owq) interfaceC640060Owr;
                C641090OyW c641090OyW = c640050Owq.LIZLLL;
                if (c641090OyW.LJJJ && (interfaceC639960Owh = c641090OyW.LJIILLIIL) != null) {
                    if (!(buffer instanceof ByteBuffer)) {
                        c641090OyW.LJJJJI = "AudioClient non ByteBuffer";
                    } else {
                        int iLIZJ = ((C639940Owf) interfaceC639960Owh).LIZJ();
                        int iLIZIZ = ((C639940Owf) c640050Owq.LIZLLL.LJIILLIIL).LIZIZ();
                        if (i * 100 != iLIZJ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("AudioClient invalid frame length ");
                            sb2.append(i);
                            sb2.append(" VS ");
                            sb2.append(iLIZJ / 100);
                            c640050Owq.LIZLLL.LJJJJI = StringBuilderCache.release(sb2);
                        } else {
                            c640050Owq.LIZJ++;
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            if (jCurrentTimeMillis3 - c640050Owq.LIZIZ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                c640050Owq.LIZIZ = jCurrentTimeMillis3;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(" (repeat ");
                                sb3.append(c640050Owq.LIZJ);
                                sb3.append(" times)");
                                AVLog.debugTrace(buffer, Integer.valueOf(i), Long.valueOf(j), StringBuilderCache.release(sb3));
                                c640050Owq.LIZJ = 0;
                            }
                            final C640610Oxk c640610Oxk = c640050Owq.LIZLLL.LJII;
                            if (c640610Oxk.LJI > 0 && c640610Oxk.LJIIL) {
                                c640610Oxk.LJIIL = false;
                                final long jCurrentTimeMillis4 = System.currentTimeMillis();
                                final long jCurrentTimeMillis5 = System.currentTimeMillis() - c640610Oxk.LJI;
                                C640690Oxs.LJ(new Runnable() { // from class: X.0Oin
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis4, "rtc_first_local_audio");
                                        if (jSONObjectLIZ == null) {
                                            return;
                                        }
                                        try {
                                            jSONObjectLIZ.put("elapsed", jCurrentTimeMillis5);
                                            c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                                        } catch (JSONException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$6", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                                        }
                                    }
                                });
                            }
                            ByteBuffer byteBuffer = (ByteBuffer) buffer;
                            int i4 = iLIZIZ * i * 2;
                            try {
                                byte[] bArr = c640050Owq.LIZ;
                                if (bArr == null || bArr.length != i4) {
                                    c640050Owq.LIZ = new byte[i4];
                                }
                                byteBuffer.get(c640050Owq.LIZ, 0, i4);
                                AudioFrame audioFrame = new AudioFrame();
                                audioFrame.buffer = c640050Owq.LIZ;
                                audioFrame.samples = i;
                                int iPushExternalAudioFrame = c640050Owq.LIZLLL.LIZJ.pushExternalAudioFrame(audioFrame);
                                C640610Oxk c640610Oxk2 = c640050Owq.LIZLLL.LJII;
                                if (c640610Oxk2 != null) {
                                    if (iPushExternalAudioFrame == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    C640690Oxs.LJ(new RunnableC640160Ox1(c640610Oxk2, true, z));
                                }
                                if (iPushExternalAudioFrame < 0) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("RTC push audioFrame failed(");
                                    sb4.append(iPushExternalAudioFrame);
                                    sb4.append(")");
                                    c640050Owq.LIZLLL.LJJJJI = StringBuilderCache.release(sb4);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$53", "updateAudioFrame", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("RTC push audioFrame exception(");
                                sb5.append(e.getMessage());
                                sb5.append(")");
                                c640050Owq.LIZLLL.LJJJJI = StringBuilderCache.release(sb5);
                            }
                        }
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("AudioClient ignore needPublishFrame=");
                    sb6.append(c640050Owq.LIZLLL.LJJJ);
                    sb6.append(" mAudioClientFactory=");
                    Object obj = c640050Owq.LIZLLL.LJIILLIIL;
                    if (obj == null) {
                        obj = "null";
                    }
                    sb6.append(obj);
                    c640050Owq.LIZLLL.LJJJJI = StringBuilderCache.release(sb6);
                }
            } else {
                throw new AndroidRuntimeException("Interact client BUG!");
            }
        } else if (interfaceC640060Owr != null) {
            ((C640050Owq) interfaceC640060Owr).LIZLLL.LJJJJI = "AudioClient no start.";
        }
        if (c640070Ows != null) {
            c640070Ows.LIZ(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }
}
