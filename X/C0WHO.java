package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0WHO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHO {
    public static void LIZ(Activity activity, int i) {
        if (activity == null) {
            return;
        }
        int i2 = R.anim.slide_out_right;
        int i3 = R.anim.slide_in_left;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            i3 = R.anim.slide_in_right;
                            i2 = R.anim.slide_out_left;
                        }
                    } else {
                        i2 = R.anim.bottom_out;
                        i3 = 0;
                    }
                } else {
                    i3 = R.anim.slide_in_left_top;
                    i2 = R.anim.slide_out_right_bottom;
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
        }
        if (activity instanceof C0WHN) {
            ((C0WHN) activity).superOverridePendingTransition(i3, i2);
        } else {
            activity.overridePendingTransition(i3, i2);
        }
    }

    public static void LIZIZ(Activity activity, int i) {
        if (activity == null) {
            return;
        }
        int i2 = R.anim.slide_out_left;
        int i3 = R.anim.slide_in_right;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            i3 = R.anim.slide_in_left;
                            i2 = R.anim.slide_out_right;
                        }
                    } else {
                        i3 = R.anim.bottom_in;
                        i2 = 0;
                    }
                } else {
                    i3 = R.anim.slide_in_right_bottom;
                    i2 = R.anim.slide_out_left_top;
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
        }
        if (activity instanceof C0WHN) {
            ((C0WHN) activity).superOverridePendingTransition(i3, i2);
        } else {
            activity.overridePendingTransition(i3, i2);
        }
    }
}
