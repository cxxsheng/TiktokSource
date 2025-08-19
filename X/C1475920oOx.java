package X;

import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudResultType$ClientResultType;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475920oOx {
    public static void LIZ(CloudResultType$ClientResultType clientResultType, String errMsg) {
        Intrinsics.checkNotNullParameter(clientResultType, "clientResultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail, clientResultType:");
        sb.append(clientResultType);
        sb.append(", errNo:");
        sb.append(clientResultType.getErrNo());
        sb.append(", message:");
        sb.append(errMsg);
        ALogger.d("CloudExecutor_CloudRequestListener", StringBuilderCache.release(sb));
    }
}
