package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.skylightPreload.SkylightPreloadPredictResultStrategy;

/* renamed from: X.0ZhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910690ZhI extends InferResponse {
    public final SkylightPreloadPredictResultStrategy LJFF;

    public C910690ZhI() {
        this(false, null);
    }

    public C910690ZhI(boolean z, SkylightPreloadPredictResultStrategy skylightPreloadPredictResultStrategy) {
        super(z, false, 30);
        this.LJFF = skylightPreloadPredictResultStrategy;
    }
}
