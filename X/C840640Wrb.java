package X;

import android.app.Activity;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.TypedValue;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wrb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840640Wrb {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Activity activity) throws Resources.NotFoundException {
        int i;
        if (Build.VERSION.SDK_INT < 28 || (i = activity.getWindow().getAttributes().layoutInDisplayCutoutMode) == 1) {
            return true;
        }
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(R.style.__res_0x7f120104, new int[]{android.R.attr.windowFullscreen});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (typedValue.type != 18 || typedValue.data == 0) {
                return true;
            }
        }
        return false;
    }
}
