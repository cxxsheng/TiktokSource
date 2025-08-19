package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: X.1CKS, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CKS extends C1CKT {
    public int LIZIZ;

    public C1CKS() {
        this.LIZ = 8388627;
    }

    public C1CKS(C1CKT c1ckt) {
        super(c1ckt);
    }

    public C1CKS(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public C1CKS(C1CKS c1cks) {
        super((C1CKT) c1cks);
        this.LIZIZ = c1cks.LIZIZ;
    }

    public C1CKS(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
    }

    public C1CKS(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
