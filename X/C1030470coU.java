package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.AppCompatDelegate;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0coU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030470coU {
    @JvmStatic
    public static final Drawable LIZ(Context context) {
        int i;
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        if (AppCompatDelegate.getDefaultNightMode() == 2) {
            i = R.drawable.im_bg_default_cell_night;
        } else {
            i = R.drawable.im_bg_default_cell_day;
        }
        return resources.getDrawable(i);
    }
}
