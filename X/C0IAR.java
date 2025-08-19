package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.NetUtil;
import org.json.JSONObject;

/* renamed from: X.0IAR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAR {
    public static JSONObject LIZ(Context context, String str, byte[] bArr, boolean z) throws Throwable {
        String strDoPost;
        String strRelease;
        try {
            try {
                if (str.indexOf(63) < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("?");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append("&");
                    strRelease = StringBuilderCache.release(sb2);
                }
                strDoPost = NetUtil.sendEncryptLog(null, strRelease, bArr, context, false, null, null, null, z, false);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.n.DTraitNetWorkApi", "dore", "java/lang/RuntimeException", ProfileManager.VERSION);
                strDoPost = NetUtil.doPost(str, bArr, true, "application/json; charset=utf-8", true, null, z, false);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.n.DTraitNetWorkApi", "dore", "java/lang/Exception", ProfileManager.VERSION);
            strDoPost = "";
        }
        try {
            return new JSONObject(strDoPost);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.dev4.dtrait.n.DTraitNetWorkApi", "dore", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
