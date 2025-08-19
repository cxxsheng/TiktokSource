package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02RL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02RL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                int length = fileArrListFiles.length;
                for (int i = 0; i < length; i++) {
                    if (fileArrListFiles[i].isDirectory()) {
                        File file2 = fileArrListFiles[i];
                        Intrinsics.checkNotNullExpressionValue(file2, "get(...)");
                        LIZ(file2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File[] fileArrListFiles = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).listFiles();
        if (fileArrListFiles != null) {
            int i = 0;
            for (File file : fileArrListFiles) {
                Intrinsics.checkNotNull(file);
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (new Regex("[a-zA-Z0-9]{8}-[a-zA-Z0-9]{4}-[a-zA-Z0-9]{4}-[a-zA-Z0-9]{4}-[a-zA-Z0-9]{12}").matches(name) && file.lastModified() < 1644249599000L) {
                    File[] fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: X.02RM
                        @Override // java.io.FileFilter
                        public final boolean accept(File file2) {
                            String name2;
                            if (file2 == null || (name2 = file2.getName()) == null) {
                                return false;
                            }
                            return StringsKt__StringsJVMKt.endsWith$default(name2, ".mp4", false, 2, null);
                        }
                    });
                    Intrinsics.checkNotNull(fileArrListFiles2);
                    if (fileArrListFiles2.length != 0) {
                        try {
                            LIZ(file);
                            i++;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.aw.sto1.cle8", "remfil3", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
            if (i > 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("clean_count", i);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.aw.sto1.cle8", "remfil3", "org/json/JSONException", ProfileManager.VERSION);
                }
                MonitorUtils.monitorEvent("xvideo_clean_status", jSONObject, null, null);
            }
        }
    }
}
