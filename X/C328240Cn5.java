package X;

import android.os.Bundle;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.SchemaPackRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;

/* renamed from: X.0Cn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328240Cn5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Bundle bundle, PdpPackRequestParam pdpPackRequestParam) {
        Integer num;
        if (bundle == null) {
            return;
        }
        try {
            if (pdpPackRequestParam instanceof AnchorV3PromotionRequestParam) {
                num = 1;
            } else if (pdpPackRequestParam instanceof SchemaPackRequest) {
                num = 2;
            } else {
                return;
            }
            if (num != null) {
                bundle.putSerializable("pdp_request_param", new Pair(Integer.valueOf(num.intValue()), GsonHelper.get().toJson(pdpPackRequestParam)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.h.pdp8", "serepar", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
