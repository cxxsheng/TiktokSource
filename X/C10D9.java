package X;

import android.app.Activity;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.model.router.RelatedAnimationType;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10D9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10D9 extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "lvideo";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Uri.parse(data.getResult());
        String str = data.LJI;
        RelatedVideoEnterParams relatedVideoEnterParams = new RelatedVideoEnterParams(str, null, "long_video", "token", "", "", str, "related", null, "0", "token", 65, null, -1, null, null, null, new RelatedVideoExtraParams(RelatedAnimationType.SLIDE_RIGHT_LEFT, 0, null, ""), null, null);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            C1700180uEf.LIZ(currentActivity, relatedVideoEnterParams);
            return true;
        }
        return true;
    }
}
