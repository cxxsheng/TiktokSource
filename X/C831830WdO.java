package X;

import android.content.Context;
import android.util.TypedValue;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0WdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831830WdO {
    public static int LIZ(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true)) {
                return typedValue.resourceId;
            }
            return R.style.Theme_Design_Light_BottomSheetDialog;
        }
        return i;
    }
}
