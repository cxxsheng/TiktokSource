package X;

import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0HzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463130HzA implements SDKMonitor.IGetCommonParams, SDKMonitor.IGetExtendParams {
    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetCommonParams, com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
    public final String getSessionId() {
        return null;
    }

    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
    public final Map<String, String> getCommonParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("host_aid", String.valueOf(C463110Hz8.LIZ().LIZ)));
    }
}
