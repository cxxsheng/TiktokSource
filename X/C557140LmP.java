package X;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0LmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557140LmP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject jSONObject, String str, Object obj) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.h.CJExtensionsHelper", "safpu", "java/lang/Exception", ProfileManager.VERSION);
                ToolsExtKt.LIZ("Try exception occur " + e.getMessage());
                Lazy lazy = CJHelper.LIZ;
                CJHelper.LIZJ().e("CJExtensionsHelper", "safePut, json exception " + e + ", " + Log.getStackTraceString(e));
            }
        }
    }
}
