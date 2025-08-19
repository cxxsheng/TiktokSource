package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0M2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566220M2n {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view) {
        if (view != null && view.getContext() != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f084eab);
            if (drawable != null) {
                drawable.setAlpha(102);
            } else {
                drawable = null;
            }
            Drawable drawable2 = ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f084eaa);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, drawable);
            stateListDrawable.addState(new int[0], drawable2);
            view.setBackground(stateListDrawable);
        }
    }
}
