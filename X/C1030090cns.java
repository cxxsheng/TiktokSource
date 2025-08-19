package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.AppCompatDelegate;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0cns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030090cns {
    public static Drawable LIZ(Context context) {
        int i;
        Resources resources = context.getResources();
        if (AppCompatDelegate.getDefaultNightMode() == 2) {
            i = R.drawable.__res_0x7f0873b1;
        } else {
            i = R.drawable.__res_0x7f0873af;
        }
        return resources.getDrawable(i);
    }
}
