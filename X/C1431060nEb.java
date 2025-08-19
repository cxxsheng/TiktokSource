package X;

import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.broadcastgame.opengame.report.LiveOpenApiNetMonitorComposer;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.network.response.ExtraResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431060nEb<T> extends LiveOpenApiNetMonitorComposer<ExtraResponse<T, OpenPlatformRespExtra>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1431060nEb(PluginContext pluginContext, String path, String str) {
        super(pluginContext, path, str);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(path, "path");
    }
}
