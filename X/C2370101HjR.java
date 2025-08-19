package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.legoImp.task.InitLottieOptTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1HjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370101HjR {
    public static InterfaceC2370121HjT LIZ;
    public static boolean LIZIZ;
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static InterfaceC2370121HjT LIZ() {
        C5852029v c5852029v;
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    if (!ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
                        c5852029v = null;
                    } else {
                        c5852029v = InitLottieOptTask.f;
                    }
                    LIZ = c5852029v;
                }
            }
        }
        return LIZ;
    }
}
