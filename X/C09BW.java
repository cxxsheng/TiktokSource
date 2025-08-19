package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09BW, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09BW {
    public static final boolean LIZ(Integer num) {
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static final void LIZIZ(LightenImageRequestBuilder lightenImageRequestBuilder, View view) {
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof SmartImageView) {
            ((SimpleDraweeView) view).setActualImageResource(R.drawable.__res_0x7f084b59);
        } else if (view instanceof ImageView) {
            ((ImageView) view).setImageResource(R.drawable.__res_0x7f084b59);
        } else {
            if (lightenImageRequestBuilder.LIZLLL == null) {
                return;
            }
            view.setBackground(null);
        }
    }
}
