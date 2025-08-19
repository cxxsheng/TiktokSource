package X;

import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;

/* renamed from: X.0GFA, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GFA {
    void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse);

    void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse);

    void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse);

    void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse);
}
