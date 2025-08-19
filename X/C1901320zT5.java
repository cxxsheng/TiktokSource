package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0zT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901320zT5 {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static String LIZJ = "";

    public static String LIZIZ(Context context, String str, boolean z) throws IOException {
        InputStream fileInputStream;
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream inputStream = null;
        try {
            try {
                if (z) {
                    fileInputStream = context.getAssets().open(str);
                } else {
                    fileInputStream = new FileInputStream(str);
                }
                inputStream = fileInputStream;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon.we.uti.mon6", "realocfi", "java/lang/Exception", ProfileManager.VERSION);
                C2337581GVl.LIZ();
                if (inputStream != null) {
                    break;
                }
            }
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                try {
                    break;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.mon.we.uti.mon6", "realocfi", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
            inputStream.close();
            return byteArrayOutputStream.toString();
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.mon.we.uti.mon6", "realocfi", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                    throw th;
                }
            }
            throw th;
        }
    }

    public static String LIZ(Context context, String str, String str2, boolean z) {
        if (TextUtils.isEmpty(LIZ)) {
            if (TextUtils.isEmpty(str)) {
                LIZ = LIZIZ(context, "webview_monitor_js_file/slardar_sdk.js", true);
            } else {
                LIZ = LIZIZ(context, str, false);
            }
        }
        if (TextUtils.isEmpty(LIZIZ)) {
            LIZIZ = LIZIZ(context, "webview_monitor_js_file/slardar_bridge.js", true);
        }
        LIZJ = str2;
        if (str2 == null) {
            str2 = "";
        }
        LIZJ = str2;
        if (!z) {
            LIZ = "";
            LIZJ = "";
            LIZIZ = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" javascript:( ");
        sb.append(" function(){ ");
        sb.append(LIZ);
        sb.append(LIZIZ);
        sb.append(LIZJ);
        sb.append(" } ");
        sb.append(" )() ");
        return StringBuilderCache.release(sb);
    }
}
