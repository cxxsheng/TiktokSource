package X;

import android.text.TextUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335530Cyq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, JSONObject meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    meta.put("entrance_info", str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ut.met26", "puenti", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e, "MetaUtil");
            }
        }
    }
}
