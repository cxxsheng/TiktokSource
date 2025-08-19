package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import java.util.List;

/* renamed from: X.0J64, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J64 implements BdpDevelopModeService.OnGetAppListListener {
    public final /* synthetic */ Runnable LIZ;
    public final /* synthetic */ C490650J5w LIZIZ;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService.OnGetAppListListener
    public final void onResult(List<String> list) {
        if (list.contains(this.LIZIZ.s)) {
            BdpPool.postMain(new C0J65(this));
        } else {
            BdpLogger.e("AboutView", "open latest switch fail, no permission");
        }
    }

    public C0J64(C490650J5w c490650J5w, C0J60 c0j60) {
        this.LIZIZ = c490650J5w;
        this.LIZ = c0j60;
    }
}
