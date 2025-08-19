package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONException;

/* renamed from: X.0ivu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265710ivu {
    public static void LIZIZ(Context context, File file, String str) throws JSONException {
        Header headerCreateHeader = Header.createHeader(context);
        Header.addRuntimeHeader(headerCreateHeader);
        Header.addOtherHeader(headerCreateHeader);
        C1265720ivv.LIZ().getClass();
        headerCreateHeader.expandHeader(C1265610ivk.LIZ());
        headerCreateHeader.setDeviceId(C1265720ivv.LIZJ().LIZ());
        C1265720ivv.LIZ().getClass();
        headerCreateHeader.setUserId(C1265610ivk.LIZIZ());
        CrashBody crashBody = new CrashBody();
        crashBody.setHeader(headerCreateHeader);
        crashBody.put("data", str);
        crashBody.put("is_native_crash", 1);
        String name = file.getName();
        try {
            String[] strArrSplit = name.substring(24, name.lastIndexOf(".log")).split("_");
            crashBody.put("crash_time", strArrSplit[0]);
            crashBody.put("pid", strArrSplit[1]);
            crashBody.put("tid", strArrSplit[2]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sys4", "acratipidtid", "java/lang/Exception", ProfileManager.VERSION);
        }
        CrashUploader.uploadNativeCrashLog(C1265720ivv.LIZ.getNativeCrashUploadUrl(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(crashBody.getJson()), file, null).getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1260060imn r17, java.lang.String r18, android.content.Context r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265710ivu.LIZ(X.0imn, java.lang.String, android.content.Context):void");
    }
}
