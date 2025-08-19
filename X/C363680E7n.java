package X;

import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0E7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363680E7n {
    public final List<View> LIZ = new ArrayList();
    public final Map<View, C0E77> LIZIZ = new LinkedHashMap();
    public final YaTaInstance LIZJ;

    public C363680E7n(YaTaInstance yaTaInstance) {
        this.LIZJ = yaTaInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r11, java.lang.String r12) {
        /*
            r10 = this;
            com.bytedance.android.ec.yata.YaTaInstance r1 = r10.LIZJ
            X.0E7p r0 = r1.LJIILJJIL
            boolean r0 = r0.LJIIIIZZ
            r3 = r12
            r2 = r11
            if (r0 == 0) goto L22
            X.0E63 r0 = X.C0E62.LIZIZ
            java.lang.String r4 = "AutoExposure"
            r5 = 0
            r8 = 1
            r9 = 352(0x160, float:4.93E-43)
            r6 = r5
            r7 = r5
            X.0E6k r1 = X.C0E63.LIZIZ(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            com.bytedance.android.ec.yata.YaTaInstance r0 = r10.LIZJ
            com.bytedance.android.ec.yata.event.common.AbsYataEventCenter r0 = r0.LJIIJJI()
            r0.LJII(r1)
            return
        L22:
            X.0E63 r0 = X.C0E62.LIZIZ
            java.lang.String r4 = "AutoExposure"
            r5 = 0
            r8 = 0
            r9 = 480(0x1e0, float:6.73E-43)
            r6 = r5
            r7 = r5
            X.0E6k r4 = X.C0E63.LIZIZ(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            com.bytedance.android.ec.yata.YaTaInstance r0 = r10.LIZJ
            com.bytedance.android.ec.yata.event.common.AbsYataEventCenter r0 = r0.LJIIJJI()
            X.1GLU r3 = r0.LJI()
            if (r3 == 0) goto L6a
            X.0E68 r2 = new X.0E68
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "UUID.randomUUID().toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            r2.<init>(r1, r4)
            X.0DvD r0 = r3.LIZ(r2)
            if (r0 == 0) goto L6a
        L54:
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L70
            com.bytedance.android.ec.yata.common.log.YaTaLog r2 = com.bytedance.android.ec.yata.common.log.YaTaLog.INSTANCE
            kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 110(0x6e, float:1.54E-43)
            r1.<init>(r4, r0)
            r2.getClass()
            java.lang.String r0 = "AutoExposureActionHelper"
            com.bytedance.android.ec.yata.common.log.YaTaLog.LJI(r0, r1)
            return
        L6a:
            X.0DvD r0 = new X.0DvD
            r0.<init>(r8)
            goto L54
        L70:
            com.bytedance.android.ec.yata.YaTaInstance r0 = r10.LIZJ
            android.os.Handler r1 = r0.LJIILIIL()
            X.0E7q r0 = new X.0E7q
            r0.<init>()
            r1.post(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C363680E7n.LIZ(android.view.View, java.lang.String):void");
    }
}
