package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.04HV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04HV {
    public static boolean LIZ(String str) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        ALogger.i("ToolbarPreload", str2);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String strOptString = new JSONObject(str).optString("show_cart");
            if (!Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                if (!Intrinsics.areEqual(strOptString, "true")) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.dy.pla106", "iscom7ro", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
