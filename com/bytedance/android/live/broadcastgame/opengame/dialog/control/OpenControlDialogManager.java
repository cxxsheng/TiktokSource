package com.bytedance.android.live.broadcastgame.opengame.dialog.control;

import X.C0ACE;
import X.C1621630sBy;
import X.InterfaceC1466430o9e;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class OpenControlDialogManager {
    public static final Map<Long, String> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(3L, "adult"), TuplesKt.to(2L, "teen_within_regulated_time"), TuplesKt.to(1L, ""));
    public final Context LIZ;
    public InterfaceC1466430o9e LIZIZ;

    public void LIZ() {
        InterfaceC1466430o9e interfaceC1466430o9e = this.LIZIZ;
        if (interfaceC1466430o9e != null) {
            interfaceC1466430o9e.dismiss();
        }
    }

    public void LIZIZ() {
        InterfaceC1466430o9e interfaceC1466430o9e = this.LIZIZ;
        if (interfaceC1466430o9e != null) {
            interfaceC1466430o9e.dismiss();
        }
    }

    public OpenControlDialogManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final void LIZJ(C0ACE popBoxContent, Context context) {
        InterfaceC1466430o9e openControlBottomDialog;
        InterfaceC1466430o9e interfaceC1466430o9e;
        InterfaceC1466430o9e interfaceC1466430o9e2;
        InterfaceC1466430o9e interfaceC1466430o9e3;
        InterfaceC1466430o9e interfaceC1466430o9e4;
        Drawable drawableLJIIJJI;
        InterfaceC1466430o9e interfaceC1466430o9e5;
        Intrinsics.checkNotNullParameter(popBoxContent, "popBoxContent");
        if (context == null) {
            context = this.LIZ;
        }
        Integer num = popBoxContent.a;
        if (num != null && num.intValue() == 4) {
            ToastUtil.centerToast(popBoxContent.d);
        }
        String str = popBoxContent.i;
        if (str != null && str.length() > 0) {
            ToastUtil.centerToast(str);
        }
        Integer num2 = popBoxContent.a;
        if (num2 != null) {
            if (num2.intValue() == 3) {
                openControlBottomDialog = new OpenControlCenterDialog(context);
            } else if (num2.intValue() != 2) {
                return;
            } else {
                openControlBottomDialog = new OpenControlBottomDialog(context);
            }
            this.LIZIZ = openControlBottomDialog;
            Integer num3 = popBoxContent.b;
            if (num3 != null) {
                if (num3.intValue() == 2) {
                    drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086aa4);
                } else if (num3.intValue() == 3) {
                    drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086c66);
                } else if (num3.intValue() == 4) {
                    drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086c68);
                }
                if (drawableLJIIJJI != null && (interfaceC1466430o9e5 = this.LIZIZ) != null) {
                    interfaceC1466430o9e5.setIcon(drawableLJIIJJI);
                }
            }
            String str2 = popBoxContent.c;
            if (str2 != null && (interfaceC1466430o9e4 = this.LIZIZ) != null) {
                interfaceC1466430o9e4.setTitle(str2);
            }
            String str3 = popBoxContent.d;
            if (str3 != null && (interfaceC1466430o9e3 = this.LIZIZ) != null) {
                interfaceC1466430o9e3.setContent(str3);
            }
            String str4 = popBoxContent.e;
            if (str4 != null && str4.length() > 0 && (interfaceC1466430o9e2 = this.LIZIZ) != null) {
                interfaceC1466430o9e2.setJumpLink(str4);
            }
            Integer num4 = popBoxContent.f;
            if (num4 != null && num4.intValue() > 0) {
                int iIntValue = num4.intValue();
                InterfaceC1466430o9e interfaceC1466430o9e6 = this.LIZIZ;
                if (interfaceC1466430o9e6 != null) {
                    interfaceC1466430o9e6.setCountDown(iIntValue, new ALambdaS861S0100000_30(this, 356));
                }
            }
            String str5 = popBoxContent.g;
            if (str5 != null && (interfaceC1466430o9e = this.LIZIZ) != null) {
                interfaceC1466430o9e.setBtnDesc(str5);
            }
            InterfaceC1466430o9e interfaceC1466430o9e7 = this.LIZIZ;
            if (interfaceC1466430o9e7 != null) {
                interfaceC1466430o9e7.setBtnClickListener(new ALambdaS861S0100000_30(this, 357));
            }
            InterfaceC1466430o9e interfaceC1466430o9e8 = this.LIZIZ;
            if (interfaceC1466430o9e8 != null) {
                interfaceC1466430o9e8.show();
            }
        }
    }
}
