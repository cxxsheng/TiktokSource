package com.bytedance.android.live.core.tetris.componentx.schedule;

import X.C06LR;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.componentx.schedule.BatchTogetherConditionManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public abstract class ComponentBatchBaseLoadState {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState$sHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ComponentBatchBaseLoadState$sHandler$2_invoke");
            return transmitHandler;
        }
    });

    public abstract C06LR LIZIZ();

    public abstract void LIZJ(BatchTogetherConditionManager.BatchLoadConditionType batchLoadConditionType);

    public abstract void LIZLLL();

    public void LIZ() {
        try {
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZ.getValue(), null);
            LIZLLL();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.tet.componentx.sch4.ComponentBatchBaseLoadState", "OnDestory", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
