package com.bytedance.android.bst.impl.pipeline;

import X.C2269771Dm0;
import X.C2304421F1x;
import X.C2304701F2z;
import X.InterfaceC2304691F2y;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class Pipeline$setupPipelineIfNeed$1 implements InterfaceC2304691F2y {
    public final /* synthetic */ Pipeline LIZ;

    public Pipeline$setupPipelineIfNeed$1(Pipeline pipeline) {
        this.LIZ = pipeline;
    }

    @Override // X.InterfaceC2304691F2y
    public void onEvent(List<C2269771Dm0> list) {
        Object objCreateFailure;
        if (this.LIZ.LJIJI && (!r1.LJFF.isEmpty())) {
            try {
                C2304701F2z c2304701F2z = this.LIZ.LJIILLIIL;
                ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 33);
                c2304701F2z.getClass();
                System.currentTimeMillis();
                aLambdaS881S0100000_50.invoke();
                if (!c2304701F2z.LIZ) {
                    C2304421F1x.LIZ();
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bst.im.pip1.Pipeline$setupPipelineIfNeed$1", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ExtKt.LIZJ("Pipeline", new ALambdaS845S0100000_14(thM1869exceptionOrNullimpl, 3));
            }
        }
    }
}
