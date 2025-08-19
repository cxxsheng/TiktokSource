package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: X.1EJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2283431EJe extends ViewGroup.MarginLayoutParams {
    public static final int[] LJ = {R.attr.layout_weight};
    public final float LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Paint LIZLLL;

    public C2283431EJe() {
        super(-1, -1);
    }

    public C2283431EJe(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C2283431EJe(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
    }

    public C2283431EJe(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LJ);
        this.LIZ = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }
}
