package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;

/* renamed from: X.19IB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19IB {
    public static void LIZ(BdpAppContext bdpAppContext, int i, boolean z) {
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("inMpSdk", Integer.valueOf(z ? 1 : 0));
        BdpAppMonitor.statusRate(appInfo, "mp_ad_video_status", i, sandboxJsonObject.toJson());
    }
}
