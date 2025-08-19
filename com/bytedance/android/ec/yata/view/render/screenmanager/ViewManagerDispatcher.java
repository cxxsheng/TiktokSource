package com.bytedance.android.ec.yata.view.render.screenmanager;

import X.C0E75;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.view.render.screenmanager.main.MainScreenManager;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class ViewManagerDispatcher {
    public C0E75 LIZ;
    public final MainScreenManager LIZIZ;

    public final void LIZ() {
        this.LIZIZ.LIZ().destroy();
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(228);
        yaTaLog.getClass();
        YaTaLog.LJI("ViewManagerDispatcher", aFLambdaS303S0000000_7);
    }

    public ViewManagerDispatcher(MainScreenManager mainScreenManager) {
        this.LIZIZ = mainScreenManager;
    }
}
