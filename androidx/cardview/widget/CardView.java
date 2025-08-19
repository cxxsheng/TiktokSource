package androidx.cardview.widget;

import X.C0XNL;
import X.C846140X1d;
import X.C846150X1e;
import X.InterfaceC846170X1g;
import X.InterfaceC846180X1h;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes14.dex */
public class CardView extends FrameLayout {
    public static final int[] COLOR_BACKGROUND_ATTR = {R.attr.colorBackground};
    public static final InterfaceC846170X1g IMPL = new InterfaceC846170X1g() { // from class: X.0X1d
        public static C846130X1c LJIILJJIL(InterfaceC846180X1h interfaceC846180X1h) {
            return (C846130X1c) ((C846150X1e) interfaceC846180X1h).LIZ;
        }

        @Override // X.InterfaceC846170X1g
        public final ColorStateList LIZIZ(InterfaceC846180X1h interfaceC846180X1h) {
            return LJIILJJIL(interfaceC846180X1h).LJII;
        }

        @Override // X.InterfaceC846170X1g
        public final float LJI(InterfaceC846180X1h interfaceC846180X1h) {
            return LJIILJJIL(interfaceC846180X1h).LJ;
        }

        @Override // X.InterfaceC846170X1g
        public final float LJII(InterfaceC846180X1h interfaceC846180X1h) {
            return LJIIL(interfaceC846180X1h) * 2.0f;
        }

        @Override // X.InterfaceC846170X1g
        public final void LJIIIZ(InterfaceC846180X1h interfaceC846180X1h) {
            LJIIJ(interfaceC846180X1h, LJI(interfaceC846180X1h));
        }

        @Override // X.InterfaceC846170X1g
        public final void LJIIJJI(InterfaceC846180X1h interfaceC846180X1h) {
            LJIIJ(interfaceC846180X1h, LJI(interfaceC846180X1h));
        }

        @Override // X.InterfaceC846170X1g
        public final float LJIIL(InterfaceC846180X1h interfaceC846180X1h) {
            return LJIILJJIL(interfaceC846180X1h).LIZ;
        }

        @Override // X.InterfaceC846170X1g
        public final float LJIILIIL(InterfaceC846180X1h interfaceC846180X1h) {
            return LJIIL(interfaceC846180X1h) * 2.0f;
        }

        @Override // X.InterfaceC846170X1g
        public final float LJ(InterfaceC846180X1h interfaceC846180X1h) {
            return ((C846150X1e) interfaceC846180X1h).LIZIZ.getElevation();
        }

        @Override // X.InterfaceC846170X1g
        public final void LIZ(InterfaceC846180X1h interfaceC846180X1h) {
            float f;
            C846150X1e c846150X1e = (C846150X1e) interfaceC846180X1h;
            if (!c846150X1e.LIZIZ.getUseCompatPadding()) {
                c846150X1e.LIZ(0, 0, 0, 0);
                return;
            }
            float fLJI = LJI(c846150X1e);
            float fLJIIL = LJIIL(c846150X1e);
            if (c846150X1e.LIZIZ.getPreventCornerOverlap()) {
                f = (float) (fLJI + ((1.0d - C846160X1f.LIZ) * fLJIIL));
            } else {
                int i = C846160X1f.LIZIZ;
                f = fLJI;
            }
            int iCeil = (int) Math.ceil(f);
            int iCeil2 = (int) Math.ceil(C846160X1f.LIZ(fLJI, fLJIIL, c846150X1e.LIZIZ.getPreventCornerOverlap()));
            c846150X1e.LIZ(iCeil, iCeil2, iCeil, iCeil2);
        }

        @Override // X.InterfaceC846170X1g
        public final void LJFF(InterfaceC846180X1h interfaceC846180X1h, float f) {
            ((C846150X1e) interfaceC846180X1h).LIZIZ.setElevation(f);
        }

        @Override // X.InterfaceC846170X1g
        public final void LIZLLL(InterfaceC846180X1h interfaceC846180X1h, ColorStateList colorStateList) {
            C846130X1c c846130X1cLJIILJJIL = LJIILJJIL(interfaceC846180X1h);
            c846130X1cLJIILJJIL.LIZIZ(colorStateList);
            c846130X1cLJIILJJIL.invalidateSelf();
        }

        @Override // X.InterfaceC846170X1g
        public final void LJIIIIZZ(InterfaceC846180X1h interfaceC846180X1h, float f) {
            C846130X1c c846130X1cLJIILJJIL = LJIILJJIL(interfaceC846180X1h);
            if (f != c846130X1cLJIILJJIL.LIZ) {
                c846130X1cLJIILJJIL.LIZ = f;
                c846130X1cLJIILJJIL.LIZJ(null);
                c846130X1cLJIILJJIL.invalidateSelf();
            }
        }

        @Override // X.InterfaceC846170X1g
        public final void LJIIJ(InterfaceC846180X1h interfaceC846180X1h, float f) {
            C846130X1c c846130X1cLJIILJJIL = LJIILJJIL(interfaceC846180X1h);
            C846150X1e c846150X1e = (C846150X1e) interfaceC846180X1h;
            boolean useCompatPadding = c846150X1e.LIZIZ.getUseCompatPadding();
            boolean preventCornerOverlap = c846150X1e.LIZIZ.getPreventCornerOverlap();
            if (f != c846130X1cLJIILJJIL.LJ || c846130X1cLJIILJJIL.LJFF != useCompatPadding || c846130X1cLJIILJJIL.LJI != preventCornerOverlap) {
                c846130X1cLJIILJJIL.LJ = f;
                c846130X1cLJIILJJIL.LJFF = useCompatPadding;
                c846130X1cLJIILJJIL.LJI = preventCornerOverlap;
                c846130X1cLJIILJJIL.LIZJ(null);
                c846130X1cLJIILJJIL.invalidateSelf();
            }
            LIZ(c846150X1e);
        }

        @Override // X.InterfaceC846170X1g
        public final void LIZJ(C846150X1e c846150X1e, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
            C846130X1c c846130X1c = new C846130X1c(colorStateList, f);
            c846150X1e.LIZ = c846130X1c;
            c846150X1e.LIZIZ.setBackgroundDrawable(c846130X1c);
            CardView cardView = c846150X1e.LIZIZ;
            cardView.setClipToOutline(true);
            cardView.setElevation(f2);
            LJIIJ(c846150X1e, f3);
        }
    };
    public final InterfaceC846180X1h mCardViewDelegate;
    public boolean mCompatPadding;
    public final Rect mContentPadding;
    public boolean mPreventCornerOverlap;
    public final Rect mShadowBounds;
    public int mUserSetMinHeight;
    public int mUserSetMinWidth;

