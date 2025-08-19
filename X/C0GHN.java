package X;

import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GHN {
    public static final boolean LIZ(AiProfileModelResponse aiProfileModelResponse) {
        String modeIdImpl;
        AiPortraitModelStruct model;
        Intrinsics.checkNotNullParameter(aiProfileModelResponse, "<this>");
        if (aiProfileModelResponse.getStatusCode() == 0) {
            AiPortraitModelStruct model2 = aiProfileModelResponse.getModel();
            if (model2 != null) {
                modeIdImpl = model2.getModeIdImpl();
            } else {
                modeIdImpl = null;
            }
            if (StringExtKt.isNotNullOrEmpty(modeIdImpl) && (model = aiProfileModelResponse.getModel()) != null && model.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
                return true;
            }
        }
        return false;
    }
}
