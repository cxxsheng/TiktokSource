package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03QE, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03QE {
    public static final String LIZ(JSONObject jSONObject) {
        String strOptString;
        String strOptString2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("enter_from");
            strOptString2 = jSONObject.optString("homepage_hot_scene");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "homepage_hot") && Intrinsics.areEqual(strOptString2, UGCMonitor.TYPE_VIDEO)) {
            return "homepage_video_hotsoon";
        }
        return strOptString;
    }

    public static final boolean LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        boolean zAreEqual = Intrinsics.areEqual(enterFrom, "homepage_square");
        boolean zAreEqual2 = Intrinsics.areEqual(enterFrom, "homepage_hangout");
        boolean zAreEqual3 = Intrinsics.areEqual(enterFrom, "homepage_video_hotsoon");
        if (!zAreEqual && !zAreEqual2 && !zAreEqual3) {
            return false;
        }
        return true;
    }
}
