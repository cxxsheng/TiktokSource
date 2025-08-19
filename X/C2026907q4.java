package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.07q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2026907q4 {
    public static boolean LIZIZ(Aweme aweme) {
        if (aweme != null && aweme.getTakeDownReason() == 6) {
            return true;
        }
        return false;
    }

    public static String LIZ(int i, Aweme aweme) {
        if (aweme != null && !TextUtils.isEmpty(aweme.getTakeDownDesc()) && LIZIZ(aweme)) {
            return aweme.getTakeDownDesc();
        }
        return AppContextManager.INSTANCE.getApplicationContext().getString(i);
    }
}
