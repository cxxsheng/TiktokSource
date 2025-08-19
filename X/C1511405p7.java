package X;

import android.view.View;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.05p7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1511405p7 {
    public static void LIZIZ(View view) {
        int i;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.drawable.im_bg_cell_ripple_transparent_night;
        } else {
            i = R.drawable.im_bg_cell_ripple_transparent_day;
        }
        LIZ(i, view);
    }

    public static void LIZ(int i, View view) {
        view.setBackground(view.getContext().getResources().getDrawable(i));
    }
}
