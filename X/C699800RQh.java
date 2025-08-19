package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699800RQh {
    public static final boolean LIZ(RecordPresetResource recordPresetResource, Intent intent) {
        boolean z;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (recordPresetResource != null && recordPresetResource.containsEffect()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Effect effect = recordPresetResource.getEffect();
            if (effect != null && C0RQX.LJJIJIL(effect, "camera_back")) {
                ToolsLogUtil.e(C1339120kqJ.LIZIZ, "xmq-beauty", "intercept due to effect back");
                return true;
            }
        } else if (C0RRI.LIZ(intent) == 0) {
            ToolsLogUtil.e(C1339120kqJ.LIZIZ, "xmq-beauty", "intercept due to default camera back");
            return true;
        }
        return false;
    }
}
