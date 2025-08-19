package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.business.asr.AsrResultStrategy;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911870ZjC extends InferResponse {
    public final int LJFF;
    public final String LJI;
    public final AsrResultStrategy LJII;

    public C911870ZjC() {
        this(false, 0, "", null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsrPredictResponse(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LJFF);
        sb.append(", message=");
        sb.append(this.LJI);
        sb.append(", strategy=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C911870ZjC(boolean z, int i, String str, AsrResultStrategy asrResultStrategy) {
        super(z, false, 30);
        this.LJFF = i;
        this.LJI = str;
        this.LJII = asrResultStrategy;
    }
}
