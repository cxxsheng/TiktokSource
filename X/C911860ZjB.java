package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.business.drawerPredict.DrawerPredictResultStrategy;

/* renamed from: X.0ZjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911860ZjB extends InferResponse {
    public final DrawerPredictResultStrategy LJFF;

    public C911860ZjB() {
        this(false, null);
    }

    public C911860ZjB(boolean z, DrawerPredictResultStrategy drawerPredictResultStrategy) {
        super(z, false, 30);
        this.LJFF = drawerPredictResultStrategy;
    }
}
