package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1AZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185631AZa {
    public static volatile C2185631AZa LIZJ;
    public static boolean LIZLLL;
    public final File LIZ;
    public final Set<String> LIZIZ;

    public C2185631AZa(Context context) {
        if (!PlayerSettingCenter.getDisableUnnecessaryEvent()) {
            this.LIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "saved_events");
        }
        this.LIZIZ = new HashSet();
    }

    public static C2185631AZa LIZ(Context context) {
        if (LIZJ == null) {
            synchronized (C2185631AZa.class) {
                if (LIZJ == null) {
                    LIZJ = new C2185631AZa(context);
                }
            }
        }
        return LIZJ;
    }

    public final void LIZIZ(boolean z) {
        File file;
        if (!LIZLLL && (file = this.LIZ) != null) {
            LIZLLL = true;
            if (!file.exists()) {
                TTVideoEngineLog.w("EventSaver", "dir does not exist");
                return;
            }
            File[] fileArrListFiles = this.LIZ.listFiles();
            if (fileArrListFiles == null) {
                TTVideoEngineLog.i("EventSaver", "no file in directory");
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2 != null && !file2.isDirectory()) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(file2));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    sb.append(line);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.tt.ut.FileUtils", "reastr", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.tt.ut.FileUtils", "reastr", "java/lang/Throwable", ProfileManager.VERSION);
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        bufferedReader.close();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.ut.FileUtils", "reastr", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    try {
                        VideoEventManager.instance.addEvent(z, new JSONObject(sb.toString()));
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("saved event uploaded: ");
                            sb2.append(file2.getName());
                            TTVideoEngineLog.i("EventSaver", StringBuilderCache.release(sb2));
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.tt.log.eve2", "upfi", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        }
    }
}
