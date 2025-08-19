package com.bytedance.android.live.core.setting;

import X.C1621630sBy;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.LoginGuideConfig;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes16.dex */
public class CoreSettingUtil {
    public static String getLoginImageForFollow() {
        LoginGuideConfig value = LiveInfraSettingKeys.LOGIN_GUIDE.getValue();
        if (value == null) {
            return null;
        }
        return value.getImageUrlFromFollow();
    }

    public static String getLoginPromptForFollow() {
        LoginGuideConfig value = LiveInfraSettingKeys.LOGIN_GUIDE.getValue();
        if (value != null && !TextUtils.isEmpty(value.getFromFollow())) {
            return value.getFromFollow();
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f119471);
    }
}
