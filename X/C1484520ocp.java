package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484520ocp extends C1449260nhx<IHostGameCP> implements InterfaceC957560aut {
    public C1484520ocp() {
        super(ServiceManager.LJIIJ(IHostGameCP.class));
    }

    @Override // X.InterfaceC957560aut
    public final void LIZJ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((IHostGameCP) this.LIZ).LLLLLILLIL("douyin_game_content_consume_click_monitor", params);
    }
}
