package com.bytedance.android.ec.yata.view.render.controller.common;

import X.C0E77;
import X.InterfaceC1829780xbh;
import X.InterfaceC1829970xc0;
import android.view.View;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class YataViewHolder implements InterfaceC1829780xbh {
    public final InterfaceC1829970xc0 LIZ;
    public final C0E77 LIZIZ;

    @Override // X.InterfaceC1829780xbh
    public final C0E77 LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1829780xbh
    public final View LIZ() {
        return this.LIZ.LIZLLL(this.LIZIZ);
    }

    @Override // X.InterfaceC1829780xbh
    public final int LIZIZ() {
        return this.LIZ.LIZIZ(this.LIZIZ);
    }

    @Override // X.InterfaceC1829780xbh
    public final void LIZLLL(View view) {
        if (view == null) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS334S0000000_36 aFLambdaS334S0000000_36 = AFLambdaS334S0000000_36.get$arr$(4);
            yaTaLog.getClass();
            YaTaLog.LIZJ("YataViewHolder", aFLambdaS334S0000000_36);
            return;
        }
        this.LIZ.LJI(view, this.LIZIZ);
    }

    public YataViewHolder(InterfaceC1829970xc0 interfaceC1829970xc0, C0E77 c0e77) {
        this.LIZ = interfaceC1829970xc0;
        this.LIZIZ = c0e77;
    }
}
