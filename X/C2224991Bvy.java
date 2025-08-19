package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadZipEntryEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224991Bvy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ZipFile zipFile, String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            try {
                if (!zipEntryNextElement.isDirectory()) {
                    zipEntryNextElement.getName();
                    LIZIZ(zipFile, zipEntryNextElement, str, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com41", "reaalzent6", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CommandReadZipEntryHandler", e);
                if (0 != 0) {
                    jSONObject2.put((String) null, "readZipEntry:fail unzip entry fail");
                }
            }
        }
    }

    public static void LIZIZ(ZipFile zipFile, ZipEntry zipEntry, String str, JSONObject jSONObject) throws JSONException, IOException {
        String name = zipEntry.getName();
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "errMsgs");
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        Intrinsics.checkNotNullExpressionValue(inputStream, "zipFile.getInputStream(entry)");
        byte[] bytes = ByteStreamsKt.readBytes(inputStream);
        if (str != null) {
            jSONObject.put(name, C19819012Zl.LIZIZ(bytes, str));
        } else {
            jSONObject.put(name, bytes);
        }
        jSONObject2.put(name, "readZipEntry:ok");
    }

    public static void LIZJ(ZipFile zipFile, JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String str;
        if (jSONArray == null) {
            return;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject3 = (JSONObject) obj;
                String string = JSONObjectProtectorUtils.getString(jSONObject3, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                if (string == null) {
                    str = "";
                } else {
                    str = string;
                }
                Object objOpt = jSONObject3.opt("encoding");
                ZipEntry entry = zipFile.getEntry(str);
                if (entry != null && !entry.isDirectory()) {
                    LIZIZ(zipFile, entry, (String) objOpt, jSONObject);
                } else {
                    jSONObject2.put(str, "readZipEntry:fail unzip entry fail");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com41", "reaspe2zent6", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("CommandReadZipEntryHandler", e);
                if (0 != 0) {
                    jSONObject2.put((String) null, "readZipEntry:fail unzip entry fail");
                }
            }
        }
    }

    public static ReadZipEntryEntity.Result LIZLLL(String str, String str2, JSONArray jSONArray, boolean z) throws Throwable {
        ZipFile zipFile;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("errMsgs", jSONObject2);
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            zipFile = zipFile2;
            if (zipFile != null) {
            }
            throw th;
        }
        try {
            if (z) {
                LIZ(zipFile, str2, jSONObject, jSONObject2);
            } else {
                LIZJ(zipFile, jSONArray, jSONObject, jSONObject2);
            }
            try {
                zipFile.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.ba.fil.ha.com41", "reazent6", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("CommandReadZipEntryHandler", e2);
            }
            return new ReadZipEntryEntity.Result(ResultType.SUCCESS, jSONObject);
        } catch (Exception e3) {
            e = e3;
            zipFile2 = zipFile;
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com41", "reazent6", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandReadZipEntryHandler", e);
            ReadZipEntryEntity.Result result = new ReadZipEntryEntity.Result(ResultType.UNZIP_OPEN_FILE_FAIL);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                    return result;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.mi.me.m.ba.fil.ha.com41", "reazent6", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("CommandReadZipEntryHandler", e4);
                    return result;
                }
            }
            return result;
        } catch (Throwable th2) {
            th = th2;
            try {
                zipFile.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.mi.me.m.ba.fil.ha.com41", "reazent6", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("CommandReadZipEntryHandler", e5);
                throw th;
            }
        }
    }
}
