package X;

import android.app.ActivityOptions;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;

/* renamed from: X.1EAP, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EAP {
    public static ActivityOptions LIZ(Context context, int i, int i2) {
        return ActivityOptions.makeCustomAnimation(context, i, i2);
    }

    public static ActivityOptions LIZJ(View view, Bitmap bitmap, int i, int i2) {
        return ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i, i2);
    }

    public static ActivityOptions LIZIZ(View view, int i, int i2, int i3, int i4) {
        return ActivityOptions.makeScaleUpAnimation(view, i, i2, i3, i4);
    }
}
