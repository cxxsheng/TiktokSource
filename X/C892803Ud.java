package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C892803Ud {
    public final ConcurrentHashMap<String, IBottomBarProvider> LIZ = new ConcurrentHashMap<>();

    public final IBottomBarProvider LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IBottomBarProvider iBottomBarProvider = this.LIZ.get(id);
        if (iBottomBarProvider == null) {
            IBottomBarProvider.v0.getClass();
            iBottomBarProvider = null;
            try {
                Class cls = (Class) ((LinkedHashMap) C03UU.LIZIZ).get(id);
                if (cls != null) {
                    IBottomBarProvider iBottomBarProvider2 = (IBottomBarProvider) cls.newInstance();
                    if (iBottomBarProvider2 != null) {
                        this.LIZ.put(id, iBottomBarProvider2);
                        return iBottomBarProvider2;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.pro4.ibo", "ins7", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return iBottomBarProvider;
    }
}
