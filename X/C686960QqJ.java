package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.JvmStatic;

@ABKey("is_support_record_page_settings")
/* renamed from: X.0QqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686960QqJ {
    @JvmStatic
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "is_support_record_page_settings", 31744, false);
        if (shortVideoContext == null) {
            return booleanValue;
        }
        if (booleanValue && C2268221DjV.LIZ().LJLIIIL().LJI(C701330RWe.LJJJLIIL(shortVideoContext), shortVideoContext.g6)) {
            return true;
        }
        return false;
    }
}
