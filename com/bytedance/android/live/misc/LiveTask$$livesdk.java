package com.bytedance.android.live.misc;

import X.C1486000ofD;
import X.C1GJE;
import X.C1GJI;
import com.bytedance.android.live.core.launch.SDKLauncher;
import com.bytedance.android.livesdk.init.BMFInitTask;
import com.bytedance.android.livesdk.init.DynamicStrategyInitTask;
import com.bytedance.android.livesdk.init.EffectUpdateTask;
import com.bytedance.android.livesdk.init.GeckoInitTask;
import com.bytedance.android.livesdk.init.I18nInitTask;
import com.bytedance.android.livesdk.init.IMProxyInitTask;
import com.bytedance.android.livesdk.init.InternalServiceInitTask;
import com.bytedance.android.livesdk.init.LightenInitTask;
import com.bytedance.android.livesdk.init.LynxInitTask;
import com.bytedance.android.livesdk.init.MessageZstdInitTask;
import com.bytedance.android.livesdk.init.ProtoDecoderInjectTask;
import com.bytedance.android.livesdk.init.PushSettingInitTask;
import com.bytedance.android.livesdk.init.TaskManagerInitTask;
import com.bytedance.android.livesdk.init.TraceFuseInitTask;
import com.bytedance.android.livesdk.init.UnifyMessageInitTask;
import com.bytedance.android.livesdk.init.UplinkInitTask;

/* loaded from: classes47.dex */
public class LiveTask$$livesdk {
    public static void registerTask() {
        SDKLauncher sDKLauncher = C1486000ofD.LIZ;
        sDKLauncher.LJ(3002, new C1GJI());
        sDKLauncher.LJ(3001, new C1GJE());
        sDKLauncher.LJ(6, new GeckoInitTask());
        sDKLauncher.LJ(10, new LynxInitTask());
        sDKLauncher.LJ(2, new InternalServiceInitTask());
        sDKLauncher.LJ(4, new TaskManagerInitTask());
        sDKLauncher.LJ(7, new ProtoDecoderInjectTask());
        sDKLauncher.LJ(8, new LightenInitTask());
        sDKLauncher.LJ(1, new I18nInitTask());
        sDKLauncher.LJ(11, new MessageZstdInitTask());
        sDKLauncher.LJ(12, new EffectUpdateTask());
        sDKLauncher.LJ(13, new IMProxyInitTask());
        sDKLauncher.LJ(14, new UplinkInitTask());
        sDKLauncher.LJ(15, new PushSettingInitTask());
        sDKLauncher.LJ(16, new TraceFuseInitTask());
        sDKLauncher.LJ(17, new UnifyMessageInitTask());
        sDKLauncher.LJ(18, new BMFInitTask());
        sDKLauncher.LJ(34, new DynamicStrategyInitTask());
    }
}
