package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304140jvt {
    public static final void LIZ(BaseResponse baseResponse) {
        Intrinsics.checkNotNullParameter(baseResponse, "<this>");
        if (baseResponse.getLocalExtra().get("is_from_preload") == null) {
            Map<String, Object> localExtra = baseResponse.getLocalExtra();
            Intrinsics.checkNotNullExpressionValue(localExtra, "getLocalExtra(...)");
            localExtra.put("is_from_preload", Boolean.TRUE);
        }
    }
}
