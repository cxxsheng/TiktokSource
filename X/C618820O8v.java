package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0O8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C618820O8v extends ViewGroup.MarginLayoutParams {
    public final int LIZ;
    public final C2287831Ea2 LIZIZ;

    public C618820O8v(int i) {
        super(-1, i);
    }

    public C618820O8v(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04080c, R.attr.__res_0x7f04080d});
        this.LIZ = typedArrayObtainStyledAttributes.getColor(0, this.LIZ);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.LIZIZ = C2287831Ea2.LJI[typedArrayObtainStyledAttributes.getInt(1, 0)];
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
