package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;

/* renamed from: X.0aCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930110aCc {
    public static int LIZ;

    public static int LIZ(Context context) {
        if (LIZ == 0) {
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            LIZ = displayMetrics.widthPixels;
        }
        return (LIZ - UnitUtils.dp2px(3.0d)) / 2;
    }
}
