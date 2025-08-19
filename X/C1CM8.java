package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CM8, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CM8 {
    public static Integer LIZ;
    public static final C1CM7 LIZIZ = new C1CM7();

    public static void LIZ(View view) {
        TypedArray typedArrayObtainStyledAttributes;
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        C1CM7 c1cm7 = LIZIZ;
        if (LIZ == null) {
            int resourceId = 0;
            if (context != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.__res_0x7f12030e, new int[]{android.R.attr.background})) != null) {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                typedArrayObtainStyledAttributes.recycle();
            }
            LIZ = Integer.valueOf(resourceId);
        }
        UIUtils.setViewBackgroundWithPadding(view, c1cm7.LIZ(LIZ.intValue(), context));
    }
}
