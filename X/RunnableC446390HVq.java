package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.alliance.partner.MrService;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC446390HVq implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    @Override // java.lang.Runnable
    public final void run() {
        C446410HVs c446410HVsLJJIII = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(this.a).LJJIII();
        String strIsRiskDevice = PushServiceManager.get().getIAllianceService().isRiskDevice(this.a, c446410HVsLJJIII.LJIIIIZZ);
        boolean z = c446410HVsLJJIII.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[refreshMediaRouteService]riskDevice:");
        sb.append(strIsRiskDevice);
        sb.append(" enableMrDepthsFrom:");
        sb.append(z);
        C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb));
        if (!TextUtils.equals(strIsRiskDevice, "0")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[refreshMediaRouteService]update enableMrDepthsFrom to false because rs:");
            sb2.append(strIsRiskDevice);
            C0HZA.LJI("MRServiceImpl", StringBuilderCache.release(sb2));
            z = false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[refreshMediaRouteService]mEnableMrDepthsFrom:");
        sb3.append(z);
        C0HTH.LIZ("MRServiceImpl", StringBuilderCache.release(sb3));
        if (!z) {
            C0HTH.LIZ("MRServiceImpl", "[refreshMediaRouteService]disable mr service");
            ToolUtils.LJJIJLIJ(this.a, MrService.class.getName(), false);
        } else {
            C0HTH.LIZ("MRServiceImpl", "[refreshMediaRouteService]enable mr service");
            ToolUtils.LJJIJLIJ(this.a, MrService.class.getName(), true);
        }
    }

    public RunnableC446390HVq(Context context) {
        this.a = context;
    }
}
