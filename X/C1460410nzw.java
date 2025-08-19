package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460410nzw implements C07VH, InterfaceC1460420nzx {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1460420nzx
    public final C1460400nzv LLLILZ() {
        IGameCPTrackService iGameCPTrackServiceLLLILZ;
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            iGameCPTrackServiceLLLILZ = iHostGameCP.LLLILZ();
        } else {
            iGameCPTrackServiceLLLILZ = null;
        }
        return new C1460400nzv(iGameCPTrackServiceLLLILZ);
    }

    @Override // X.InterfaceC1460420nzx
    public final void LLLLLILLIL(String str, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            iHostGameCP.LLLLLILLIL("douyin_game_content_consume_click_monitor", params);
        }
    }
}
