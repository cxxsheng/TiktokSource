package X;

import O.O;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0I6H, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I6H implements C0I6Q {
    public final /* synthetic */ C0I6G LIZ;

    public final void LIZ() {
        if (this.LIZ.h) {
            return;
        }
        this.LIZ.h = true;
        C0HQY.LIZLLL("[soter] ", O.C("异步获取，初始化成功回调, ", ThreadMethodProxy.currentThread().getName()));
        PackageManager packageManager = this.LIZ.a.getPackageManager();
        new Intent().setComponent(new ComponentName("com.tencent.soter.soterserver", "com.tencent.soter.soterserver.SoterService"));
        try {
            if (!packageManager.queryIntentServices(r4, 0).isEmpty()) {
                try {
                    this.LIZ.g.LIZ = C0I6K.LIZ();
                    C0HQY.LIZLLL("[soter] ", O.C("异步获取，ds=", this.LIZ.g.LIZ));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.im.DS0Loader$1", "ores", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZ.d = e.getMessage();
                    C0HQY.LIZJ("[soter] ", e);
                }
            }
        } finally {
            this.LIZ.f.countDown();
        }
    }

    public C0I6H(C0I6G c0i6g) {
        this.LIZ = c0i6g;
    }
}
