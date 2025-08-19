package com.bytedance.android.ec.yata.view.render.delegate;

import X.C0E77;
import X.C1830060xc9;
import X.C363290E6a;
import X.InterfaceC1830010xc4;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes31.dex */
public final class EmptyViewRenderDelegate implements InterfaceC1830010xc4 {
    public final YaTaInstance LIZ;

    @Override // X.InterfaceC1830010xc4
    public final void LIZ() {
    }

    @Override // X.InterfaceC1830010xc4
    public final void destroy() {
    }

    public EmptyViewRenderDelegate(YaTaInstance yaTaInstance) {
        this.LIZ = yaTaInstance;
    }

    @Override // X.InterfaceC1830010xc4
    public final int LIZJ(C363290E6a c363290E6a) {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        AFLambdaS334S0000000_36 aFLambdaS334S0000000_36 = AFLambdaS334S0000000_36.get$arr$(20);
        yaTaLog.getClass();
        YaTaLog.LIZJ("EmptyViewRenderDelegate", aFLambdaS334S0000000_36);
        return -1;
    }

    @Override // X.InterfaceC1830010xc4
    public final void LIZIZ(View view, C0E77 c0e77) {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        AFLambdaS334S0000000_36 aFLambdaS334S0000000_36 = AFLambdaS334S0000000_36.get$arr$(21);
        yaTaLog.getClass();
        YaTaLog.LIZJ("EmptyViewRenderDelegate", aFLambdaS334S0000000_36);
    }

    @Override // X.InterfaceC1830010xc4
    public final View LIZLLL(C0E77 c0e77, C1830060xc9 c1830060xc9) {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(c0e77, 112);
        yaTaLog.getClass();
        YaTaLog.LIZJ("EmptyViewRenderDelegate", aLambdaS838S0100000_7);
        Space space = new Space(this.LIZ.LJI());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, new ViewGroup.LayoutParams(-2, 0));
        return space;
    }
}
