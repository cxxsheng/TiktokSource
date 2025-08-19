package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0h4I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194030h4I extends LinearLayout.LayoutParams {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C1194030h4I(LinearLayout.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C1194030h4I(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C1194030h4I(int i) {
        super(-1, i);
    }

    public C1194030h4I(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        boolean z = false;
        if (context != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040807});
            if (typedArrayObtainStyledAttributes != null) {
                z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            }
        } else {
            typedArrayObtainStyledAttributes = null;
        }
        this.LIZ = z;
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
