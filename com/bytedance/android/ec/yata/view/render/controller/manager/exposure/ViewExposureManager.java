package com.bytedance.android.ec.yata.view.render.controller.manager.exposure;

import X.C0E3Z;
import X.C0E77;
import X.C1829980xc1;
import X.C363680E7n;
import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.store.core.StructType;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class ViewExposureManager {
    public final C1829980xc1 LIZ;
    public final Map<View, AbsExposureHelper> LIZIZ;
    public final C363680E7n LIZJ;
    public final StructType LIZLLL;
    public final YaTaInstance LJ;

    public final void LIZ(View view) {
        C363680E7n c363680E7n = this.LIZJ;
        ((ArrayList) c363680E7n.LIZ).add(view);
        C0E77 c0e77 = (C0E77) ((LinkedHashMap) c363680E7n.LIZIZ).get(view);
        if (c0e77 != null) {
            final YaTaInstance yaTaInstance = c363680E7n.LIZJ;
            final ALambdaS310S0300000_36 aLambdaS310S0300000_36 = new ALambdaS310S0300000_36(c363680E7n, view, c0e77, 0);
            if (!yaTaInstance.LJI) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0E3d
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!yaTaInstance.LIZ()) {
                            aLambdaS310S0300000_36.invoke();
                        }
                    }
                });
            }
        }
    }

    public final void LIZIZ(YataStoreData yataStoreData) {
        for (AbsExposureHelper absExposureHelper : ((LinkedHashMap) this.LIZIZ).values()) {
            if (!absExposureHelper.LJIIIZ.LJI) {
                ALambdaS561S0200000_36 aLambdaS561S0200000_36 = new ALambdaS561S0200000_36(absExposureHelper, yataStoreData, 0);
                YaTaInstance yaTaInstance = absExposureHelper.LJIIIZ;
                if (yaTaInstance.LJIILJJIL.LJIIL) {
                    C0E3Z.LIZIZ(absExposureHelper.LJIIJ, yaTaInstance, 1, 3, aLambdaS561S0200000_36);
                } else {
                    aLambdaS561S0200000_36.invoke();
                }
            }
        }
    }

    public ViewExposureManager(StructType structType, YaTaInstance yaTaInstance) {
        C1829980xc1 c1829980xc1;
        this.LIZLLL = structType;
        this.LJ = yaTaInstance;
        if (yaTaInstance.LJIILJJIL.LJII) {
            c1829980xc1 = new C1829980xc1(yaTaInstance, new ALambdaS920S0100000_36(this, 0));
        } else {
            c1829980xc1 = null;
        }
        this.LIZ = c1829980xc1;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new C363680E7n(yaTaInstance);
    }
}
