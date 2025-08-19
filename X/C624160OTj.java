package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624160OTj {
    public static final void LIZ(View view, C624170OTk c624170OTk) {
        ConstraintLayout.LayoutParams layoutParams;
        boolean z;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        int iIntValue10;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (c624170OTk == null) {
            view.setVisibility(8);
            return;
        }
        Integer num = c624170OTk.LJIILL;
        if (num != null) {
            view.setPadding(UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(num.intValue())), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        }
        Integer num2 = c624170OTk.LJII;
        if (num2 != null) {
            view.setPadding(view.getPaddingLeft(), UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(num2.intValue())), view.getPaddingRight(), view.getPaddingBottom());
        }
        Integer num3 = c624170OTk.LJIJI;
        if (num3 != null) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(num3.intValue())), view.getPaddingBottom());
        }
        Integer num4 = c624170OTk.LJIIJJI;
        if (num4 != null) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(num4.intValue())));
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            Integer num5 = c624170OTk.LIZ;
            if (num5 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(num5.intValue()));
            }
            Integer num6 = c624170OTk.LIZIZ;
            if (num6 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(num6.intValue()));
            }
            Integer num7 = c624170OTk.LIZJ;
            boolean z2 = true;
            int iIntValue11 = 0;
            if (num7 != null) {
                int iIntValue12 = num7.intValue();
                layoutParams.leftToLeft = iIntValue12;
                layoutParams.rightToRight = iIntValue12;
                z = true;
            } else {
                z = false;
            }
            Integer num8 = c624170OTk.LIZLLL;
            if (num8 != null) {
                int iIntValue13 = num8.intValue();
                layoutParams.topToTop = iIntValue13;
                layoutParams.bottomToBottom = iIntValue13;
            } else {
                z2 = false;
            }
            int iIntValue14 = -1;
            if (!z2) {
                Integer num9 = c624170OTk.LJ;
                if (num9 != null) {
                    iIntValue9 = num9.intValue();
                } else {
                    iIntValue9 = -1;
                }
                layoutParams.topToTop = iIntValue9;
                Integer num10 = c624170OTk.LJFF;
                if (num10 != null) {
                    iIntValue10 = num10.intValue();
                } else {
                    iIntValue10 = -1;
                }
                layoutParams.topToBottom = iIntValue10;
            }
            Integer num11 = c624170OTk.LJI;
            if (num11 != null) {
                iIntValue = num11.intValue();
            } else {
                iIntValue = 0;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue));
            if (!z2) {
                Integer num12 = c624170OTk.LJIIIIZZ;
                if (num12 != null) {
                    iIntValue7 = num12.intValue();
                } else {
                    iIntValue7 = -1;
                }
                layoutParams.bottomToTop = iIntValue7;
                Integer num13 = c624170OTk.LJIIIZ;
                if (num13 != null) {
                    iIntValue8 = num13.intValue();
                } else {
                    iIntValue8 = -1;
                }
                layoutParams.bottomToBottom = iIntValue8;
            }
            Integer num14 = c624170OTk.LJIIJ;
            if (num14 != null) {
                iIntValue2 = num14.intValue();
            } else {
                iIntValue2 = 0;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue2));
            if (!z) {
                Integer num15 = c624170OTk.LJIIL;
                if (num15 != null) {
                    iIntValue5 = num15.intValue();
                } else {
                    iIntValue5 = -1;
                }
                layoutParams.leftToLeft = iIntValue5;
                Integer num16 = c624170OTk.LJIILIIL;
                if (num16 != null) {
                    iIntValue6 = num16.intValue();
                } else {
                    iIntValue6 = -1;
                }
                layoutParams.leftToRight = iIntValue6;
            }
            Integer num17 = c624170OTk.LJIILJJIL;
            if (num17 != null) {
                iIntValue3 = num17.intValue();
            } else {
                iIntValue3 = 0;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue3));
            if (!z) {
                Integer num18 = c624170OTk.LJIILLIIL;
                if (num18 != null) {
                    iIntValue4 = num18.intValue();
                } else {
                    iIntValue4 = -1;
                }
                layoutParams.rightToLeft = iIntValue4;
                Integer num19 = c624170OTk.LJIIZILJ;
                if (num19 != null) {
                    iIntValue14 = num19.intValue();
                }
                layoutParams.rightToRight = iIntValue14;
            }
            Integer num20 = c624170OTk.LJIJ;
            if (num20 != null) {
                iIntValue11 = num20.intValue();
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue11));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
