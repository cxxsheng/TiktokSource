package X;

import android.view.MotionEvent;
import com.bytedance.caijing.sdk.infra.base.api.ohr.OHRService;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217310hfq implements OHRService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.ohr.OHRService
    public final long getSmartOHRExperimentMinInterval() {
        return C200060139j.LIZJ;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ohr.OHRService
    public final void feedMotionEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        SmartOHRService smartOHRService = C1212510hY6.LIZ;
        C1212510hY6.LIZIZ.feedMotionEvent(ev);
    }
}
