package X;

import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0jmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298260jmP {
    public static final /* synthetic */ int LIZ = 0;

    public static final void LIZ(String str, boolean z, Function2 function2, long j, IFlowPluginService iFlowPluginService) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerFlowInit flowPluginService = ");
        sb.append(iFlowPluginService);
        ALog.i("FlowInit", StringBuilderCache.release(sb));
        if (iFlowPluginService != null) {
            Bundle bundle = new Bundle();
            bundle.putString("init_enter_from", str);
            bundle.putLong("click_entrance_to_plugin_ready_cost", SystemClock.elapsedRealtime() - j);
            iFlowPluginService.doFlowInit(str, z, bundle, function2);
        }
    }
}
