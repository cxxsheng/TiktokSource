package X;

import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19304310Xm {
    public WeakReference<PopupWindow> LIZ;

    public void LIZIZ(Activity activity, View anchorView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        LIZJ(activity, anchorView, AFLambdaS336S0000000_38.get$arr$(289), AFLambdaS336S0000000_38.get$arr$(290));
    }

    public static int LIZ(int i, View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        int iDp2px = UnitUtils.dp2px(12.0d);
        int width = anchorView.getWidth();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
        int i2 = iArr[0] + (width / 2);
        int screenWidth = UIUtils.getScreenWidth(anchorView.getContext()) - i2;
        int i3 = i / 2;
        int i4 = iDp2px + i3;
        if (i4 > i2) {
            return i4 - i2;
        }
        if (i4 <= screenWidth) {
            return 0;
        }
        return (screenWidth - iDp2px) - i3;
    }

    public final void LIZJ(Activity activity, View anchorView, Function0 function0, Function0 function02) {
        PopupWindow popupWindow;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        WeakReference<PopupWindow> weakReference = this.LIZ;
        if (weakReference != null && (popupWindow = weakReference.get()) != null && popupWindow.isShowing()) {
            return;
        }
        final ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(this, (C19304310Xm) function02, (Function0<Unit>) 39);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0601d2);
        BubblePopupWindow bubblePopupWindow = new BubblePopupWindow(activity, true);
        bubblePopupWindow.LJIIJJI(R.string.__res_0x7f118418);
        bubblePopupWindow.LIZJ.setTextSize(1, 13);
        bubblePopupWindow.LJIILJJIL(UnitUtils.dp2px(181.0d), UnitUtils.dp2px(50.0d));
        int iLIZ = LIZ(UnitUtils.dp2px(181.0d), anchorView);
        bubblePopupWindow.LJI = iLIZ;
        bubblePopupWindow.LJIIJ = -iLIZ;
        bubblePopupWindow.LJIIJJI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        BubbleLayout bubbleLayout = bubblePopupWindow.LIZ;
        if (bubbleLayout != null) {
            bubbleLayout.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        bubblePopupWindow.LJIIZILJ = 200L;
        bubblePopupWindow.LJIILIIL(false);
        bubblePopupWindow.LJIJ = 200L;
        bubblePopupWindow.LJIILJJIL = 0L;
        bubblePopupWindow.setOutsideTouchable(true);
        bubblePopupWindow.setFocusable(true);
        bubblePopupWindow.setClippingEnabled(true);
        bubblePopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener(aLambdaS563S0200000_38) { // from class: X.10Xn
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS563S0200000_38, "function");
                this.a = aLambdaS563S0200000_38;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final /* synthetic */ void onDismiss() {
                this.a.invoke();
            }
        });
        bubblePopupWindow.LJIILLIIL(0.0f, 80, anchorView, true, false);
        if (!bubblePopupWindow.isShowing()) {
            return;
        }
        this.LIZ = new WeakReference<>(bubblePopupWindow);
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
