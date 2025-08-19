package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager;

/* renamed from: X.1EXL, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EXL extends ViewGroup.LayoutParams {
    public boolean LIZ;
    public final int LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public int LJ;

    public C1EXL() {
        super(-1, -1);
    }

    public C1EXL(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C1EXL(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, MDVerticalViewPager.U);
        this.LIZIZ = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
    }
}
