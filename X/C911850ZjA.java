package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.previewAutoEnter.PreviewAutoEnterPredictResultStrategy;

/* renamed from: X.0ZjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911850ZjA extends InferResponse {
    public final PreviewAutoEnterPredictResultStrategy LJFF;

    public C911850ZjA() {
        this(false, null);
    }

    public C911850ZjA(boolean z, PreviewAutoEnterPredictResultStrategy previewAutoEnterPredictResultStrategy) {
        super(z, false, 30);
        this.LJFF = previewAutoEnterPredictResultStrategy;
    }
}
