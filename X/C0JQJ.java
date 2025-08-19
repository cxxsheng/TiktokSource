package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;

/* renamed from: X.0JQJ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JQJ extends AbstractC496070JQs {
    public final boolean LJIIIZ() {
        BdpAdDependService bdpAdDependService = (BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class);
        if (!bdpAdDependService.isSupportAd(this.LIZ, AdType.APP_BANNER) && !bdpAdDependService.isSupportAd(this.LIZ, AdType.APP_FEED)) {
            return false;
        }
        return true;
    }

    public C0JQJ(InterfaceC495850JPw interfaceC495850JPw, String str, int i) {
        super(interfaceC495850JPw, str, i);
    }
}
