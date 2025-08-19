package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.12bQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19829312bQ {
    public final InterfaceC19829612bT LJI;
    public final ScheduledExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(3);
    public final ConcurrentHashMap<String, Future<C19828912bM>> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Future<C19828312bG>> LIZLLL = new ConcurrentHashMap<>();
    public final List<String> LJ = new ArrayList();
    public final C1551260qMT LIZ = new C1551260qMT(C1551150qMI.LIZLLL);
    public final ConcurrentHashMap<String, C19829112bO> LJFF = new ConcurrentHashMap<>();

    public final void finalize() throws Throwable {
        try {
            this.LIZIZ.shutdown();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.scc.cloudservice.wo.SccCloudServiceImpl", "fin10", "java/lang/Throwable", ProfileManager.VERSION);
        }
        super.finalize();
    }

    public C19829312bQ(C21698719pG c21698719pG) {
        this.LJI = c21698719pG;
    }

    public final C962110b2E LIZ(String str) {
        C962110b2E c962110b2ELIZIZ;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!TextUtils.isEmpty(str) && str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        synchronized (this) {
            c962110b2ELIZIZ = this.LIZ.LIZIZ(str);
        }
        return c962110b2ELIZIZ;
    }

    public final C962110b2E LIZIZ(String str) {
        String strLIZIZ = C19828712bK.LIZIZ(str);
        InterfaceC19829612bT interfaceC19829612bT = this.LJI;
        if (interfaceC19829612bT != null && ((C21698719pG) interfaceC19829612bT).LIZ(strLIZIZ)) {
            return new C962110b2E(strLIZIZ);
        }
        synchronized (this) {
            if (((ArrayList) this.LJ).remove(strLIZIZ)) {
                return new C962110b2E(strLIZIZ);
            }
            return null;
        }
    }
}
