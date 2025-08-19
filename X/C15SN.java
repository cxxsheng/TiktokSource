package X;

import com.bytedance.android.ec.model.response.NoticePopUp;
import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;

/* renamed from: X.15SN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SN {
    public static C20566115Su LIZ(String str, NoticePopUp noticePopUp) {
        if (str == null || !AnchorV3ParamKt.isNotNullOrEmpty(str)) {
            return null;
        }
        return new C20566115Su(str, noticePopUp, 4, SettingKeys.getEC_COMMERCE_COMMENT_QUALITY_ICON_URL(), 56);
    }
}
