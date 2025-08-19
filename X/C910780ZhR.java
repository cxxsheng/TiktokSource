package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.gamePrediction.GamePredictResultStrategy;

/* renamed from: X.0ZhR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910780ZhR extends InferResponse {
    public final int LJFF;
    public final String LJI;
    public final GamePredictResultStrategy LJII;

    public C910780ZhR() {
        this(false, false, 0, "", null);
    }

    public C910780ZhR(boolean z, boolean z2, int i, String str, GamePredictResultStrategy gamePredictResultStrategy) {
        super(z, z2, 28);
        this.LJFF = i;
        this.LJI = str;
        this.LJII = gamePredictResultStrategy;
    }
}
