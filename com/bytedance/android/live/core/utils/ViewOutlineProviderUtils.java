package com.bytedance.android.live.core.utils;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes34.dex */
public class ViewOutlineProviderUtils {
    public static void roundCorner(View view, int i) {
        final float f = i;
        view.setOutlineProvider(new ViewOutlineProvider(f) { // from class: X.07Y9
            public final float LIZ;

            {
                this.LIZ = f;
            }

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                outline.setRoundRect(new Rect(view2.getPaddingLeft(), view2.getPaddingTop(), view2.getWidth() - view2.getPaddingRight(), view2.getHeight() - view2.getPaddingBottom()), this.LIZ);
            }
        });
        view.setClipToOutline(true);
    }
}
