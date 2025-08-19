package X;

import com.bytedance.android.live.ai.api.InferResponse;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911060Zht extends InferResponse {
    public final JSONObject LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C911060Zht(JSONObject predictResult) {
        super(true, false, 30);
        Intrinsics.checkNotNullParameter(predictResult, "predictResult");
        this.LJFF = predictResult;
    }
}
