package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.previewWormholePredict.PreviewWormholePredictResultStrategy;

/* renamed from: X.0ZgR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910160ZgR extends InferResponse {
    public final PreviewWormholePredictResultStrategy LJFF;

    public C910160ZgR() {
        this(false, null);
    }

    public C910160ZgR(boolean z, PreviewWormholePredictResultStrategy previewWormholePredictResultStrategy) {
        super(z, false, 30);
        this.LJFF = previewWormholePredictResultStrategy;
    }
}
