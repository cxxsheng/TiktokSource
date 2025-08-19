package com.bytedance.android.live.core.utils;

import X.C1621630sBy;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;

/* loaded from: classes34.dex */
public class ViewUtils {
    public static Activity getRequestActivity(Context context) {
        if (context == null) {
            return null;
        }
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static Rect getViewVisibleRectOnScreen(View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        Rect rect = new Rect();
        rect.left = Math.max(0, iArr[0]);
        rect.top = Math.max(0, iArr[1]);
        rect.right = Math.min(C1621630sBy.LJJI(), iArr[0] + view.getWidth());
        rect.bottom = Math.min(C1621630sBy.LJIL(), iArr[1] + view.getHeight());
        return rect;
    }
}
