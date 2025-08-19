package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I8N, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8N {
    public static List<String> LIZIZ(String str) throws IOException {
        byte[] allBytes;
        String strEncodeToString;
        int i = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            allBytes = Files.readAllBytes(Paths.get(str, new String[0]));
        } else {
            allBytes = null;
        }
        ArrayList arrayList = new ArrayList();
        int length = allBytes.length;
        int i2 = 0;
        while (i2 < length) {
            int i3 = 262144 + i2;
            arrayList.add(Arrays.copyOfRange(allBytes, i2, Math.min(length, i3)));
            i2 = i3;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chunk_");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
            try {
                zipOutputStream.putNextEntry(new ZipEntry(strRelease));
                zipOutputStream.write(bArr);
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (Build.VERSION.SDK_INT >= 26) {
                    strEncodeToString = Base64.getEncoder().encodeToString(byteArray);
                } else {
                    strEncodeToString = null;
                }
                arrayList2.add(strEncodeToString);
                i++;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.ChunkEncoder", "compressWithZip", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    zipOutputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ut.ChunkEncoder", "compressWithZip", "java/lang/Throwable", ProfileManager.VERSION);
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        return arrayList2;
    }

    public static void LIZ(int i, int i2, long j, String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put("currentTimeMs", j);
        jSONObject.put("batchIndex", i);
        jSONObject.put("batchSize", i2);
        jSONObject.put("settingsInfo", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cprf_jarvis_read_settings", jSONObject, "com.ss.android.ugc.aweme.utils.ChunkEncoder", "com.ss.android.ugc.aweme.utils.ChunkEncoder", "deliverChunk", "(Lorg/json/JSONObject;JIILjava/lang/String;)V", ProfileManager.VERSION);
    }
}
