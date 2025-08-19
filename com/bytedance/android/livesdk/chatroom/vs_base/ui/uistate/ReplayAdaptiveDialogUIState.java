package com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate;

import X.AbstractC1711206gF;
import X.C1621630sBy;
import X.C1711106gE;
import X.C1740006kt;
import X.C847640X6x;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayAdaptiveDialogUIState extends AbstractC1711206gF {
    public Function0<Integer> LIZJ = AFLambdaS299S0000000_3.get$arr$(246);

    public final void LJIILL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (LJIIIIZZ() && LJ()) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI(key);
        }
    }

    public final void LJIJ(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        contentView.getLayoutParams().height = UtilityKotlinExtentionsKt.LIZJ(LJIILLIIL(this.LIZJ.invoke()));
        if (!LJII() && LJIIJJI()) {
            contentView.getLayoutParams().width = C847640X6x.LJII();
        }
    }

    public final int LJIILLIIL(Integer num) {
        int iIntValue;
        if (LJIIL()) {
            if (PadConfigUtils.LIZJ()) {
                return 618;
            }
            return 494;
        }
        if (LJ()) {
            return (int) UtilityKotlinExtentionsKt.LIZLLL(C847640X6x.LJII());
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = (int) (C1621630sBy.LJIIJ().heightPixels * 0.7d);
        }
        if (LJIIJJI() && LJII()) {
            iIntValue -= C1711106gE.LIZIZ * 2;
        } else if (LJIIJ()) {
            iIntValue = C1711106gE.LIZJ;
        }
        int iLJJIJ = ((int) C1621630sBy.LJJIJ(iIntValue)) + 1;
        if (iLJJIJ > 700) {
            if (LJIIJJI()) {
                return 700 - ((int) UtilityKotlinExtentionsKt.LIZLLL(C1711106gE.LIZIZ));
            }
            return 700;
        }
        return iLJJIJ;
    }

    public final int LJIJJ(Context context) {
        boolean zLJIILLIIL = ReplayStatusBarUIState.LJIILLIIL((FragmentActivity) context, LIZ().LJFF(ReplayStatusBarUIState.class).LJ());
        if (LJIIIZ()) {
            if (zLJIILLIIL) {
                if (LJII()) {
                    return R.style.__res_0x7f120c8a;
                }
                return R.style.__res_0x7f120c8b;
            }
            if (LJII()) {
                return R.style.__res_0x7f120c89;
            }
            return R.style.__res_0x7f120c86;
        }
        if (zLJIILLIIL) {
            return R.style.__res_0x7f120c88;
        }
        return R.style.__res_0x7f120c87;
    }

    public final void LJIJI(final Dialog dialog, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        final C1740006kt c1740006kt = (C1740006kt) LIZ().LJFF(C1740006kt.class);
        c1740006kt.LJIIZILJ(dialog);
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.06gD
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                c1740006kt.LJIIZILJ(dialog);
                Window window = dialog.getWindow();
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
                }
            }
        });
        if (view != null) {
            LJIJ(view);
        }
        Window window = dialog.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.invalidate();
        }
    }
}
