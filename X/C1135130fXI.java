package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fXI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135130fXI {
    public static final C1135130fXI LJI;
    public static final C1135130fXI LJII;
    public final String LIZ;
    public final Float LIZIZ;
    public final String LIZJ;
    public final Float LIZLLL;
    public final Float LJ;
    public final Float LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1135130fXI() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135130fXI)) {
            return false;
        }
        C1135130fXI c1135130fXI = (C1135130fXI) obj;
        return Intrinsics.areEqual(this.LIZ, c1135130fXI.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1135130fXI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1135130fXI.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1135130fXI.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c1135130fXI.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c1135130fXI.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJFF;
        return iHashCode5 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgBackgroundData(solidColorHexString=");
        sb.append(this.LIZ);
        sb.append(", solidAlpha=");
        sb.append(this.LIZIZ);
        sb.append(", strokeColorHexString=");
        sb.append(this.LIZJ);
        sb.append(", strokeAlpha=");
        sb.append(this.LIZLLL);
        sb.append(", strokeWidthDip=");
        sb.append(this.LJ);
        sb.append(", cornerRadiusDip=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(100.0f);
        LJI = new C1135130fXI("#161823", fValueOf, "#FFFFFF", fValueOf, fValueOf, fValueOf2);
        LJII = new C1135130fXI("#FFE3AE", Float.valueOf(1.0f), "#FFFFFF", fValueOf, fValueOf, fValueOf2);
    }

    public final void LIZ(View view) {
        boolean z;
        String str;
        boolean z2;
        float fFloatValue;
        float fFloatValue2;
        int iRoundToInt;
        int iIntValue;
        int iIntValue2;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        Float f;
        Float f2;
        if (view == null) {
            return;
        }
        String str2 = this.LIZ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str3 = "#FFFFFF";
        if (z) {
            str = "#FFFFFF";
        } else {
            str = this.LIZ;
        }
        String str4 = this.LIZ;
        if (str4 != null && str4.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        float fRoundToInt = 0.0f;
        if (!z2 && (f2 = this.LIZIZ) != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        String str5 = this.LIZJ;
        if (str5 != null && str5.length() != 0) {
            str3 = this.LIZJ;
        }
        String str6 = this.LIZJ;
        if (str6 != null && str6.length() != 0 && (f = this.LIZLLL) != null) {
            fFloatValue2 = f.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        Float f3 = this.LJ;
        if (f3 != null && f3.floatValue() > 0.0f) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.LJ.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = 0;
        }
        Float f4 = this.LJFF;
        if (f4 != null && f4.floatValue() > 0.0f) {
            fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.LJFF.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        Integer numLJFF = UIExtKt.LJFF(fFloatValue, str);
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numLJFF2 = UIExtKt.LJFF(fFloatValue2, str3);
        if (numLJFF2 != null) {
            iIntValue2 = numLJFF2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable2 = null;
        if (background != null) {
            drawableMutate = background.mutate();
        } else {
            drawableMutate = null;
        }
        if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawableMutate) != null) {
            gradientDrawable = gradientDrawable2;
        } else {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.setColor(iIntValue);
        gradientDrawable.setStroke(iRoundToInt, iIntValue2);
        gradientDrawable.setCornerRadius(fRoundToInt);
        if (gradientDrawable2 == null) {
            gradientDrawable.setShape(0);
            view.setBackground(gradientDrawable);
        }
    }

    public /* synthetic */ C1135130fXI(String str, Float f, Float f2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : f, null, null, null, (i & 32) != 0 ? null : f2);
    }

    public C1135130fXI(String str, Float f, String str2, Float f2, Float f3, Float f4) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = str2;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
    }
}
