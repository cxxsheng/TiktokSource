package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.innerPredict.InnerPredictResultStrategy;

/* renamed from: X.0Zj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911840Zj9 extends InferResponse {
    public final InnerPredictResultStrategy LJFF;

    public C911840Zj9() {
        this(false, null);
    }

    public C911840Zj9(boolean z, InnerPredictResultStrategy innerPredictResultStrategy) {
        super(z, false, 30);
        this.LJFF = innerPredictResultStrategy;
    }
}
