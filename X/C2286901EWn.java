package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import dmt.viewpager.DmtViewPager;

/* renamed from: X.1EWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2286901EWn extends ViewGroup.LayoutParams {
    public boolean LIZ;
    public final int LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public int LJ;

    public C2286901EWn() {
        super(-1, -1);
    }

    public C2286901EWn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DmtViewPager.o3);
        this.LIZIZ = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
    }
}
