package androidx.constraintlayout.widget;

import X.C0XNL;
import X.C2348041Gox;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import java.util.Arrays;

/* loaded from: classes48.dex */
public abstract class ConstraintHelper extends View {
    public int[] a;
    public int b;
    public final Context c;
    public C2348041Gox d;
    public String e;

    public void LIZJ() {
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.a, this.b);
    }

    public final void LJ() {
        if (this.d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).widget = this.d;
        }
    }

    public ConstraintHelper(Context context) {
        super(context);
        this.a = new int[32];
        this.c = context;
        LIZIZ(null);
    }

    public void setReferencedIds(int[] iArr) {
        this.b = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    private void setIds(String str) throws IllegalAccessException, IllegalArgumentException {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                LIZ(str.substring(i));
                return;
            } else {
                LIZ(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    @Override // android.view.View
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

    public final void LIZ(String str) throws IllegalAccessException, IllegalArgumentException {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        Object designInformation;
        if (str == null || this.c == null) {
            return;
        }
        String strTrim = str.trim();
        try {
            iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = R$id.class.getField(strTrim).getInt(null);
        } catch (Exception unused) {
        }
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0) {
            iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.c.getResources(), strTrim, "id", this.c.getPackageName());
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0 && (!isInEditMode() || !(getParent() instanceof ConstraintLayout) || (designInformation = ((ConstraintLayout) getParent()).getDesignInformation(0, strTrim)) == null || !(designInformation instanceof Integer) || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = ((Integer) designInformation).intValue()) == 0)) {
                return;
            }
        }
        setTag(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, null);
    }

    public void LIZLLL(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.e);
        }
        C2348041Gox c2348041Gox = this.d;
        if (c2348041Gox == null) {
            return;
        }
        c2348041Gox.LJJLIIIJILLIZJL = 0;
        for (int i = 0; i < this.b; i++) {
            View viewById = constraintLayout.getViewById(this.a[i]);
            if (viewById != null) {
                C2348041Gox c2348041Gox2 = this.d;
                ConstraintWidget viewWidget = constraintLayout.getViewWidget(viewById);
                int i2 = c2348041Gox2.LJJLIIIJILLIZJL + 1;
                ConstraintWidget[] constraintWidgetArr = c2348041Gox2.LJJLIIIJ;
                if (i2 > constraintWidgetArr.length) {
                    c2348041Gox2.LJJLIIIJ = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
                }
                ConstraintWidget[] constraintWidgetArr2 = c2348041Gox2.LJJLIIIJ;
                int i3 = c2348041Gox2.LJJLIIIJILLIZJL;
                constraintWidgetArr2[i3] = viewWidget;
                c2348041Gox2.LJJLIIIJILLIZJL = i3 + 1;
            }
        }
    }

    public void LIZIZ(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.orientation, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, com.ss.android.ugc.aweme.R.attr.barrierDirection, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401a7, com.ss.android.ugc.aweme.R.attr.constraint_referenced_ids, com.ss.android.ugc.aweme.R.attr.__res_0x7f04031d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040426, com.ss.android.ugc.aweme.R.attr.__res_0x7f040603, com.ss.android.ugc.aweme.R.attr.__res_0x7f040613, com.ss.android.ugc.aweme.R.attr.__res_0x7f040619, com.ss.android.ugc.aweme.R.attr.__res_0x7f040622, com.ss.android.ugc.aweme.R.attr.__res_0x7f040624, com.ss.android.ugc.aweme.R.attr.__res_0x7f04063a, com.ss.android.ugc.aweme.R.attr.layout_constrainedWidth, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintBottom_toTopOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f040667, com.ss.android.ugc.aweme.R.attr.__res_0x7f040668, com.ss.android.ugc.aweme.R.attr.layout_constraintEnd_toEndOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066a, com.ss.android.ugc.aweme.R.attr.layout_constraintGuide_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f04066f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040671, com.ss.android.ugc.aweme.R.attr.__res_0x7f040672, com.ss.android.ugc.aweme.R.attr.layout_constraintHorizontal_chainStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040674, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintLeft_toRightOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toLeftOf, com.ss.android.ugc.aweme.R.attr.layout_constraintRight_toRightOf, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067b, com.ss.android.ugc.aweme.R.attr.layout_constraintStart_toStartOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toBottomOf, com.ss.android.ugc.aweme.R.attr.layout_constraintTop_toTopOf, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_bias, com.ss.android.ugc.aweme.R.attr.layout_constraintVertical_chainStyle, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_default, com.ss.android.ugc.aweme.R.attr.__res_0x7f040685, com.ss.android.ugc.aweme.R.attr.layout_constraintWidth_percent, com.ss.android.ugc.aweme.R.attr.__res_0x7f040697, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069e, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406b1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040777, com.ss.android.ugc.aweme.R.attr.__res_0x7f040778, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ea, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f040803});
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 7) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.e = string;
                    setIds(string);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new int[32];
        this.c = context;
        LIZIZ(attributeSet);
    }

    @Override // android.view.View
    public final void setTag(int i, Object obj) {
        int i2 = this.b + 1;
        int[] iArr = this.a;
        if (i2 > iArr.length) {
            this.a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.a;
        int i3 = this.b;
        iArr2[i3] = i;
        this.b = i3 + 1;
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new int[32];
        this.c = context;
        LIZIZ(attributeSet);
    }
}
