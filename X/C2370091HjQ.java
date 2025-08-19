package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.legoImp.task.InitLottieOptTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1HjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370091HjQ {
    public static InterfaceC2368611Hh2 LIZ;
    public static boolean LIZIZ;
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static InterfaceC2368611Hh2 LIZ() {
        C2368321HgZ c2368321HgZ;
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    if (!ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
                        c2368321HgZ = null;
                    } else {
                        c2368321HgZ = InitLottieOptTask.a;
                    }
                    LIZ = c2368321HgZ;
                }
            }
        }
        return LIZ;
    }
}
