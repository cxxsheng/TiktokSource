package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0k32, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308570k32 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme != null && aweme.getTakeDownReason() == 6) {
            return true;
        }
        return false;
    }

    public static String LIZ(Aweme aweme) {
        if (aweme != null && !TextUtils.isEmpty(aweme.getTakeDownDesc()) && LIZIZ(aweme)) {
            return aweme.getTakeDownDesc();
        }
        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11b77c);
    }
}
