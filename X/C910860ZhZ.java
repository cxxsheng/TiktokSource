package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.services.gameDetailPreloadPrediction.GameDetailPreloadPredictResultStrategy;
import org.json.JSONObject;

/* renamed from: X.0ZhZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910860ZhZ extends InferResponse {
    public final int LJFF;
    public final String LJI;
    public final GameDetailPreloadPredictResultStrategy LJII;
    public final JSONObject LJIIIIZZ;

    public C910860ZhZ() {
        this(false, false, 0, "", null, null);
    }

    public C910860ZhZ(boolean z, boolean z2, int i, String str, GameDetailPreloadPredictResultStrategy gameDetailPreloadPredictResultStrategy, JSONObject jSONObject) {
        super(z, z2, 28);
        this.LJFF = i;
        this.LJI = str;
        this.LJII = gameDetailPreloadPredictResultStrategy;
        this.LJIIIIZZ = jSONObject;
    }
}
