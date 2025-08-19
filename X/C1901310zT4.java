package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0zT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901310zT4 {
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
                try {
                    if (z) {
                        fileInputStream = context.getAssets().open(str);
                    } else {
                        fileInputStream = new FileInputStream(str);
                    }
                    inputStream = fileInputStream;
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    inputStream.close();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.we.uti.mon6", "realocfi", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionUtil.handleException(e);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                        throw th;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.mon1.we.uti.mon6", "realocfi", "java/lang/Exception", ProfileManager.VERSION);
                        ExceptionUtil.handleException(e2);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.mon1.we.uti.mon6", "realocfi", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e3);
            if (inputStream != null) {
                inputStream.close();
            }
        }
        return byteArrayOutputStream.toString();
    }

    public static String LIZ(Context context, String str, String str2, boolean z) {
        if (TextUtils.isEmpty(LIZ)) {
            if (TextUtils.isEmpty(str)) {
                LIZ = LIZIZ(context, "webview_monitor_js_file_v2/slardar_sdk.js", true);
            } else {
                LIZ = LIZIZ(context, str, false);
            }
        }
        if (TextUtils.isEmpty(LIZIZ)) {
            LIZIZ = LIZIZ(context, "webview_monitor_js_file_v2/slardar_bridge.js", true);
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
