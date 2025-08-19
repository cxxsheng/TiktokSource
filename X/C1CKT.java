package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: X.1CKT, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CKT extends ViewGroup.MarginLayoutParams {
    public int LIZ;

    public C1CKT() {
        super(-2, -2);
        this.LIZ = 8388627;
    }

    public C1CKT(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C1CKT(C1CKT c1ckt) {
        super((ViewGroup.MarginLayoutParams) c1ckt);
        this.LIZ = c1ckt.LIZ;
    }

    public C1CKT(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_gravity});
        this.LIZ = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
