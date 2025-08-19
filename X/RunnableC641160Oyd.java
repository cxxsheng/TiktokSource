package X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.statistic.RemoteUserStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC641160Oyd implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ C641090OyW b;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C641270Oyo c641270Oyo;
        int iLIZIZ;
        final Map<String, C640640Oxn> statisticResult;
        C641550OzG c641550OzG;
        short s;
        short s2;
        int totalPss;
        long j;
        ActivityManager activityManager;
        C640070Ows c640070Ows;
        C640070Ows c640070Ows2;
        long j2;
        double d;
        IAudioDeviceControl.IAudioTrack track;
        if (!this.a) {
            return;
        }
        AVLog.debugTrace(this);
        C641090OyW c641090OyW = this.b;
        C641220Oyj c641220Oyj = c641090OyW.LJIIIIZZ;
        LiveCore liveCoreLIZ = c641090OyW.LIZIZ.LIZIZ.LIZ();
        C641280Oyp c641280Oyp = c641220Oyj.LIZ;
        if (c641280Oyp != null) {
            c641270Oyo = new C641270Oyo();
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (c641280Oyp) {
                long j3 = c641280Oyp.LIZ;
                if (j3 > 0 && jCurrentTimeMillis > j3) {
                    j2 = jCurrentTimeMillis - j3;
                } else {
                    j2 = 0;
                }
                c641270Oyo.LIZ = (int) c641280Oyp.LIZJ;
                c641270Oyo.LIZIZ = (int) c641280Oyp.LIZLLL;
                c641270Oyo.LIZJ = (int) c641280Oyp.LJ;
                c641270Oyo.LIZLLL = (int) c641280Oyp.LJFF;
                c641270Oyo.LJ = c641280Oyp.LJI;
                c641270Oyo.LJFF = (int) c641280Oyp.LJIIIIZZ;
                c641270Oyo.LJI = (int) c641280Oyp.LJIIIZ;
                c641270Oyo.LJII = c641280Oyp.LJIIJ;
                c641270Oyo.LJIIIIZZ = c641280Oyp.LJIIJJI;
                c641270Oyo.LJIIIZ = c641280Oyp.LJIIL;
                if (j2 <= 0) {
                    d = 0.0d;
                } else {
                    d = (c641280Oyp.LJIILIIL * 1000.0d) / j2;
                }
                c641270Oyo.LJIIJ = (int) d;
                c641270Oyo.LJIJJ = c641280Oyp.LJIILJJIL;
                WeakReference<InterfaceC641770Ozc> weakReference = c641280Oyp.LJIILL;
                if (weakReference != null && weakReference.get() != null) {
                    c641270Oyo.LJIJJLI = c641280Oyp.LJIILL.get().LIZ();
                }
            }
            if (liveCoreLIZ != null) {
                LiveCore.Builder builder = liveCoreLIZ.getBuilder();
                if (builder != null) {
                    c641270Oyo.LJIJI = String.format("%dx%d-%dx%d", Integer.valueOf(builder.getVideoCaptureWidth()), Integer.valueOf(builder.getVideoCaptureHeight()), Integer.valueOf(builder.getCaptureAdaptedWidth()), Integer.valueOf(builder.getCaptureAdaptedHeight()));
                }
                AudioDeviceModule adm = liveCoreLIZ.getADM();
                if (adm != null) {
                    int option = (int) adm.getOption(1);
                    int option2 = (int) adm.getOption(2);
                    int option3 = (int) adm.getOption(3);
                    int option4 = (int) adm.getOption(8);
                    int option5 = (int) adm.getOption(9);
                    IAudioDeviceControl audioDeviceControl = liveCoreLIZ.getAudioDeviceControl();
                    if (audioDeviceControl != null && (track = audioDeviceControl.getTrack(InterfaceC630700Ohl.LIZ)) != null) {
                        option5 = (int) track.getOption(1);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(option);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(option2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(option3);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(0);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(option5);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(option4);
                    c641270Oyo.LJIJ = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("");
                    sb2.append(option);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(option2);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(option3);
                    sb2.append(",-");
                    c641270Oyo.LJIIL = StringBuilderCache.release(sb2);
                    adm.isEnableBuiltInAEC();
                    adm.isHeadSet();
                    c641270Oyo.LJIILIIL = adm.getReportJsonStats();
                }
                IVideoCapturerControl videoCapturerControl = liveCoreLIZ.getVideoCapturerControl();
                if (videoCapturerControl != null) {
                    c641270Oyo.LJIILL = videoCapturerControl.getInCaptureRealFps();
                    JSONObject realCameraStatus = videoCapturerControl.getRealCameraStatus();
                    if (realCameraStatus != null) {
                        c641270Oyo.LJIILJJIL = new JSONObject();
                        try {
                            synchronized (realCameraStatus) {
                                if (!realCameraStatus.isNull("mipmap")) {
                                    c641270Oyo.LJIILJJIL.put("mipmap", realCameraStatus.get("mipmap"));
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.LocalUserStatistics", "getStatisticResult", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
            synchronized (c641280Oyp) {
                c641280Oyp.LIZ = jCurrentTimeMillis;
                c641280Oyp.LIZIZ = 0;
                c641280Oyp.LIZJ = 0.0f;
                c641280Oyp.LIZLLL = 0.0f;
                c641280Oyp.LJ = 0.0f;
                c641280Oyp.LJFF = 0.0f;
                c641280Oyp.LJI = 0;
                c641280Oyp.LJII = 0;
                c641280Oyp.LJIIIIZZ = 0.0f;
                c641280Oyp.LJIIIZ = 0.0f;
                c641280Oyp.LJIIJ = 0;
                c641280Oyp.LJIIJJI = 0;
                c641280Oyp.LJIIL = 0;
                c641280Oyp.LJIILIIL = 0;
            }
        } else {
            c641270Oyo = null;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.b.LJJJJ);
        sb3.append("|");
        sb3.append(this.b.LJJJJI);
        c641270Oyo.LJIIZILJ = StringBuilderCache.release(sb3);
        C641090OyW c641090OyW2 = this.b;
        c641090OyW2.LJJJJ = "";
        c641090OyW2.LJJJJI = "";
        if (c641090OyW2.LJJJ) {
            C640090Owu c640090Owu = c641090OyW2.LJIJI;
            int i = 9999;
            if (c640090Owu != null && (c640070Ows2 = c640090Owu.j) != null) {
                iLIZIZ = (int) (c640070Ows2.LIZIZ() + 0.5d);
                c641270Oyo.LJIIJ = c640070Ows2.LIZJ();
                if (iLIZIZ > 9999) {
                    iLIZIZ = 9999;
                }
            } else {
                iLIZIZ = 0;
            }
            C640040Owp c640040Owp = this.b.LJJ;
            if (c640040Owp != null && (c640070Ows = c640040Owp.f) != null) {
                int iLIZIZ2 = (int) (c640070Ows.LIZIZ() + 0.5d);
                c641270Oyo.LJIIJJI = c640070Ows.LIZJ();
                if (iLIZIZ2 <= 9999) {
                    i = iLIZIZ2;
                }
            } else {
                i = 0;
            }
            c641270Oyo.LJIILLIIL = (iLIZIZ * 10000) + i;
            C641090OyW c641090OyW3 = this.b;
            final C640610Oxk c640610Oxk = c641090OyW3.LJII;
            RemoteUserStatistics remoteUserStatistics = c641090OyW3.LJIIIIZZ.LIZIZ;
            if (remoteUserStatistics != null) {
                statisticResult = remoteUserStatistics.getStatisticResult();
            } else {
                statisticResult = null;
            }
            C641430Oz4 c641430Oz4 = this.b.LJIIIIZZ.LIZJ;
            if (c641430Oz4 != null) {
                long jLIZJ = C440090H7k.LIZJ();
                long jLIZLLL = C440090H7k.LIZLLL();
                long jLIZIZ = C440090H7k.LIZIZ(Process.myPid());
                float f = jLIZJ - c641430Oz4.LIZIZ;
                float f2 = jLIZLLL - c641430Oz4.LIZJ;
                float f3 = jLIZIZ - c641430Oz4.LIZLLL;
                if (f > 0.0f) {
                    if (f3 > 0.0f) {
                        c641430Oz4.LJ = (short) Math.round((f3 / f) * 100.0f);
                    }
                    if (f2 > 0.0f) {
                        c641430Oz4.LJFF = (short) Math.round((f2 / f) * 100.0f);
                    }
                }
                c641550OzG = new C641550OzG();
                boolean z = c641430Oz4.LJI;
                if (z) {
                    s = c641430Oz4.LJ;
                } else {
                    s = -1;
                }
                c641550OzG.LIZ = s;
                if (z) {
                    s2 = c641430Oz4.LJFF;
                } else {
                    s2 = -1;
                }
                c641550OzG.LIZIZ = s2;
                Context context = c641430Oz4.LIZ;
                if (context != null) {
                    int iMyPid = Process.myPid();
                    try {
                        activityManager = (ActivityManager) context.getSystemService("activity");
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.liv6.sta4.mon12", "getPidMemorySize", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (activityManager != null) {
                        totalPss = activityManager.getProcessMemoryInfo(new int[]{iMyPid})[0].getTotalPss();
                    } else {
                        totalPss = -1;
                    }
                    c641550OzG.LIZJ = totalPss;
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ActivityManager activityManager2 = (ActivityManager) context.getSystemService("activity");
                    if (activityManager2 != null) {
                        activityManager2.getMemoryInfo(memoryInfo);
                        j = memoryInfo.availMem / 1024;
                    } else {
                        j = -1;
                    }
                    c641550OzG.LIZLLL = j;
                }
                c641430Oz4.LIZIZ = jLIZJ;
                c641430Oz4.LIZJ = jLIZLLL;
                c641430Oz4.LIZLLL = jLIZIZ;
            } else {
                c641550OzG = null;
            }
            c640610Oxk.getClass();
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            final C641270Oyo c641270Oyo2 = c641270Oyo;
            final C641550OzG c641550OzG2 = c641550OzG;
            C640690Oxs.LJ(new Runnable() { // from class: X.0Oye
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str;
                    JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis2, "rtc_push_stream");
                    if (jSONObjectLIZ == null) {
                        return;
                    }
                    try {
                        C641270Oyo c641270Oyo3 = c641270Oyo2;
                        if (c641270Oyo3 != null) {
                            jSONObjectLIZ.put("send_audio_bitrate", c641270Oyo3.LIZ).put("receive_audio_bitrate", c641270Oyo2.LIZIZ).put("send_video_bitrate", c641270Oyo2.LIZJ).put("receive_video_bitrate", c641270Oyo2.LIZLLL).put("user_count", c641270Oyo2.LJ).put("real_video_framerate", c641270Oyo2.LJFF).put("send_vencode_fps", c641270Oyo2.LJI).put("send_encode_fps", c641270Oyo2.LJI).put("rtc_tx_quality", c641270Oyo2.LJII).put("linker_session_id", c640610Oxk.LIZIZ.LJJJJZ).put("preview_fps", c641270Oyo2.LJIIJ).put("asource_fps", c641270Oyo2.LJIIJJI).put("width", c641270Oyo2.LJIIIIZZ).put("height", c641270Oyo2.LJIIIZ).put("rms", c641270Oyo2.LJIJ).put("audio_metrics_info", c641270Oyo2.LJIJJLI);
                        }
                        C640610Oxk c640610Oxk2 = c640610Oxk;
                        Map map = statisticResult;
                        c640610Oxk2.getClass();
                        jSONObjectLIZ.put("remote_user_info", C640610Oxk.LIZLLL(map));
                        C641550OzG c641550OzG3 = c641550OzG2;
                        if (c641550OzG3 != null) {
                            jSONObjectLIZ.put("rtc_app_cpu", (int) c641550OzG3.LIZ).put("rtc_sys_cpu", (int) c641550OzG2.LIZIZ).put("rtc_app_memory", (int) c641550OzG2.LIZJ).put("rtc_sys_memory", (int) c641550OzG2.LIZLLL);
                        }
                        if (c641270Oyo2 != null) {
                            JSONObject jSONObjectLJ = c640610Oxk.LJ();
                            jSONObjectLJ.put("local_mic_db", c641270Oyo2.LJIIL);
                            jSONObjectLJ.put("adm_status", c641270Oyo2.LJIILIIL);
                            jSONObjectLJ.put("in_cap_fps", (int) c641270Oyo2.LJIILL);
                            jSONObjectLJ.put("rtc_push_frame_elapse", c641270Oyo2.LJIILLIIL);
                            jSONObjectLJ.put("rtc_last_message", c641270Oyo2.LJIIZILJ);
                            jSONObjectLJ.put("resolution_map", c641270Oyo2.LJIJI);
                            JSONObject jSONObject = c641270Oyo2.LJIILJJIL;
                            if (jSONObject != null && jSONObject.length() > 0) {
                                jSONObjectLJ.put("camera", c641270Oyo2.LJIILJJIL);
                            }
                            long j4 = c641270Oyo2.LJIJJ;
                            if (j4 > 0) {
                                jSONObjectLJ.put("rtc_update_video_frame", j4);
                            }
                            jSONObjectLIZ.put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
                        }
                        C641020OyP c641020OyP = c640610Oxk.LIZIZ;
                        if (c641020OyP != null) {
                            int i2 = C640630Oxm.LIZLLL[c641020OyP.LIZ().LJFF.ordinal()];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    str = "bytevc1";
                                } else {
                                    str = "";
                                }
                            } else {
                                str = "h264";
                            }
                            jSONObjectLIZ.put("video_codec", str);
                            jSONObjectLIZ.put("rtc_deliver_type", c641020OyP.LJJLIIIJJI);
                        }
                        c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.liv6.sta4.InteractLogService$25", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        AVLog.ioe("live_client_monitor_log", String.valueOf(e3));
                    }
                }
            });
        }
        if (this.a && C640690Oxs.LIZIZ() != null) {
            C640690Oxs.LIZLLL(this.b.LJIIJJI.LJJIIZI * 1000, this);
        }
    }

    public RunnableC641160Oyd(C641090OyW c641090OyW) {
        this.b = c641090OyW;
    }
}
