package X;

import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GH3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GH3 {
    public static final boolean LIZ(AiPortraitModelStruct aiPortraitModelStruct) {
        Intrinsics.checkNotNullParameter(aiPortraitModelStruct, "<this>");
        if (AIGCRetryConfig.LIZ() && aiPortraitModelStruct.getRetryDetailImpl() != null) {
            AigcRetryDetail retryDetailImpl = aiPortraitModelStruct.getRetryDetailImpl();
            Intrinsics.checkNotNull(retryDetailImpl);
            Integer retryPolicyImpl = retryDetailImpl.getRetryPolicyImpl();
            if (retryPolicyImpl == null || retryPolicyImpl.intValue() != 1) {
                return true;
            }
            return false;
        }
        return aiPortraitModelStruct.getEnableRetryImpl();
    }
}
