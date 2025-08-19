package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.liveHeadPreload.LiveHeadPreloadPredictResultStrategy;

/* renamed from: X.0Zgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910390Zgo extends InferResponse {
    public final LiveHeadPreloadPredictResultStrategy LJFF;

    public C910390Zgo() {
        this(false, null);
    }

    public C910390Zgo(boolean z, LiveHeadPreloadPredictResultStrategy liveHeadPreloadPredictResultStrategy) {
        super(z, false, 30);
        this.LJFF = liveHeadPreloadPredictResultStrategy;
    }
}
