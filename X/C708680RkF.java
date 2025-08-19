package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0RkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708680RkF {
    public static final String LIZ(RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(recordConfig, "<this>");
        return LIZJ(recordConfig.getActivityMobJsonContent());
    }

    public static final String LIZIZ(RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(recordConfig, "<this>");
        return LIZJ(recordConfig.getTrackingParams());
    }

    public static final String LIZJ(String str) {
        boolean z;
        JSONObject jSONObject;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.mo.pro124", "remenf", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        jSONObject.remove("enter_from");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
