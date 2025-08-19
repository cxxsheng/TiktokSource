package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.05Bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1353305Bg {
    public static final int LIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(480);
    public static final int LIZIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(320);
    public static final int LIZJ = (int) UtilityKotlinExtentionsKt.LJIIIZ(38);
    public static final int LIZLLL = R.drawable.__res_0x7f086145;
    public static final int LJ = R.drawable.__res_0x7f086147;
    public static final int LJFF = R.drawable.__res_0x7f086146;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(com.bytedance.android.livesdk.chatroom.RoomContext r5) {
        /*
            r4 = 0
            if (r5 != 0) goto L11
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r5 = X.C04YG.LIZLLL(r3, r4, r1, r0)
            if (r5 != 0) goto L11
            int r0 = X.C1353305Bg.LIZ
            return r0
        L11:
            X.06ep r0 = r5.Im1()
            java.lang.Object r0 = r0.getValue()
            X.04a2 r0 = (X.InterfaceC1163104a2) r0
            if (r0 == 0) goto L65
            android.graphics.Rect r4 = r0.LIZJ()
            if (r4 == 0) goto L65
            X.06ep r0 = r5.Im1()
            java.lang.Object r0 = r0.getValue()
            X.04a2 r0 = (X.InterfaceC1163104a2) r0
            if (r0 == 0) goto L65
            android.graphics.Rect r3 = r0.LIZ()
            if (r3 == 0) goto L65
            int r1 = r4.height()
            int r0 = r4.width()
            if (r1 >= r0) goto L81
            r2 = 1
        L40:
            boolean r1 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJIIL()
            if (r1 != 0) goto L70
            if (r2 == 0) goto L65
            int r1 = r3.bottom
            int r0 = r4.bottom
            int r1 = r1 - r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
        L55:
            if (r2 == 0) goto L65
            int r1 = r2.intValue()
            int r0 = X.C1353305Bg.LIZIZ
            if (r1 >= r0) goto L6b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 != 0) goto L6b
        L65:
            int r0 = X.C1353305Bg.LIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L6b:
            int r0 = r2.intValue()
            return r0
        L70:
            if (r0 != 0) goto L65
            if (r2 == 0) goto L65
            int r1 = r3.bottom
            int r0 = r4.bottom
            int r1 = r1 - r0
            int r0 = X.C1353305Bg.LIZJ
            int r1 = r1 - r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            goto L55
        L81:
            r2 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1353305Bg.LIZIZ(com.bytedance.android.livesdk.chatroom.RoomContext):int");
    }

    public static void LIZ(Window window, View view, RoomContext roomContext) {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        boolean z;
        int i;
        Rect rectLIZJ;
        if (window != null) {
            if (!PadConfigUtils.LIZJ()) {
                int iLJIL = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                if (iLJIL == 0) {
                    iLJIL = -1;
                }
                window.setLayout(-1, iLJIL);
            }
            window.setBackgroundDrawableResource(R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.alpha = 1.0f;
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
        int iLIZIZ = LIZIZ(roomContext);
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            if (roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) {
                i = LJ;
            } else {
                boolean zLIZJ = PadConfigUtils.LIZJ();
                InterfaceC1163104a2 value = roomContext.Im1().getValue();
                if (value != null && (rectLIZJ = value.LIZJ()) != null && rectLIZJ.height() < rectLIZJ.width()) {
                    z = true;
                } else {
                    z = false;
                }
                if (zLIZJ) {
                    i = LIZLLL;
                } else if (z) {
                    i = LJFF;
                } else {
                    i = LJ;
                }
            }
            view.setBackgroundResource(i);
        }
        if (!PadConfigUtils.LIZJ() && window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null) {
            LayoutParamExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, iLIZIZ);
        }
    }
}
