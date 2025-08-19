package X;

import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.account.model.InterceptResult;
import java.util.Map;

/* renamed from: X.0VOP, reason: invalid class name */
/* loaded from: classes13.dex */
public final /* synthetic */ class C0VOP {
    public static InterceptResult LIZ(C0VOG c0vog, String str, Request request, String str2, int i, Map map) {
        Map<String, String> mapLIZ = c0vog.LIZ(str, request, str2, i, map);
        if (mapLIZ != null && !mapLIZ.isEmpty()) {
            InterceptResult interceptResult = new InterceptResult();
            interceptResult.LIZIZ = InterceptResult.ParamsTypeEnum.QUERY;
            interceptResult.LIZ = mapLIZ;
            return interceptResult;
        }
        return null;
    }
}
