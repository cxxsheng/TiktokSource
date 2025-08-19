package X;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C626420Oar implements AVLog.ILogFilterInternal {
    public WeakReference<LiveStreamLogService> LIZ;

    public C626420Oar(LiveStreamLogService liveStreamLogService) {
        this.LIZ = new WeakReference<>(liveStreamLogService);
    }

    @Override // com.ss.avframework.utils.AVLog.ILogFilterInternal
    public final void print(String str, String str2, String str3) {
        LiveStreamLogService liveStreamLogService = this.LIZ.get();
        if (liveStreamLogService != null) {
            liveStreamLogService.a.post(new RunnableC625720OZj(liveStreamLogService, System.currentTimeMillis(), str, str3, str2));
        }
    }

    @Override // com.ss.avframework.utils.AVLog.ILogFilter
    public final void print(final int i, final String str, String str2, Throwable th) {
        final String strRelease = str2;
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(" Cause:");
            sb.append(Log.getStackTraceString(th));
            strRelease = StringBuilderCache.release(sb);
        }
        final LiveStreamLogService liveStreamLogService = this.LIZ.get();
        if (liveStreamLogService != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            liveStreamLogService.a.post(new Runnable() { // from class: X.0Oat
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectLIZJ = liveStreamLogService.LIZJ(jCurrentTimeMillis);
                    if (jSONObjectLIZJ != null) {
                        try {
                            jSONObjectLIZJ.put("api", str);
                            jSONObjectLIZJ.put("tag", str);
                            jSONObjectLIZJ.put("level", i);
                            jSONObjectLIZJ.put("event_key", "live_sdk_log").put("message", strRelease);
                            ILogUploader iLogUploader = liveStreamLogService.h;
                            if (iLogUploader != null) {
                                iLogUploader.uploadLog(jSONObjectLIZJ);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.LiveStreamLogService$4", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.utils.AVLog.ILogFilter
    public final void printJson(final int i, final String str, final String str2, String str3, Throwable th) {
        final String strRelease = str3;
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(" Cause:");
            sb.append(Log.getStackTraceString(th));
            strRelease = StringBuilderCache.release(sb);
        }
        final LiveStreamLogService liveStreamLogService = this.LIZ.get();
        if (liveStreamLogService != null) {
            final long jNanoTime = TimeUtils.nanoTime() / 1000000;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            liveStreamLogService.a.post(new Runnable() { // from class: X.0Oaq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (!TextUtils.isEmpty(strRelease)) {
                            try {
                                jSONObject = new JSONObject(strRelease);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.ieslivestreamsdk.log.LiveStreamLogService$6", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        liveStreamLogService.LIZLLL(jSONObject, jCurrentTimeMillis);
                        jSONObject.put("event_key", str2);
                        jSONObject.put("clockMs", jNanoTime);
                        jSONObject.put("level", i);
                        jSONObject.put("tag", str);
                        ILogUploader iLogUploader = liveStreamLogService.h;
                        if (iLogUploader != null) {
                            iLogUploader.uploadLog(jSONObject);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.LiveStreamLogService$6", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.utils.AVLog.ILogFilter
    public final void print(final int i, final String str, final String str2, String str3, Throwable th) {
        final String strRelease = str3;
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(" Cause:");
            sb.append(Log.getStackTraceString(th));
            strRelease = StringBuilderCache.release(sb);
        }
        final LiveStreamLogService liveStreamLogService = this.LIZ.get();
        if (liveStreamLogService != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            liveStreamLogService.a.post(new Runnable() { // from class: X.0Oas
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectLIZJ = liveStreamLogService.LIZJ(jCurrentTimeMillis);
                    if (jSONObjectLIZJ != null) {
                        try {
                            jSONObjectLIZJ.put("api", str);
                            jSONObjectLIZJ.put("tag", str);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("level", i);
                            jSONObject.put("tag", str);
                            jSONObject.put("msg", strRelease);
                            jSONObjectLIZJ.put("event_key", str2).put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            ILogUploader iLogUploader = liveStreamLogService.h;
                            if (iLogUploader != null) {
                                iLogUploader.uploadLog(jSONObjectLIZJ);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.LiveStreamLogService$5", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                }
            });
        }
    }
}
