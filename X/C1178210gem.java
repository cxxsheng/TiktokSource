package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178210gem {
    public static int LIZ(Context context) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        int screenHeight = ScreenUtils.getScreenHeight(context);
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        return screenHeight + C853520XTn.LIZLLL(activity);
    }
}
