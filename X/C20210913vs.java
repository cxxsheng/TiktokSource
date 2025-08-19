package X;

import Y.AContinuationS271S0000000_40;
import bolts.Task;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.experiment.NetRequestGeckoOpt;
import com.ss.android.ugc.aweme.experiment.NetRequestGeckoOptDL;

/* renamed from: X.13vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20210913vs {
    public static InterfaceC20160013nf LIZ;

    public static void LIZIZ(long j) {
        if (LIZ != null) {
            if (AppContextManager.INSTANCE.isDouyinLite()) {
                if (!((Boolean) NetRequestGeckoOptDL.LIZ.getValue()).booleanValue()) {
                    return;
                }
            } else if (!((Boolean) NetRequestGeckoOpt.LIZ.getValue()).booleanValue()) {
                return;
            }
            GeckoGlobalManager.inst().pauseAllUpdate(new long[0]);
            C20159913ne.LIZ++;
            Task.delay(j).continueWith(new AContinuationS271S0000000_40(6), Task.BACKGROUND_EXECUTOR);
        }
    }

    public static void LIZ(long j, boolean z) {
        InterfaceC20160013nf interfaceC20160013nf = LIZ;
        if (interfaceC20160013nf != null) {
            interfaceC20160013nf.getClass();
            if (z) {
                GeckoGlobalManager.inst().pauseAllUpdate(new long[0]);
                C20159913ne.LIZIZ++;
                Task.delay(j).continueWith(new AContinuationS271S0000000_40(5), Task.BACKGROUND_EXECUTOR);
                return;
            }
            GeckoGlobalManager.inst().resumeAllUpdate();
        }
    }
}
