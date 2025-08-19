package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178630gfS {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Activity activity, int i) {
        if (activity == null) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                activity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                return;
            }
            return;
        }
        activity.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }
}
