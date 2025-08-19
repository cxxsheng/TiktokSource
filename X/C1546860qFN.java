package X;

import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.monitor.DefaultBulletMonitorCallback;

/* renamed from: X.0qFN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546860qFN {
    public static ILynxKitService LIZ() {
        if (DefaultBulletMonitorCallback.q == null) {
            DefaultBulletMonitorCallback.q = (ILynxKitService) ServiceCenter.Companion.instance().get(ILynxKitService.class);
        }
        return DefaultBulletMonitorCallback.q;
    }
}
