package com.bytedance.android.livesdk.init;

import X.C1DGN;
import X.C1DH6;
import X.C1DHB;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Task(businessInfo = "WTO_MessageZstdInitTask", value = 11)
/* loaded from: classes44.dex */
public final class MessageZstdInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public List<Integer> preTasks() {
        return CollectionsKt__CollectionsKt.arrayListOf(6);
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        synchronized (C1DHB.LIZ) {
            if (C1DHB.LJ) {
                return;
            }
            C1DHB.LJ = true;
            Boolean value = LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue()) {
                C1DGN.LIZ("message zstd manager init");
                try {
                    C1DHB.LIZ();
                    C1DH6.LIZ = true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.mes.con1.dep.mes54", "inonc", "java/lang/Throwable", ProfileManager.VERSION);
                    C1DHB.LIZJ(BgAudioManagerClient.API_CALLBACK_EXCEPTION, th);
                }
            }
        }
    }
}
