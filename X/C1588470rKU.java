package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588470rKU {
    public static final int LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F000000");
    public static final int LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4C000000");

    public static InterfaceC1591810rPs LIZLLL() {
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null) {
            return null;
        }
        return iRoomContextService.getRoomDataContext(null, 0L);
    }

    public static boolean LJ() {
        Boolean boolLJJJJZI;
        InterfaceC1591810rPs interfaceC1591810rPsLIZLLL = LIZLLL();
        if (interfaceC1591810rPsLIZLLL != null && (boolLJJJJZI = interfaceC1591810rPsLIZLLL.LJJJJZI()) != null) {
            return boolLJJJJZI.booleanValue();
        }
        return true;
    }

    @JvmStatic
    public static final float LIZIZ(InterfaceC1588880rL9 interfaceC1588880rL9) {
        C1588990rLK c1588990rLKLLJI;
        if (interfaceC1588880rL9 != null && (c1588990rLKLLJI = interfaceC1588880rL9.LLJI()) != null) {
            return c1588990rLKLLJI.LJIIIIZZ;
        }
        return 1.0f;
    }

    public static C1587540rIz LIZJ(InterfaceC1588880rL9 textMessageConfig, AbstractC1586930rI0 messageModel) {
        C1588480rKV c1588480rKVLLJJI;
        Intrinsics.checkNotNullParameter(textMessageConfig, "textMessageConfig");
        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
        if (LJ()) {
            c1588480rKVLLJJI = textMessageConfig.LLJJ();
        } else {
            c1588480rKVLLJJI = textMessageConfig.LLJJI();
        }
        c1588480rKVLLJJI.getClass();
        C1587540rIz c1587540rIz = messageModel.LJIIJJI().LIZ.LIZIZ;
        if (c1587540rIz == null) {
            int iLIZJ = C1303410jui.LIZJ();
            return new C1587530rIy(iLIZJ, iLIZJ);
        }
        return c1587540rIz;
    }

    @JvmStatic
    public static final void LJFF(int i, View backgroundView) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(backgroundView, "backgroundView");
        Drawable background = backgroundView.getBackground();
        if (!(background instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background) == null) {
            backgroundView.setBackgroundResource(R.drawable.__res_0x7f08637b);
            Drawable background2 = backgroundView.getBackground();
            if (!(background2 instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background2) == null) {
                return;
            }
        }
        gradientDrawable.setColor(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
    
        if (r5 != false) goto L34;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZ(boolean r5, X.AbstractC1587520rIx r6, X.InterfaceC1588880rL9 r7) {
        /*
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.IPublicScreenService> r0 = com.bytedance.android.livesdk.interactivity.api.IPublicScreenService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.interactivity.api.IPublicScreenService r0 = (com.bytedance.android.livesdk.interactivity.api.IPublicScreenService) r0
            if (r0 == 0) goto L15
            java.lang.Integer r0 = r0.getVSMessageBackgroundColor()
            if (r0 == 0) goto L15
            int r0 = r0.intValue()
            return r0
        L15:
            if (r6 == 0) goto L38
            java.lang.String r0 = r6.LJIIIZ()
            if (r0 == 0) goto L38
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> L2c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L2c
            if (r0 == 0) goto L38
            int r0 = r0.intValue()
            return r0
        L2c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.int.api.pub.ut.mes44"
            java.lang.String r0 = "gmebacol"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L38:
            if (r7 == 0) goto L61
            boolean r0 = LJ()
            if (r0 == 0) goto L5c
            X.0rKV r1 = r7.LLJJ()
        L44:
            if (r1 == 0) goto L61
            if (r5 != 0) goto L55
            boolean r0 = r1.LJ
            if (r0 == 0) goto L66
            java.lang.Integer r0 = r1.LJI
        L4e:
            if (r0 == 0) goto L61
            int r0 = r0.intValue()
            return r0
        L55:
            boolean r0 = r1.LJFF
            if (r0 == 0) goto L63
            java.lang.Integer r0 = r1.LJII
            goto L4e
        L5c:
            X.0rKV r1 = r7.LLJJI()
            goto L44
        L61:
            if (r5 == 0) goto L66
        L63:
            int r0 = X.C1588470rKU.LIZ
            return r0
        L66:
            int r0 = X.C1588470rKU.LIZIZ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1588470rKU.LIZ(boolean, X.0rIx, X.0rL9):int");
    }
}
