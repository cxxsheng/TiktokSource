package X;

import O.O;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import t.TimonTransmit;

/* renamed from: X.1CMQ, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMQ {
    public final TextView LIZ;
    public C1CIO LIZIZ;
    public C1CIO LIZJ;
    public C1CIO LIZLLL;
    public C1CIO LJ;
    public C1CIO LJFF;
    public C1CIO LJI;
    public C1CIO LJII;
    public final C2233461CMz LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ = -1;
    public Typeface LJIIJJI;
    public boolean LJIIL;

    public final void LIZIZ() {
        if (this.LIZIZ != null || this.LIZJ != null || this.LIZLLL != null || this.LJ != null) {
            Drawable[] compoundDrawables = this.LIZ.getCompoundDrawables();
            LIZ(compoundDrawables[0], this.LIZIZ);
            LIZ(compoundDrawables[1], this.LIZJ);
            LIZ(compoundDrawables[2], this.LIZLLL);
            LIZ(compoundDrawables[3], this.LJ);
        }
        if (this.LJFF != null || this.LJI != null) {
            Drawable[] compoundDrawablesRelative = this.LIZ.getCompoundDrawablesRelative();
            LIZ(compoundDrawablesRelative[0], this.LJFF);
            LIZ(compoundDrawablesRelative[2], this.LJI);
        }
    }

    public C1CMQ(TextView textView) {
        this.LIZ = textView;
        this.LJIIIIZZ = new C2233461CMz(textView);
    }

    public final void LJII(int i) {
        C2233461CMz c2233461CMz = this.LJIIIIZZ;
        if (c2233461CMz.LJII()) {
            if (i != 0) {
                if (i == 1) {
                    DisplayMetrics displayMetrics = c2233461CMz.LJIIIZ.getResources().getDisplayMetrics();
                    c2233461CMz.LJIIIIZZ(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (c2233461CMz.LJFF()) {
                        c2233461CMz.LIZ();
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown auto-size text type: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            c2233461CMz.LIZ = 0;
            c2233461CMz.LIZLLL = -1.0f;
            c2233461CMz.LJ = -1.0f;
            c2233461CMz.LIZJ = -1.0f;
            c2233461CMz.LJFF = new int[0];
            c2233461CMz.LIZIZ = false;
        }
    }

    public final void LIZ(Drawable drawable, C1CIO c1cio) {
        if (drawable != null && c1cio != null) {
            AppCompatDrawableManager.tintDrawable(drawable, c1cio, this.LIZ.getDrawableState());
        }
    }

    public final void LJ(int i, Context context) {
        String strLJ;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, i, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
        if (tintTypedArrayObtainStyledAttributes.hasValue(14)) {
            this.LIZ.setAllCaps(tintTypedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (tintTypedArrayObtainStyledAttributes.hasValue(0) && tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            this.LIZ.setTextSize(0, 0.0f);
        }
        LJIIIIZZ(context, tintTypedArrayObtainStyledAttributes);
        if (i2 >= 26 && tintTypedArrayObtainStyledAttributes.hasValue(12) && (strLJ = tintTypedArrayObtainStyledAttributes.LJ(12)) != null) {
            this.LIZ.setFontVariationSettings(strLJ);
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        Typeface typeface = this.LJIIJJI;
        if (typeface != null) {
            this.LIZ.setTypeface(typeface, this.LJIIIZ);
        }
    }

    public final void LJI(int[] iArr, int i) {
        C2233461CMz c2233461CMz = this.LJIIIIZZ;
        if (c2233461CMz.LJII()) {
            int length = iArr.length;
            int i2 = 0;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c2233461CMz.LJIIIZ.getResources().getDisplayMetrics();
                    do {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                        i2++;
                    } while (i2 < length);
                }
                c2233461CMz.LJFF = C2233461CMz.LIZIZ(iArrCopyOf);
                if (!c2233461CMz.LJI()) {
                    throw new IllegalArgumentException(O.C("None of the preset sizes is valid: ", Arrays.toString(iArr)));
                }
            } else {
                c2233461CMz.LJI = false;
            }
            if (c2233461CMz.LJFF()) {
                c2233461CMz.LIZ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1CMR] */
    public final void LJIIIIZZ(Context context, TintTypedArray tintTypedArray) {
        String strLJ;
        boolean z;
        boolean z2;
        this.LJIIIZ = tintTypedArray.getInt(2, this.LJIIIZ);
        int i = Build.VERSION.SDK_INT;
        boolean z3 = false;
        if (i >= 28) {
            int i2 = tintTypedArray.getInt(11, -1);
            this.LJIIJ = i2;
            if (i2 != -1) {
                this.LJIIIZ &= 2;
            }
        }
        int i3 = 10;
        if (!tintTypedArray.hasValue(10) && !tintTypedArray.hasValue(13)) {
            if (tintTypedArray.hasValue(1)) {
                this.LJIIL = false;
                int i4 = tintTypedArray.getInt(1, 1);
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            this.LJIIJJI = Typeface.MONOSPACE;
                            return;
                        }
                        return;
                    }
                    this.LJIIJJI = Typeface.SERIF;
                    return;
                }
                this.LJIIJJI = Typeface.SANS_SERIF;
                return;
            }
            return;
        }
        this.LJIIJJI = null;
        if (tintTypedArray.hasValue(13)) {
            i3 = 13;
        }
        final int i5 = this.LJIIJ;
        final int i6 = this.LJIIIZ;
        if (!context.isRestricted()) {
            final WeakReference weakReference = new WeakReference(this.LIZ);
            try {
                Typeface typefaceLIZLLL = tintTypedArray.LIZLLL(i3, this.LJIIIZ, new AbstractC2177011A1w() { // from class: X.1CMR
                    @Override // X.AbstractC2177011A1w
                    /* renamed from: onFontRetrievalFailed */
                    public final void lambda$callbackFailAsync$1(int i7) {
                    }

                    @Override // X.AbstractC2177011A1w
                    /* renamed from: onFontRetrieved */
                    public final void lambda$callbackSuccessAsync$0(final Typeface typeface) {
                        int i7;
                        boolean z4;
                        if (Build.VERSION.SDK_INT >= 28 && (i7 = i5) != -1) {
                            if ((i6 & 2) != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            typeface = Typeface.create(typeface, i7, z4);
                        }
                        C1CMQ c1cmq = this.LIZLLL;
                        WeakReference weakReference2 = weakReference;
                        if (c1cmq.LJIIL) {
                            c1cmq.LJIIJJI = typeface;
                            final TextView textView = (TextView) weakReference2.get();
                            if (textView != null) {
                                if (ViewCompat.isAttachedToWindow(textView)) {
                                    final int i8 = c1cmq.LJIIIZ;
                                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0lPX
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            textView.setTypeface(typeface, i8);
                                        }
                                    });
                                } else {
                                    textView.setTypeface(typeface, c1cmq.LJIIIZ);
                                }
                            }
                        }
                    }
                });
                if (typefaceLIZLLL != null) {
                    if (i >= 28 && this.LJIIJ != -1) {
                        Typeface typefaceCreate = Typeface.create(typefaceLIZLLL, 0);
                        int i7 = this.LJIIJ;
                        if ((this.LJIIIZ & 2) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.LJIIJJI = Typeface.create(typefaceCreate, i7, z2);
                    } else {
                        this.LJIIJJI = typefaceLIZLLL;
                    }
                }
                if (this.LJIIJJI == null) {
                    z = true;
                } else {
                    z = false;
                }
                this.LJIIL = z;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.LJIIJJI == null && (strLJ = tintTypedArray.LJ(i3)) != null) {
            if (Build.VERSION.SDK_INT >= 28 && this.LJIIJ != -1) {
                Typeface typefaceCreate2 = Typeface.create(strLJ, 0);
                int i8 = this.LJIIJ;
                if ((this.LJIIIZ & 2) != 0) {
                    z3 = true;
                }
                this.LJIIJJI = Typeface.create(typefaceCreate2, i8, z3);
                return;
            }
            this.LJIIJJI = Typeface.create(strLJ, this.LJIIIZ);
        }
    }

    public final void LIZLLL(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String strLJ;
        String strLJ2;
        float dimension;
        float fApplyDimension;
        float fApplyDimension2;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        int i2;
        int i3;
        int resourceId;
        Context context = this.LIZ.getContext();
        AppCompatDrawableManager appCompatDrawableManager = AppCompatDrawableManager.get();
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, new int[]{R.attr.textAppearance, R.attr.drawableTop, R.attr.drawableBottom, R.attr.drawableLeft, R.attr.drawableRight, R.attr.drawableStart, R.attr.drawableEnd}, i, 0);
        TextView textView = this.LIZ;
        ViewCompat.saveAttributeDataForStyleable(textView, textView.getContext(), new int[]{R.attr.textAppearance, R.attr.drawableTop, R.attr.drawableBottom, R.attr.drawableLeft, R.attr.drawableRight, R.attr.drawableStart, R.attr.drawableEnd}, attributeSet, tintTypedArrayObtainStyledAttributes.LIZIZ, i, 0);
        int resourceId2 = tintTypedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (tintTypedArrayObtainStyledAttributes.hasValue(3)) {
            this.LIZIZ = LIZJ(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes.getResourceId(3, 0));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(1)) {
            this.LIZJ = LIZJ(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes.getResourceId(1, 0));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(4)) {
            this.LIZLLL = LIZJ(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes.getResourceId(4, 0));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(2)) {
            this.LJ = LIZJ(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        int i4 = Build.VERSION.SDK_INT;
        if (tintTypedArrayObtainStyledAttributes.hasValue(5)) {
            this.LJFF = LIZJ(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes.getResourceId(5, 0));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(6)) {
            this.LJI = LIZJ(context, appCompatDrawableManager, tintTypedArrayObtainStyledAttributes.getResourceId(6, 0));
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        boolean z3 = this.LIZ.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId2 != -1) {
            TintTypedArray tintTypedArrayObtainStyledAttributes2 = TintTypedArray.obtainStyledAttributes(context, resourceId2, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
            if (!z3 && tintTypedArrayObtainStyledAttributes2.hasValue(14)) {
                z = tintTypedArrayObtainStyledAttributes2.getBoolean(14, false);
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
            LJIIIIZZ(context, tintTypedArrayObtainStyledAttributes2);
            if (tintTypedArrayObtainStyledAttributes2.hasValue(15)) {
                strLJ = tintTypedArrayObtainStyledAttributes2.LJ(15);
            } else {
                strLJ = null;
            }
            if (i4 >= 26 && tintTypedArrayObtainStyledAttributes2.hasValue(12)) {
                strLJ2 = tintTypedArrayObtainStyledAttributes2.LJ(12);
            } else {
                strLJ2 = null;
            }
            tintTypedArrayObtainStyledAttributes2.recycle();
        } else {
            z = false;
            z2 = false;
            strLJ = null;
            strLJ2 = null;
        }
        TintTypedArray tintTypedArrayObtainStyledAttributes3 = TintTypedArray.obtainStyledAttributes(context, attributeSet, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a}, i, 0);
        if (!z3 && tintTypedArrayObtainStyledAttributes3.hasValue(14)) {
            z = tintTypedArrayObtainStyledAttributes3.getBoolean(14, false);
            z2 = true;
        }
        if (tintTypedArrayObtainStyledAttributes3.hasValue(15)) {
            strLJ = tintTypedArrayObtainStyledAttributes3.LJ(15);
        }
        if (i4 >= 26) {
            if (tintTypedArrayObtainStyledAttributes3.hasValue(12)) {
                strLJ2 = tintTypedArrayObtainStyledAttributes3.LJ(12);
            }
            if (i4 >= 28 && tintTypedArrayObtainStyledAttributes3.hasValue(0) && tintTypedArrayObtainStyledAttributes3.getDimensionPixelSize(0, -1) == 0) {
                this.LIZ.setTextSize(0, 0.0f);
            }
        }
        LJIIIIZZ(context, tintTypedArrayObtainStyledAttributes3);
        tintTypedArrayObtainStyledAttributes3.recycle();
        if (!z3 && z2) {
            this.LIZ.setAllCaps(z);
        }
        Typeface typeface = this.LJIIJJI;
        if (typeface != null) {
            if (this.LJIIJ == -1) {
                this.LIZ.setTypeface(typeface, this.LJIIIZ);
            } else {
                this.LIZ.setTypeface(typeface);
            }
        }
        if (strLJ2 != null) {
            this.LIZ.setFontVariationSettings(strLJ2);
        }
        if (strLJ != null) {
            if (i4 >= 24) {
                this.LIZ.setTextLocales(LocaleList.forLanguageTags(strLJ));
            } else {
                this.LIZ.setTextLocale(Locale.forLanguageTag(strLJ.substring(0, strLJ.indexOf(44))));
            }
        }
        C2233461CMz c2233461CMz = this.LJIIIIZZ;
        TypedArray typedArrayObtainStyledAttributes = c2233461CMz.LJIIIZ.obtainStyledAttributes(attributeSet, new int[]{R.attr.textAppearance, com.ss.android.ugc.aweme.R.attr.autoSizeMaxTextSize, com.ss.android.ugc.aweme.R.attr.autoSizeMinTextSize, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400c0, com.ss.android.ugc.aweme.R.attr.autoSizeStepGranularity, com.ss.android.ugc.aweme.R.attr.autoSizeTextType, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f04040e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040432, com.ss.android.ugc.aweme.R.attr.__res_0x7f040435, com.ss.android.ugc.aweme.R.attr.__res_0x7f040439, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043f, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04076f, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a}, i, 0);
        TextView textView2 = c2233461CMz.LJIIIIZZ;
        ViewCompat.saveAttributeDataForStyleable(textView2, textView2.getContext(), new int[]{R.attr.textAppearance, com.ss.android.ugc.aweme.R.attr.autoSizeMaxTextSize, com.ss.android.ugc.aweme.R.attr.autoSizeMinTextSize, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400c0, com.ss.android.ugc.aweme.R.attr.autoSizeStepGranularity, com.ss.android.ugc.aweme.R.attr.autoSizeTextType, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f04040e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040432, com.ss.android.ugc.aweme.R.attr.__res_0x7f040435, com.ss.android.ugc.aweme.R.attr.__res_0x7f040439, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043f, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04076f, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a}, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            c2233461CMz.LIZ = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            dimension = typedArrayObtainStyledAttributes.getDimension(4, -1.0f);
        } else {
            dimension = -1.0f;
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            fApplyDimension = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        } else {
            fApplyDimension = -1.0f;
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            fApplyDimension2 = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        } else {
            fApplyDimension2 = -1.0f;
        }
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr = new int[length];
            if (length > 0) {
                int i5 = 0;
                do {
                    iArr[i5] = typedArrayObtainTypedArray.getDimensionPixelSize(i5, -1);
                    i5++;
                } while (i5 < length);
                c2233461CMz.LJFF = C2233461CMz.LIZIZ(iArr);
                c2233461CMz.LJI();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (c2233461CMz.LJII()) {
            if (c2233461CMz.LIZ == 1) {
                if (!c2233461CMz.LJI) {
                    DisplayMetrics displayMetrics = c2233461CMz.LJIIIZ.getResources().getDisplayMetrics();
                    if (fApplyDimension == -1.0f) {
                        i3 = 2;
                        fApplyDimension = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                    } else {
                        i3 = 2;
                    }
                    if (fApplyDimension2 == -1.0f) {
                        fApplyDimension2 = TypedValue.applyDimension(i3, 112.0f, displayMetrics);
                    }
                    if (dimension == -1.0f) {
                        dimension = 1.0f;
                    }
                    c2233461CMz.LJIIIIZZ(fApplyDimension, fApplyDimension2, dimension);
                }
                c2233461CMz.LJFF();
            }
        } else {
            c2233461CMz.LIZ = 0;
        }
        if (AutoSizeableTextView.PLATFORM_SUPPORTS_AUTOSIZE) {
            C2233461CMz c2233461CMz2 = this.LJIIIIZZ;
            if (c2233461CMz2.LIZ != 0) {
                int[] iArr2 = c2233461CMz2.LJFF;
                if (iArr2.length > 0) {
                    if (this.LIZ.getAutoSizeStepGranularity() != -1.0f) {
                        this.LIZ.setAutoSizeTextTypeUniformWithConfiguration(Math.round(this.LJIIIIZZ.LIZLLL), Math.round(this.LJIIIIZZ.LJ), Math.round(this.LJIIIIZZ.LIZJ), 0);
                    } else {
                        this.LIZ.setAutoSizeTextTypeUniformWithPresetSizes(iArr2, 0);
                    }
                }
            }
        }
        TintTypedArray tintTypedArrayObtainStyledAttributes4 = TintTypedArray.obtainStyledAttributes(context, attributeSet, new int[]{R.attr.textAppearance, com.ss.android.ugc.aweme.R.attr.autoSizeMaxTextSize, com.ss.android.ugc.aweme.R.attr.autoSizeMinTextSize, com.ss.android.ugc.aweme.R.attr.__res_0x7f0400c0, com.ss.android.ugc.aweme.R.attr.autoSizeStepGranularity, com.ss.android.ugc.aweme.R.attr.autoSizeTextType, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403f5, com.ss.android.ugc.aweme.R.attr.__res_0x7f04040e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040432, com.ss.android.ugc.aweme.R.attr.__res_0x7f040435, com.ss.android.ugc.aweme.R.attr.__res_0x7f040439, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043e, com.ss.android.ugc.aweme.R.attr.__res_0x7f04043f, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404e6, com.ss.android.ugc.aweme.R.attr.__res_0x7f04067d, com.ss.android.ugc.aweme.R.attr.__res_0x7f04076f, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
        int resourceId3 = tintTypedArrayObtainStyledAttributes4.getResourceId(10, -1);
        if (resourceId3 != -1) {
            drawable = appCompatDrawableManager.getDrawable(context, resourceId3);
        } else {
            drawable = null;
        }
        int resourceId4 = tintTypedArrayObtainStyledAttributes4.getResourceId(13, -1);
        if (resourceId4 != -1) {
            drawable2 = appCompatDrawableManager.getDrawable(context, resourceId4);
        } else {
            drawable2 = null;
        }
        int resourceId5 = tintTypedArrayObtainStyledAttributes4.getResourceId(11, -1);
        if (resourceId5 != -1) {
            drawable3 = appCompatDrawableManager.getDrawable(context, resourceId5);
        } else {
            drawable3 = null;
        }
        int resourceId6 = tintTypedArrayObtainStyledAttributes4.getResourceId(9, -1);
        if (resourceId6 != -1) {
            drawable4 = appCompatDrawableManager.getDrawable(context, resourceId6);
        } else {
            drawable4 = null;
        }
        int resourceId7 = tintTypedArrayObtainStyledAttributes4.getResourceId(6, -1);
        if (resourceId7 != -1) {
            drawable5 = appCompatDrawableManager.getDrawable(context, resourceId7);
        } else {
            drawable5 = null;
        }
        int resourceId8 = tintTypedArrayObtainStyledAttributes4.getResourceId(8, -1);
        if (resourceId8 != -1) {
            drawable6 = appCompatDrawableManager.getDrawable(context, resourceId8);
        } else {
            drawable6 = null;
        }
        if (drawable5 == null && drawable6 == null) {
            if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
                Drawable[] compoundDrawablesRelative = this.LIZ.getCompoundDrawablesRelative();
                Drawable drawable7 = compoundDrawablesRelative[0];
                if (drawable7 == null && compoundDrawablesRelative[2] == null) {
                    Drawable[] compoundDrawables = this.LIZ.getCompoundDrawables();
                    TextView textView3 = this.LIZ;
                    if (drawable == null) {
                        drawable = compoundDrawables[0];
                    }
                    if (drawable2 == null) {
                        drawable2 = compoundDrawables[1];
                    }
                    if (drawable3 == null) {
                        drawable3 = compoundDrawables[2];
                    }
                    if (drawable4 == null) {
                        drawable4 = compoundDrawables[3];
                    }
                    textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                } else {
                    TextView textView4 = this.LIZ;
                    if (drawable2 == null) {
                        drawable2 = compoundDrawablesRelative[1];
                    }
                    Drawable drawable8 = compoundDrawablesRelative[2];
                    if (drawable4 == null) {
                        drawable4 = compoundDrawablesRelative[3];
                    }
                    textView4.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                }
            }
        } else {
            Drawable[] compoundDrawablesRelative2 = this.LIZ.getCompoundDrawablesRelative();
            TextView textView5 = this.LIZ;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative2[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative2[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            textView5.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        }
        if (tintTypedArrayObtainStyledAttributes4.hasValue(7)) {
            TextViewCompat.setCompoundDrawableTintList(this.LIZ, tintTypedArrayObtainStyledAttributes4.getColorStateList(7));
        }
        if (tintTypedArrayObtainStyledAttributes4.hasValue(12)) {
            i2 = -1;
            TextViewCompat.setCompoundDrawableTintMode(this.LIZ, C0XNE.LIZJ(tintTypedArrayObtainStyledAttributes4.getInt(12, -1), null));
        } else {
            i2 = -1;
        }
        int dimensionPixelSize = tintTypedArrayObtainStyledAttributes4.getDimensionPixelSize(16, i2);
        int dimensionPixelSize2 = tintTypedArrayObtainStyledAttributes4.getDimensionPixelSize(17, i2);
        int dimensionPixelSize3 = tintTypedArrayObtainStyledAttributes4.getDimensionPixelSize(18, i2);
        tintTypedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i2) {
            TextViewCompat.setFirstBaselineToTopHeight(this.LIZ, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i2) {
            TextViewCompat.setLastBaselineToBottomHeight(this.LIZ, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i2) {
            TextViewCompat.setLineHeight(this.LIZ, dimensionPixelSize3);
        }
    }

    public static C1CIO LIZJ(Context context, AppCompatDrawableManager appCompatDrawableManager, int i) {
        ColorStateList tintList = appCompatDrawableManager.getTintList(context, i);
        if (tintList != null) {
            C1CIO c1cio = new C1CIO();
            c1cio.LIZLLL = true;
            c1cio.LIZ = tintList;
            return c1cio;
        }
        return null;
    }

    public final void LJFF(int i, int i2, int i3, int i4) {
        C2233461CMz c2233461CMz = this.LJIIIIZZ;
        if (c2233461CMz.LJII()) {
            DisplayMetrics displayMetrics = c2233461CMz.LJIIIZ.getResources().getDisplayMetrics();
            c2233461CMz.LJIIIIZZ(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (c2233461CMz.LJFF()) {
                c2233461CMz.LIZ();
            }
        }
    }
}
