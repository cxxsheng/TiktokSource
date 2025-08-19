package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.FileUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0wCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775580wCH {
    public static C1775590wCI LIZ(int i, String str) throws IOException {
        File[] fileArrListFiles;
        File file = new File(str);
        JSONObject jSONObject = null;
        if (!file.exists() || file.isFile() || (fileArrListFiles = file.listFiles()) == null) {
            return null;
        }
        if (fileArrListFiles.length == 1) {
            try {
                FileUtil.unZipFolder(fileArrListFiles[0].getPath(), str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv107.liv157", "trloloclotim", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        HashMap<String, Bitmap> map = new HashMap<>();
        String string = "";
        boolean z = false;
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (file2.isDirectory()) {
                for (File file3 : file2.listFiles()) {
                    String name2 = file3.getName();
                    if (name2.contains(".png")) {
                        map.put(name2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file3.getAbsolutePath()));
                    }
                }
            } else if (name.contains(".json") && !z) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    bufferedReader.close();
                    fileInputStream.close();
                    string = sb.toString();
                    jSONObject = new JSONObject(sb.toString());
                    z = true;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.liv107.liv157", "trloloclotim", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        C1775590wCI c1775590wCI = new C1775590wCI();
        c1775590wCI.LIZ = i;
        c1775590wCI.LIZIZ = str;
        c1775590wCI.LIZJ = jSONObject;
        c1775590wCI.LIZLLL = string;
        c1775590wCI.LJ = map;
        return c1775590wCI;
    }
}
