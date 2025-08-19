package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogArrowDirection;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogArrowPosition;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogType;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.legacy.PadBusinessLegacyServiceImpl;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.19fJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21637019fJ {
    public static final /* synthetic */ int LIZ = 0;

    public static PadBubbleDialogAnchorConfig LIZ(View view, PadBubbleDialogArrowDirection padBubbleDialogArrowDirection, PadBubbleDialogArrowPosition padBubbleDialogArrowPosition, Pair pair, boolean z, int i, int i2) {
        float f;
        int i3;
        PadBubbleDialogType dialogType;
        boolean z2;
        float fLJFF;
        FragmentActivity fragmentActivity;
        int i4 = i;
        boolean z3 = z;
        PadBubbleDialogArrowPosition arrowPosition = padBubbleDialogArrowPosition;
        Pair verticalBiasDp = pair;
        PadBubbleDialogArrowDirection arrowDirection = padBubbleDialogArrowDirection;
        if ((i2 & 2) != 0) {
            arrowDirection = PadBubbleDialogArrowDirection.END;
        }
        if ((i2 & 4) != 0) {
            arrowPosition = PadBubbleDialogArrowPosition.CENTER;
        }
        if ((i2 & 8) != 0) {
            f = 40.0f;
        } else {
            f = 0.0f;
        }
        if ((i2 & 16) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        if ((i2 & 64) != 0) {
            dialogType = PadBubbleDialogType.MULTI;
        } else {
            dialogType = null;
        }
        if ((i2 & 128) != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if ((i2 & 256) != 0) {
            verticalBiasDp = new Pair(0, 0);
        }
        if ((i2 & 1024) != 0) {
            z3 = false;
        }
        if ((i2 & 2048) != 0) {
            i4 = -1;
        }
        Intrinsics.checkNotNullParameter(arrowDirection, "arrowDirection");
        Intrinsics.checkNotNullParameter(arrowPosition, "arrowPosition");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        Intrinsics.checkNotNullParameter(verticalBiasDp, "verticalBiasDp");
        if (view == null) {
            return null;
        }
        PadBusinessLegacyServiceImpl.LJIIJ().LIZLLL(view);
        int[] iArr = new int[2];
        if (PadLongPressSpeedExperiment.LIZ().LIZIZ()) {
            C944340aZZ.LIZ(view, iArr);
            fLJFF = 1.0f;
        } else {
            fLJFF = C2265751DfW.LIZIZ.LJFF();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        }
        Pair pair2 = new Pair(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        Pair pair3 = new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(view.getMeasuredWidth() * fLJFF)), Integer.valueOf(MathKt__MathJVMKt.roundToInt(view.getMeasuredHeight() * fLJFF)));
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        Context context = view.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return new PadBubbleDialogAnchorConfig(pair2, pair3, arrowDirection, arrowPosition, f, i3, false, dialogType, z2, verticalBiasDp, iPadMultiScreenDelegate.LJIILL(fragmentActivity, null), z3, i4);
    }
}
