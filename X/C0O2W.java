package X;

import android.app.Activity;
import android.os.Build;
import com.bytedance.ies.uikit.base.SSActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.settings.SearchEntranceAnimDisableSetting;

/* renamed from: X.0O2W, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O2W {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, Activity activity, boolean z) {
        int i2;
        int i3;
        if (activity == null) {
            return;
        }
        if (i != 1) {
            i2 = R.anim.__res_0x7f01029f;
            i3 = R.anim.__res_0x7f01029e;
            if (i == 2) {
                if (z) {
                    i2 = R.anim.__res_0x7f0103b8;
                } else {
                    i3 = R.anim.__res_0x7f0103b8;
                }
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        if (Build.VERSION.SDK_INT == 34 && ((Boolean) SearchEntranceAnimDisableSetting.LIZ.getValue()).booleanValue()) {
            if (activity instanceof SSActivity) {
                ((SSActivity) activity).superOverridePendingTransition(0, 0);
                return;
            } else {
                activity.overridePendingTransition(0, 0);
                return;
            }
        }
        if (activity instanceof SSActivity) {
            ((SSActivity) activity).superOverridePendingTransition(i3, i2);
        } else {
            activity.overridePendingTransition(i3, i2);
        }
    }
}
