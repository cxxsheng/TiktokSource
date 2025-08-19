package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0SFF, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFF {
    public static final boolean LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            String extra = effect.getExtra();
            if (extra != null) {
                if (new JSONObject(extra).optBoolean("is_voice_conversion")) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aud1.edi14", "isvoicon43", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final String LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            String extra = effect.getExtra();
            if (extra != null) {
                String strOptString = new JSONObject(extra).optString("speakerID");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return strOptString;
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aud1.edi14", "spe4id", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
