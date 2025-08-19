package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.MappedByteBuffer;
import java.security.PrivilegedAction;

/* renamed from: X.19wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21745219wl implements PrivilegedAction<Object> {
    public final /* synthetic */ MappedByteBuffer LIZ;

    @Override // java.security.PrivilegedAction
    public final Object run() throws SecurityException {
        try {
            if (C21745319wm.LIZ == null) {
                C21745319wm.LIZ = this.LIZ.getClass().getMethod("cleaner", new Class[0]);
            }
            if (C21745319wm.LIZIZ == null) {
                C21745319wm.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Cleaner");
            }
            if (C21745319wm.LIZJ == null) {
                C21745319wm.LIZJ = C21745319wm.LIZIZ.getMethod("clean", new Class[0]);
            }
            C21745319wm.LIZ.setAccessible(true);
            C21745319wm.LIZJ.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C21745319wm.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C21745319wm.LIZ, this.LIZ, new Object[0]), new Object[0]);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.t.superkv.Utils$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C2334241GIp.LIZIZ("Unable to unmap MappedByteBuffer! API: " + Build.VERSION.SDK_INT, e);
            return null;
        }
    }

    public C21745219wl(MappedByteBuffer mappedByteBuffer) {
        this.LIZ = mappedByteBuffer;
    }
}
