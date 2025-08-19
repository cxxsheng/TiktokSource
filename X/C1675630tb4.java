package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SharePostInfo;

/* renamed from: X.0tb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675630tb4 {
    public static final String LIZ(Aweme aweme) {
        SharePostInfo sharePostInfo;
        if (aweme != null && (sharePostInfo = aweme.sharePostInfo) != null) {
            if (sharePostInfo.shareText != null || !TextUtils.isEmpty(aweme.getDesc())) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "";
    }
}
