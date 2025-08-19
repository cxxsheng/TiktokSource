package com.bytedance.android.livesdk.chatroom.utils;

import X.C03KR;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LivePreLoadMoreStrategy {
    public static final int LIZ;
    public static final int LIZIZ;
    public static int LIZJ;

    static {
        Object objCreateFailure;
        LiveData factor$default;
        Integer num;
        Integer value = new SettingKey<Integer>() { // from class: X.04Tc
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.intValue();
        int iLIZ = CoreSettingKeys.LIVE_FEED_PRELOAD.getValue().LIZ();
        LIZIZ = iLIZ;
        LIZJ = 2;
        try {
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            objCreateFailure = null;
            if (iStrategyService != null) {
                factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_preload_more_count", Integer.valueOf(iLIZ), true, false, 8, null);
                if (factor$default != null && (num = (Integer) factor$default.getValue()) != null) {
                    iLIZ = num.intValue();
                }
            } else {
                factor$default = null;
            }
            LIZJ = iLIZ;
            if (factor$default != null) {
                factor$default.observeForever(new C03KR(AFLambdaS358S0000000_6.get$arr$(196)));
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.LivePreLoadMoreStrategy", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            LIZJ = LIZIZ;
        }
    }
}
