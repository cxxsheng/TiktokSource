package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;

@ABKey("im_long_article_share_exp")
/* renamed from: X.0eFZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085700eFZ {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (ABManager.getInstance().getIntValue(true, "im_long_article_share_exp", 31744, 1) == 1 && C21629519e6.LJJIJL(aweme)) {
            return true;
        }
        return false;
    }
}
