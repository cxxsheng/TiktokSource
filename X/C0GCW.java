package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GCW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GCW {
    public static final boolean LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        MultiSegmentPropExtra multiSegmentPropExtraLIZ = LIZ(effect);
        if (multiSegmentPropExtraLIZ != null) {
            return multiSegmentPropExtraLIZ.checkValid();
        }
        return false;
    }

    public static final MultiSegmentPropExtra LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            if (TextUtils.isEmpty(effect.getSdkExtra()) || TextUtils.equals(effect.getSdkExtra(), "{}")) {
                return null;
            }
            String strOptString = new JSONObject(effect.getSdkExtra()).optString("multi_segments");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            return (MultiSegmentPropExtra) new Gson().fromJson(strOptString, MultiSegmentPropExtra.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.mul136", "gmulsegpro4", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
