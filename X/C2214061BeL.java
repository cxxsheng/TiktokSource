package X;

import com.bytedance.caijing.sdk.biz.googleiap.api.bean.CJIAPContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214061BeL {
    public static final CJIAPContext LIZ(C2214071BeM c2214071BeM) {
        Intrinsics.checkNotNullParameter(c2214071BeM, "<this>");
        CJIAPContext.Companion companion = CJIAPContext.LIZIZ;
        String merchantId = c2214071BeM.LIZ;
        String cjAppId = c2214071BeM.LIZIZ;
        Map<String, Object> eventParams = c2214071BeM.LIZJ;
        companion.getClass();
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(cjAppId, "cjAppId");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        if (merchantId.length() != 0) {
            cjAppId.getClass();
        }
        return new CJIAPContext(eventParams);
    }
}
