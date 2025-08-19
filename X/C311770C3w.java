package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311770C3w {
    @JvmStatic
    public static boolean LIZIZ(ILinkPlayerInfoBridge info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return !info.isLinkRoomUser();
    }

    @JvmStatic
    public static boolean LIZ(int i, Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return !C311630C3i.LIZIZ(iIntValue, i);
    }

    public static void LIZLLL(int i, int i2, Object layer) {
        AbstractC663290PtE abstractC663290PtE;
        View viewLJIIJJI;
        ConstraintLayout.LayoutParams layoutParams;
        View viewLJIIJJI2;
        ConstraintLayout.LayoutParams layoutParams2;
        TextView textView;
        int i3;
        Intrinsics.checkNotNullParameter(layer, "layer");
        ViewGroup.LayoutParams layoutParams3 = null;
        if (!(layer instanceof C664690PvU) && !(layer instanceof C664700PvV)) {
            if (layer instanceof C664490PvA) {
                View viewLJIIJJI3 = ((AbstractC663290PtE) layer).LJIIJJI(R.id._1bo_res_0x7f0ab204);
                if (viewLJIIJJI3 != null) {
                    viewLJIIJJI3.setAlpha(0.0f);
                    return;
                }
                return;
            }
            if (!(layer instanceof C666550PyU)) {
                return;
            }
            AbstractC663290PtE abstractC663290PtE2 = (AbstractC663290PtE) layer;
            View viewLJIIJJI4 = abstractC663290PtE2.LJIIJJI(R.id._1bo_res_0x7f0ab204);
            if (viewLJIIJJI4 != null) {
                viewLJIIJJI4.setAlpha(0.0f);
            }
            View viewLJIIJJI5 = abstractC663290PtE2.LJIIJJI(R.id._0___res_0x7f0ab153);
            if (!(viewLJIIJJI5 instanceof TextView) || (textView = (TextView) viewLJIIJJI5) == null) {
                return;
            }
            if (i2 == 51) {
                i3 = (i % 2) + ((i / 4) * 2);
            } else {
                i3 = i % 6;
            }
            textView.setText(String.valueOf(i3 + 1));
            return;
        }
        if (layer instanceof AbstractC663290PtE) {
            abstractC663290PtE = (AbstractC663290PtE) layer;
        } else {
            abstractC663290PtE = null;
        }
        if (!LIZ(i2, Integer.valueOf(i))) {
            if (abstractC663290PtE != null) {
                viewLJIIJJI2 = abstractC663290PtE.LJIIJJI(R.id._0_8_res_0x7f0ab178);
                if (viewLJIIJJI2 != null) {
                    layoutParams3 = viewLJIIJJI2.getLayoutParams();
                }
            } else {
                viewLJIIJJI2 = null;
            }
            if (!(layoutParams3 instanceof ConstraintLayout.LayoutParams) || (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) == null) {
                return;
            }
            layoutParams2.leftToLeft = -1;
            layoutParams2.rightToRight = 0;
            if (viewLJIIJJI2 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJJI2, layoutParams2);
            return;
        }
        if (abstractC663290PtE != null) {
            viewLJIIJJI = abstractC663290PtE.LJIIJJI(R.id._0_8_res_0x7f0ab178);
            if (viewLJIIJJI != null) {
                layoutParams3 = viewLJIIJJI.getLayoutParams();
            }
        } else {
            viewLJIIJJI = null;
        }
        if (!(layoutParams3 instanceof ConstraintLayout.LayoutParams) || (layoutParams = (ConstraintLayout.LayoutParams) layoutParams3) == null) {
            return;
        }
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = -1;
        if (viewLJIIJJI == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJJI, layoutParams);
    }
}
