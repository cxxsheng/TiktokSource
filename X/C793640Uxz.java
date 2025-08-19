package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793640Uxz {
    public static final int LIZ(BaseApiResponse baseApiResponse) {
        Intrinsics.checkNotNullParameter(baseApiResponse, "<this>");
        int i = baseApiResponse.error;
        if (i == -1008) {
            List<Integer> rawErrorCodeList = baseApiResponse.rawErrorCodeList;
            Intrinsics.checkNotNullExpressionValue(rawErrorCodeList, "rawErrorCodeList");
            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(rawErrorCodeList, 0);
            if (num != null) {
                return num.intValue();
            }
            return baseApiResponse.error;
        }
        return i;
    }
}
