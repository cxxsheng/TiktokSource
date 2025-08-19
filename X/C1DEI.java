package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyBackgroundMonitor;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyLocalCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.1DEI, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEI implements Runnable {
    public static final C1DEI a = new C1DEI();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        PadIconModifyBackgroundMonitor.LIZ.getClass();
        if (!PadIconModifyBackgroundMonitor.LIZ()) {
            C1DEH.a.getClass();
            C1DEH.LJI(6);
            PadIconModifyLocalCache.LIZ(0);
            return;
        }
        int iLIZIZ = C1DEF.LIZIZ(true);
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                C1DEH.a.getClass();
                C1DEH.LJI(6);
                PadIconModifyLocalCache.LIZ(0);
                return;
            } else {
                C1DEH.a.getClass();
                C1DEH.LJI(5);
                C1DEH.LJ(AppContextManager.INSTANCE.getApplicationContext(), true);
                C1DEH.d = -1L;
                ((Keva) PadIconModifyLocalCache.LIZ.getValue()).storeLong("last_modify_icon_timestamp", -1L);
                PadIconModifyLocalCache.LIZ(0);
                return;
            }
        }
        C1DEH.a.getClass();
        C1DEH.LJI(4);
        if (C1DEH.LJ(AppContextManager.INSTANCE.getApplicationContext(), false)) {
            C1DEH.d = System.currentTimeMillis();
            Lazy lazy = PadIconModifyLocalCache.LIZ;
            ((Keva) PadIconModifyLocalCache.LIZ.getValue()).storeLong("last_modify_icon_timestamp", C1DEH.LIZ());
        }
        PadIconModifyLocalCache.LIZ(2);
    }
}
