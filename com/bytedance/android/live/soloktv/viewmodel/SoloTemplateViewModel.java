package com.bytedance.android.live.soloktv.viewmodel;

import X.C652010Pb2;
import X.C653560PdX;
import X.C657860PkT;
import X.C657870PkU;
import X.InterfaceC657880PkV;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS97S1200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloTemplateViewModel extends ViewModel {
    public final C657860PkT a = new C657860PkT();
    public final String b;
    public InterfaceC657880PkV c;

    public SoloTemplateViewModel() {
        C653560PdX.LIZ.getClass();
        this.b = C653560PdX.LJ();
    }

    public final boolean Yk1(KtvMVInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String videoId = info.getVideoId();
        boolean zExists = false;
        if (videoId.length() > 0) {
            try {
                zExists = new File(C657870PkU.LIZ(videoId, this.b)).exists();
                return zExists;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.vie1.sol9", "chmvlocexi1", "java/lang/Exception", ProfileManager.VERSION);
                C652010Pb2.LIZ("checkMvLocalExist fail");
            }
        }
        return zExists;
    }

    public final void Zk1(KtvMVInfo info, String category) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(category, "category");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downLoadMv:");
        sb.append(info.getVideoId());
        ALogger.i("SoloTemplateViewModel", StringBuilderCache.release(sb));
        this.a.LIZ(info.getDownloadUrl(), info.getVideoId(), this.b, 0, AFLambdaS365S0000000_12.get$arr$(38), new ALambdaS97S1200000_15(this, info, category, 3));
    }
}
