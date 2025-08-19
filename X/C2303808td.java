package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import com.bytedance.common.utility.UIUtils;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2303808td {
    public static final Pair<Integer, Integer> LIZ(Context context) {
        int screenHeight;
        int screenWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            screenHeight = displayMetrics.heightPixels;
            screenWidth = displayMetrics.widthPixels;
        } else {
            screenHeight = UIUtils.getScreenHeight(context);
            screenWidth = UIUtils.getScreenWidth(context);
        }
        return new Pair<>(Integer.valueOf(screenWidth), Integer.valueOf(screenHeight));
    }
}
