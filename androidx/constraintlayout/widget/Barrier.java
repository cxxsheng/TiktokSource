package androidx.constraintlayout.widget;

import X.C0XNL;
import X.C2348041Gox;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes48.dex */
public class Barrier extends ConstraintHelper {
    public int f;
    public int g;
    public C2348041Gox h;

    public int getType() {
        return this.f;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.h.LJJLIIIJL = z;
    }

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setType(int i) {
        boolean z;
        this.f = i;
        this.g = i;
        if (1 == getResources().getConfiguration().getLayoutDirection()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = this.f;
            if (i2 == 5) {
                this.g = 1;
            } else if (i2 == 6) {
                this.g = 0;
            }
        } else {
            int i3 = this.f;
            if (i3 == 5) {
                this.g = 0;
            } else if (i3 == 6) {
                this.g = 1;
            }
        }
        this.h.LJJLIIIJJI = this.g;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void LIZIZ(AttributeSet attributeSet) {
        super.LIZIZ(attributeSet);
        this.h = new C2348041Gox();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.orientation, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, com.ss.android.ugc.aweme.R.attr.barrierDirection, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401a7, com.ss.android.ugc.aweme.R.attr.constraint_referenced_ids, com.ss.android.ugc.aweme.R.attr.__res_0x7f04031d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040426, com.ss.android.ugc.aweme.R.attr.__res_0x7f040603, com.ss.android.ugc.aweme.R.attr.__res_0x7f040613, com.ss.android.ugc.aweme.R.attr.__res_0x7f040619, com.ss.android.ugc.aweme.R.attr.__res_0x7f040622, com.ss.android.ugc.aweme.R.attr.__res_0x7f040624, com.ss.android.ugc.aweme.R.attr.__res_0x7f04063a, com.ss.android.ugc.aweme.R.attr.layout_constrainedWidth, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toTopOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040667, com.ss.android.ugc.aweme.R.attr.__res_0x7f040668, com.ss.android.ugc.aweme.R.attr.layout_constraintEnd_toEndOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066a, com.ss.android.ugc.aweme.R.attr.layout_constraintGuide_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040671, com.ss.android.ugc.aweme.R.attr.__res_0x7f040672, com.ss.android.ugc.aweme.R.attr.layout_constraintHorizontal_chainStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040674, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toRightOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toRightOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067b, com.ss.android.ugc.aweme.R.attr.layout_constraintStart_toStartOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toTopOf, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_bias, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_chainStyle, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_default, com.ss.android.ugc.aweme.R.attr.__res_0x7f040685, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f040697, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069e, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406b1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040777, com.ss.android.ugc.aweme.R.attr.__res_0x7f040778, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040803});
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 5) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 6) {
                    this.h.LJJLIIIJL = typedArrayObtainStyledAttributes.getBoolean(index, true);
                }
            }
        }
        this.d = this.h;
        LJ();
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
