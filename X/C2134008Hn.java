package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.08Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2134008Hn implements InterfaceC669630Q8g {
    public final ViewGroup LIZ;
    public ViewGroup.LayoutParams LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public Float LJ;
    public Float LJFF;
    public Float LJI;
    public Integer LJII;

    @Override // X.InterfaceC669630Q8g
    public final Integer getHeight() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            return Integer.valueOf(viewGroup.getHeight());
        }
        return null;
    }

    @Override // X.InterfaceC669630Q8g
    public final ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            return viewGroup.getLayoutParams();
        }
        return null;
    }

    @Override // X.InterfaceC669630Q8g
    public final Integer getWidth() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            return Integer.valueOf(viewGroup.getWidth());
        }
        return null;
    }

    public final void LIZIZ() {
        ViewGroup.LayoutParams layoutParams;
        Integer numValueOf;
        Integer numValueOf2;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        ALogger.i("LivePreviewPlayerContainerAbility", "init player container ability");
        ViewGroup viewGroup = this.LIZ;
        Integer numValueOf3 = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        this.LIZIZ = layoutParams;
        ViewGroup viewGroup2 = this.LIZ;
        if (viewGroup2 != null) {
            numValueOf = Integer.valueOf(viewGroup2.getTop());
        } else {
            numValueOf = null;
        }
        this.LIZJ = numValueOf;
        ViewGroup viewGroup3 = this.LIZ;
        if (viewGroup3 != null) {
            numValueOf2 = Integer.valueOf(viewGroup3.getLeft());
        } else {
            numValueOf2 = null;
        }
        this.LIZLLL = numValueOf2;
        ViewGroup viewGroup4 = this.LIZ;
        if (viewGroup4 != null) {
            fValueOf = Float.valueOf(viewGroup4.getTranslationX());
        } else {
            fValueOf = null;
        }
        this.LJ = fValueOf;
        ViewGroup viewGroup5 = this.LIZ;
        if (viewGroup5 != null) {
            fValueOf2 = Float.valueOf(viewGroup5.getTranslationY());
        } else {
            fValueOf2 = null;
        }
        this.LJFF = fValueOf2;
        ViewGroup viewGroup6 = this.LIZ;
        if (viewGroup6 != null) {
            fValueOf3 = Float.valueOf(viewGroup6.getAlpha());
        } else {
            fValueOf3 = null;
        }
        this.LJI = fValueOf3;
        ViewGroup viewGroup7 = this.LIZ;
        if (viewGroup7 != null) {
            numValueOf3 = Integer.valueOf(viewGroup7.getVisibility());
        }
        this.LJII = numValueOf3;
    }

    public final void LIZJ() {
        ViewGroup viewGroup;
        ALogger.i("LivePreviewPlayerContainerAbility", "reset player container ability");
        ViewGroup.LayoutParams layoutParams = this.LIZIZ;
        if (layoutParams != null && (viewGroup = this.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
        Integer num = this.LIZJ;
        if (num != null) {
            int iIntValue = num.intValue();
            ViewGroup viewGroup2 = this.LIZ;
            if (viewGroup2 != null) {
                viewGroup2.setTop(iIntValue);
            }
        }
        Integer num2 = this.LIZLLL;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            ViewGroup viewGroup3 = this.LIZ;
            if (viewGroup3 != null) {
                viewGroup3.setLeft(iIntValue2);
            }
        }
        Float f = this.LJFF;
        if (f != null) {
            float fFloatValue = f.floatValue();
            ViewGroup viewGroup4 = this.LIZ;
            if (viewGroup4 != null) {
                viewGroup4.setTranslationY(fFloatValue);
            }
        }
        Float f2 = this.LJ;
        if (f2 != null) {
            float fFloatValue2 = f2.floatValue();
            ViewGroup viewGroup5 = this.LIZ;
            if (viewGroup5 != null) {
                viewGroup5.setTranslationX(fFloatValue2);
            }
        }
        Float f3 = this.LJI;
        if (f3 != null) {
            float fFloatValue3 = f3.floatValue();
            ViewGroup viewGroup6 = this.LIZ;
            if (viewGroup6 != null) {
                viewGroup6.setAlpha(fFloatValue3);
            }
        }
        Integer num3 = this.LJII;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            ViewGroup viewGroup7 = this.LIZ;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(iIntValue3);
            }
        }
    }

    public C2134008Hn(ViewGroup viewGroup) {
        this.LIZ = viewGroup;
    }

    @Override // X.InterfaceC669630Q8g
    public final void LIZ(Float f) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("translationY change: ");
        if (f != null) {
            string = f.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALogger.i("LivePreviewPlayerContainerAbility", StringBuilderCache.release(sb));
        if (f != null) {
            float fFloatValue = f.floatValue();
            ViewGroup viewGroup = this.LIZ;
            if (viewGroup != null) {
                viewGroup.setTranslationY(fFloatValue);
            }
        }
    }

    @Override // X.InterfaceC669630Q8g
    public final void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("layoutParams change: ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("width = ");
        sb2.append(Integer.valueOf(layoutParams.width));
        sb2.append("、height = ");
        sb2.append(Integer.valueOf(layoutParams.height));
        sb.append(StringBuilderCache.release(sb2));
        ALogger.i("LivePreviewPlayerContainerAbility", StringBuilderCache.release(sb));
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }
}
