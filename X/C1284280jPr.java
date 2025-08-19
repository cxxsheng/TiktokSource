package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.foundation.safety.ApmInternalException;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.apm6.util.UrlUtils;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0jPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284280jPr {
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static boolean LIZIZ = true;
    public static String LIZJ;

    public static C1284290jPs LIZ(String str, byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        HashMap map = new HashMap();
        if (bArr.length > 128) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bArr);
                        IOUtils.closeQuietly(gZIPOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        map.put("Content-Encoding", "gzip");
                        bArr = byteArray;
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.closeQuietly(gZIPOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream = null;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.fou.safety.CustomExceptionHelper", "cre", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        return new C1284290jPs(UrlUtils.addParamsToURL(str, ApmContext.LJFF()), map, bArr);
    }

    public static void LIZJ(String str, byte[] bArr) {
        if (!NetworkUtils.isNetworkAvailable(C1284350jPy.LIZIZ)) {
            if (C1284350jPy.LIZ()) {
                C1284320jPv.LIZ("APM-CustomException", "network unreachable");
                return;
            }
            return;
        }
        if (bArr != null && bArr.length != 0) {
            try {
                C1284290jPs c1284290jPsLIZ = LIZ(str, bArr);
                if (C1284350jPy.LIZ()) {
                    C1284320jPv.LIZ("APM-CustomException", "http request:url:" + c1284290jPsLIZ.LIZ + " headers:" + c1284290jPsLIZ.LIZIZ);
                }
                ApmContext.doPost(c1284290jPsLIZ.LIZ, c1284290jPsLIZ.LIZIZ, c1284290jPsLIZ.LIZJ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.fou.safety.CustomExceptionHelper", "senl", "java/lang/Throwable", ProfileManager.VERSION);
                if (C1284350jPy.LIZ()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public static void LIZIZ(final String str, final String str2, final Throwable th) {
        if (C1285410jRg.LIZ && C1285410jRg.LIZJ != null) {
            ALog.e(str, str2);
        }
        if (LIZIZ) {
            AtomicInteger atomicInteger = LIZ;
            if (atomicInteger.get() < 3) {
                atomicInteger.incrementAndGet();
                C1267510iyo.LIZ(AsyncTaskManagerType.IO).LJ(new AbstractRunnableC1267520iyp() { // from class: X.0jPo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3 = str;
                        String str4 = str2;
                        ApmInternalException apmInternalException = new ApmInternalException(O.C("tag=", str3, " message=", str4), th);
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                            jSONObject.put("timestamp", System.currentTimeMillis());
                            StringWriter stringWriter = new StringWriter();
                            PrintWriter printWriter = new PrintWriter(stringWriter);
                            apmInternalException.printStackTrace(printWriter);
                            Throwable cause = apmInternalException.getCause();
                            if (cause != null) {
                                cause.printStackTrace(printWriter);
                                Throwable cause2 = cause.getCause();
                                if (cause2 != null) {
                                    cause2.printStackTrace(printWriter);
                                }
                            }
                            String string = stringWriter.toString();
                            printWriter.close();
                            jSONObject.put("stack", string);
                            jSONObject.put("exception_type", 1);
                            new StringBuilder();
                            jSONObject.put("message", O.C(str3, "_", str4));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("apm_sdk", "apm6_error");
                            jSONObject2.put("host_aid", String.valueOf(ApmContext.getAid()));
                            jSONObject.put("filters", jSONObject2);
                            JSONObject jSONObject3 = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(jSONObject);
                            jSONObject3.put("data", jSONArray);
                            JSONObject jSONObject4 = new JSONObject();
                            C1267400iyd.LIZ(jSONObject4, ApmContext.LJ());
                            if (ApmContext.LIZJ != null) {
                                C1267400iyd.LIZ(jSONObject4, null);
                            }
                            jSONObject4.put("os", "Android");
                            jSONObject4.put("aid", 2085);
                            jSONObject4.put("device_id", ApmContext.getDeviceId());
                            jSONObject4.put("channel", ApmContext.getChannel());
                            jSONObject4.put("version_code", ApmContext.LJII());
                            jSONObject4.put("update_version_code", ApmContext.getUpdateVersionCode());
                            jSONObject4.put("device_id", ApmContext.getDeviceId());
                            jSONObject4.put("uid", ApmContext.LJI());
                            jSONObject4.put("process_name", ApmContext.getCurrentProcessName());
                            jSONObject3.put("header", jSONObject4);
                            C1284280jPr.LIZJ(C1284280jPr.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3).getBytes());
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.apm6.fou.safety.CustomExceptionHelper", "rexc", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
