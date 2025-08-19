package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.JSONWriter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0ivM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265370ivM {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(\\d+)-(\\d+)\\.json");
    public static long LIZIZ;
    public static File LIZJ;
    public static File LIZLLL;

    public static File LIZIZ() {
        File fileLJFF;
        if (LIZJ == null && (fileLJFF = C1264990iuk.LJFF()) != null) {
            LIZJ = C1265480ivX.LIZIZ(fileLJFF, "plugin");
        }
        return LIZJ;
    }

    public static void LIZLLL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LIZIZ;
        if (j == 0 || jCurrentTimeMillis - j > 1000) {
            LIZIZ = jCurrentTimeMillis;
            HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0ivd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1266860ixl interfaceC1266860ixl;
                    Pattern pattern = C1265370ivM.LIZ;
                    if (C1266550ixG.LIZIZ && (interfaceC1266860ixl = C1266550ixG.LIZ) != null) {
                        try {
                            JSONArray jSONArrayLIZ = ((C459590HtS) interfaceC1266860ixl).LIZ();
                            if (jSONArrayLIZ != null && jSONArrayLIZ.length() != 0) {
                                try {
                                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(C1265370ivM.LIZJ(), false));
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("plugin_info", jSONArrayLIZ);
                                        jSONObject.put("mira_init", true);
                                        new JSONWriter(bufferedWriter).LIZJ(jSONObject);
                                        bufferedWriter.flush();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.cr.plu.plu5", "u", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    C1265480ivX.LIZ(bufferedWriter);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.cr.plu.plu5", "u", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.cr.mir.NpthMiraApi", "gplui", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }, 1000L);
        }
    }

    public static File LIZJ() {
        if (LIZLLL == null) {
            long jLIZIZ = C1264990iuk.LIZIZ();
            int iMyPid = Process.myPid();
            File fileLIZIZ = LIZIZ();
            if (fileLIZIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(jLIZIZ);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(iMyPid);
                sb.append(".json");
                LIZLLL = new File(fileLIZIZ, StringBuilderCache.release(sb));
            }
        }
        return LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265370ivM.LIZ():void");
    }

    public static void LJ(JSONObject jSONObject, File file) {
        String strLJFF;
        String name = file.getName();
        File fileLIZIZ = LIZIZ();
        if (fileLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append(".json");
            File file2 = new File(fileLIZIZ, StringBuilderCache.release(sb));
            if (file2.exists() && (strLJFF = C1265480ivX.LJFF(file2)) != null) {
                try {
                    C1265410ivQ.LIZLLL(jSONObject, new JSONObject(strLJFF));
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.plu.plu5", "pushTo", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZJ("pushTo", th);
                }
            }
        }
        C1265410ivQ.LJIIIZ(jSONObject, "mira_init", Boolean.FALSE);
    }
}
