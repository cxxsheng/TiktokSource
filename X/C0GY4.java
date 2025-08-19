package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.DetailPageAddAigcWarning;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GY4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GY4 {
    public static boolean LIZ(NewFaceStickerBean data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!((Boolean) DetailPageAddAigcWarning.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (!C0GY1.LJIIIIZZ(data) && (C0GY1.LJIIIIZZ(data) || !C699860RQn.LIZJ(data.sdkExtra, "time_consuming_generate_prop", false))) {
            String strLJII = C699860RQn.LJII(data.sdkExtra, "AIType");
            if (strLJII != null && strLJII.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String str = null;
            if ((!(!z) || strLJII == null) && ((strLJII = C699860RQn.LJII(data.extra, "aigc_type")) == null || strLJII.length() == 0)) {
                strLJII = null;
            }
            if (!Intrinsics.areEqual(strLJII, "aidance")) {
                String strLJII2 = C699860RQn.LJII(data.sdkExtra, "effect_support_output_resource");
                if (strLJII2 != null && strLJII2.length() != 0) {
                    str = strLJII2;
                }
                if (!Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                    return false;
                }
            }
        }
        return true;
    }
}
