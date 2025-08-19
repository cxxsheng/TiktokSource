package X;

import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.IaCSearchKt;
import com.ss.android.ugc.aweme.discover.net.IChunkThreadPriorityService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0fAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121070fAc {
    public static final /* synthetic */ C1121070fAc LIZ = new C1121070fAc();

    @JvmStatic
    public static IThreadPriority LIZ() {
        IChunkThreadPriorityService iChunkThreadPriorityService;
        if (IaCSearchKt.getSearch(IaC.INSTANCE).getIntegration_control().getSearch_lite_plugin().getInternal() && (iChunkThreadPriorityService = (IChunkThreadPriorityService) ServiceManagerExt.getOrNull(IChunkThreadPriorityService.class)) != null) {
            return iChunkThreadPriorityService.getChunkThreadPriority();
        }
        return null;
    }
}
