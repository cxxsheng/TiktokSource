package X;

import com.bytedance.bpea.cert.token.ApiContext;
import com.bytedance.bpea.cert.token.session.ApiContextSearchResult;
import com.bytedance.bpea.cert.token.session.IApiContextProvider;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0iXG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250430iXG implements IApiContextProvider {
    public static final C1250430iXG LIZJ = new C1250430iXG();
    public static final HashMap<String, ApiContext> LIZ = new HashMap<>();
    public static final HashMap<String, ApiContext> LIZIZ = new HashMap<>();

    @Override // com.bytedance.bpea.cert.token.session.IApiContextProvider
    public final ApiContextSearchResult searchApiContextBySessionId(ApiContext apiContext) {
        for (Map.Entry<String, ApiContext> entry : LIZ.entrySet()) {
            if (entry.getValue().sessionMatch(apiContext)) {
                return new ApiContextSearchResult(entry.getValue(), "empty msg");
            }
        }
        return null;
    }

    @Override // com.bytedance.bpea.cert.token.session.IApiContextProvider
    public final ApiContextSearchResult searchApiContextByApiName(ApiContext apiContext) {
        for (Map.Entry<String, ApiContext> entry : LIZ.entrySet()) {
            if (entry.getValue().nameMatch(apiContext)) {
                return new ApiContextSearchResult(entry.getValue(), "empty msg");
            }
        }
        for (Map.Entry<String, ApiContext> entry2 : LIZIZ.entrySet()) {
            if (entry2.getValue().nameMatch(apiContext)) {
                return new ApiContextSearchResult(entry2.getValue(), "empty msg");
            }
        }
        return null;
    }
}
