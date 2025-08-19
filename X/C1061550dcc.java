package X;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInnerPageLargeFontExp;

/* renamed from: X.0dcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061550dcc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(ImageView imageView) {
        if (imageView != null && ((Boolean) SearchInnerPageLargeFontExp.LIZ.getValue()).booleanValue()) {
            int dimensionPixelOffset = imageView.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070362);
            imageView.getLayoutParams().width = dimensionPixelOffset;
            imageView.getLayoutParams().height = dimensionPixelOffset;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return true;
        }
        return false;
    }
}
