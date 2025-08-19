package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.resolution.PredictResolutionStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908470Zdi extends InferResponse {
    public final int LJFF;
    public final String LJI;
    public final PredictResolutionStrategy LJII;
    public final String LJIIIIZZ;

    public C908470Zdi() {
        this(false, 0, "", null, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C908470Zdi(boolean z, int i, String str, PredictResolutionStrategy predictResolutionStrategy, String predictResolution) {
        super(z, false, 30);
        Intrinsics.checkNotNullParameter(predictResolution, "predictResolution");
        this.LJFF = i;
        this.LJI = str;
        this.LJII = predictResolutionStrategy;
        this.LJIIIIZZ = predictResolution;
    }
}
