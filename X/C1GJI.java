package X;

import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;

/* renamed from: X.1GJI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GJI extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public final void run() {
        LiveInitAssistant.INSTANCE.getClass();
        if (LiveInitAssistant.LJII.LIZ) {
            TTLiveSDKContext.initStreamStrategyOptimizer();
        }
    }
}