    public boolean androidx_cardview_widget_CardView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return androidx_cardview_widget_CardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public ColorStateList getCardBackgroundColor() {
        return IMPL.LIZIZ(this.mCardViewDelegate);
    }

    public float getCardElevation() {
        return IMPL.LJ(this.mCardViewDelegate);
    }

    public float getMaxCardElevation() {
        return IMPL.LJI(this.mCardViewDelegate);
    }

    public float getRadius() {
        return IMPL.LJIIL(this.mCardViewDelegate);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        IMPL.LIZLLL(this.mCardViewDelegate, colorStateList);
    }

    public void setCardElevation(float f) {
        IMPL.LJFF(this.mCardViewDelegate, f);
    }

    public void setMaxCardElevation(float f) {
        IMPL.LJIIJ(this.mCardViewDelegate, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.mUserSetMinHeight = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.mUserSetMinWidth = i;
        super.setMinimumWidth(i);
    }

    public void setRadius(float f) {
        IMPL.LJIIIIZZ(this.mCardViewDelegate, f);
    }

    public CardView(Context context) {
        this(context, null);
    }

    public void setCardBackgroundColor(int i) {
        IMPL.LIZLLL(this.mCardViewDelegate, ColorStateList.valueOf(i));
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.mPreventCornerOverlap) {
            this.mPreventCornerOverlap = z;
            IMPL.LJIIIZ(this.mCardViewDelegate);
        }
    }

    public void setUseCompatPadding(boolean z) {
        if (this.mCompatPadding != z) {
            this.mCompatPadding = z;
            IMPL.LJIIJJI(this.mCardViewDelegate);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.ss.android.ugc.aweme.R.attr.__res_0x7f040310);
    }

    public static boolean androidx_cardview_widget_CardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CardView cardView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(cardView.androidx_cardview_widget_CardView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, cardView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!(IMPL instanceof C846140X1d)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r6.LJIILIIL(this.mCardViewDelegate)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r6.LJII(this.mCardViewDelegate)), View.MeasureSpec.getSize(i2)), mode2);
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    public CardView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.mContentPadding = rect;
        this.mShadowBounds = new Rect();
        C846150X1e c846150X1e = new C846150X1e(this);
        this.mCardViewDelegate = c846150X1e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.minWidth, R.attr.minHeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401f1, com.ss.android.ugc.aweme.R.attr.cardCornerRadius, com.ss.android.ugc.aweme.R.attr.cardElevation, com.ss.android.ugc.aweme.R.attr.cardBackgroundColor, com.ss.android.ugc.aweme.R.attr.cardPreventCornerOverlap, com.ss.android.ugc.aweme.R.attr.cardUseCompatPadding, com.ss.android.ugc.aweme.R.attr.__res_0x7f04035d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04035e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04035f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040360, com.ss.android.ugc.aweme.R.attr.__res_0x7f040430}, i, com.ss.android.ugc.aweme.R.style.__res_0x7f120248);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(5);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f06065f);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f06065e);
            }
            colorStateListValueOf = ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.mCompatPadding = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.mPreventCornerOverlap = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.mUserSetMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.mUserSetMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        IMPL.LIZJ(c846150X1e, context, colorStateListValueOf, dimension, dimension2, dimension3);
    }

    public void setContentPadding(int i, int i2, int i3, int i4) {
        this.mContentPadding.set(i, i2, i3, i4);
        IMPL.LIZ(this.mCardViewDelegate);
    }
}
