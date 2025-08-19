package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mask.VideoMaskConfigurator;
import kotlin.Lazy;

/* renamed from: X.0mBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390920mBr {
    public static void LIZ(View view) {
        Lazy lazy = VideoMaskConfigurator.LIZ;
        if (view != null && view.getContext() != null) {
            Lazy lazy2 = VideoMaskConfigurator.LIZ;
            Lazy lazy3 = VideoMaskConfigurator.LIZ;
            float fLIZLLL = ((C1390930mBs) lazy3.getValue()).LIZLLL();
            Drawable drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f08174b);
            if (drawable != null) {
                drawable.setAlpha((int) (255 * ((C1390930mBs) lazy3.getValue()).LIZJ()));
                view.setBackground(drawable);
            }
            UIUtils.updateLayout(view, -3, (int) (UIUtils.getStatusBarHeight(view.getContext()) + UIUtils.dip2Px(view.getContext(), fLIZLLL)));
        }
    }
}
