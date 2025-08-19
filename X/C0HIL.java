package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HIL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HIL {
    public static JSONArray LIZ(String str, C455110HmE c455110HmE) {
        C455090HmC.LIZ("PreinstallFileMonitor", "getFileList()...path = " + str);
        JSONArray jSONArray = new JSONArray();
        try {
            File file = new File(str);
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    C455090HmC.LIZIZ("PreinstallFileMonitor", "listFiles() length > 0");
                    for (File file2 : fileArrListFiles) {
                        String name = file2.getName();
                        if (file2.isFile() && !TextUtils.isEmpty(name)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("file", name);
                            jSONArray.put(jSONObject);
                        }
                    }
                } else if (!file.canRead()) {
                    C455090HmC.LIZIZ("PreinstallFileMonitor", "no read permission");
                    Iterator<String> it = c455110HmE.LJ.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (new File(str + File.separator + next).exists()) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("file", next);
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.preinstallfile.PreinstallFileMonitor", "getFileList", "java/lang/Throwable", ProfileManager.VERSION);
            C455090HmC.LIZJ("PreinstallFileMonitor", "getFileList", th);
        }
        C455090HmC.LIZ("PreinstallFileMonitor", "fileList:" + jSONArray);
        return jSONArray;
    }
}
