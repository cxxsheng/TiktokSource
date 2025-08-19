package X;

import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0Ohq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630750Ohq {
    public static final IPerfToolsService LIZ = (IPerfToolsService) ServiceManager.getService(IPerfToolsService.class);
    public static C630750Ohq LIZIZ;

    public static C630750Ohq LIZ() {
        if (LIZIZ == null) {
            synchronized (C630750Ohq.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C630750Ohq();
                }
            }
        }
        return LIZIZ;
    }
}
