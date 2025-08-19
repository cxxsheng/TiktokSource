package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;

/* renamed from: X.1Gop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2347961Gop extends ConstraintLayout.LayoutParams {
    public final float LIZ;
    public final boolean LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final float LJIIJ;
    public final float LJIIJJI;

    public C2347961Gop() {
        super(-2, -2);
        this.LIZ = 1.0f;
        this.LJI = 1.0f;
        this.LJII = 1.0f;
    }

    public C2347961Gop(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.LIZ = 1.0f;
        this.LJI = 1.0f;
        this.LJII = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.orientation, R.attr.id, R.attr.visibility, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.alpha, R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.layout_marginStart, R.attr.layout_marginEnd, R.attr.translationZ, R.attr.elevation, com.ss.android.ugc.aweme.R.attr.barrierDirection, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401a7, com.ss.android.ugc.aweme.R.attr.constraint_referenced_ids, com.ss.android.ugc.aweme.R.attr.__res_0x7f04031d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040603, com.ss.android.ugc.aweme.R.attr.__res_0x7f040613, com.ss.android.ugc.aweme.R.attr.__res_0x7f040619, com.ss.android.ugc.aweme.R.attr.__res_0x7f040622, com.ss.android.ugc.aweme.R.attr.__res_0x7f040624, com.ss.android.ugc.aweme.R.attr.__res_0x7f04063a, com.ss.android.ugc.aweme.R.attr.layout_constrainedWidth, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toTopOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040667, com.ss.android.ugc.aweme.R.attr.__res_0x7f040668, com.ss.android.ugc.aweme.R.attr.layout_constraintEnd_toEndOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066a, com.ss.android.ugc.aweme.R.attr.layout_constraintGuide_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040671, com.ss.android.ugc.aweme.R.attr.__res_0x7f040672, com.ss.android.ugc.aweme.R.attr.layout_constraintHorizontal_chainStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040674, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toRightOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toRightOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067b, com.ss.android.ugc.aweme.R.attr.layout_constraintStart_toStartOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toTopOf, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_bias, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_chainStyle, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_default, com.ss.android.ugc.aweme.R.attr.__res_0x7f040685, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f040697, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069e, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406b1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040777, com.ss.android.ugc.aweme.R.attr.__res_0x7f040778, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f5});
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 13) {
                this.LIZ = typedArrayObtainStyledAttributes.getFloat(index, this.LIZ);
            } else if (index == 26) {
                this.LIZJ = typedArrayObtainStyledAttributes.getFloat(index, this.LIZJ);
                this.LIZIZ = true;
            } else if (index == 21) {
                this.LJ = typedArrayObtainStyledAttributes.getFloat(index, this.LJ);
            } else if (index == 22) {
                this.LJFF = typedArrayObtainStyledAttributes.getFloat(index, this.LJFF);
            } else if (index == 20) {
                this.LIZLLL = typedArrayObtainStyledAttributes.getFloat(index, this.LIZLLL);
            } else if (index == 18) {
                this.LJI = typedArrayObtainStyledAttributes.getFloat(index, this.LJI);
            } else if (index == 19) {
                this.LJII = typedArrayObtainStyledAttributes.getFloat(index, this.LJII);
            } else if (index == 14) {
                this.LJIIIIZZ = typedArrayObtainStyledAttributes.getFloat(index, this.LJIIIIZZ);
            } else if (index == 15) {
                this.LJIIIZ = typedArrayObtainStyledAttributes.getFloat(index, this.LJIIIZ);
            } else if (index == 16) {
                this.LJIIJ = typedArrayObtainStyledAttributes.getFloat(index, this.LJIIJ);
            } else if (index == 17) {
                this.LJIIJJI = typedArrayObtainStyledAttributes.getFloat(index, this.LJIIJJI);
            } else if (index == 25) {
                this.LJIIJ = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
            }
        }
    }
}
