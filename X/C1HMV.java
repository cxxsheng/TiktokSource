package X;

import com.bytedance.android.livehostapi.platform.depend.IHostAppConfig;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.common.net.NetWorkStateReceiver;
import com.ss.android.ugc.aweme.impl.LiveAdvancedInitOptImpl;
import com.ss.android.ugc.aweme.interfaces.ILiveAdvancedInitOpt;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;

/* renamed from: X.1HMV, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HMV implements IHostAppConfig {
    public final boolean LIZLLL() {
        boolean z = NetWorkStateReceiver.LIZJ;
        if (z) {
            NetWorkStateReceiver.LIZJ = false;
        }
        return z;
    }

    public final void LJ() {
        InterfaceC1771806q1.LIZ.LIZIZ(Boolean.TRUE);
    }

    public final String LIZ() {
        return LiveHostOuterService.LJ().LJJJLL();
    }

    public final boolean LIZIZ() {
        return LiveHostOuterService.LJ().isFreeFlow();
    }

    public final boolean LIZJ() {
        return SharePrefCache.inst().isEnableMessagePb2Json().getCache().booleanValue();
    }

    @Override // com.bytedance.android.livehostapi.platform.depend.IHostAppConfig
    public final boolean enableInitServiceOpt() {
        ILiveAdvancedInitOpt iLiveAdvancedInitOptLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveAdvancedInitOpt.class, false);
        if (serviceFromMap != null) {
            iLiveAdvancedInitOptLIZ = (ILiveAdvancedInitOpt) serviceFromMap;
        } else {
            iLiveAdvancedInitOptLIZ = LiveAdvancedInitOptImpl.LIZ();
        }
        if (iLiveAdvancedInitOptLIZ == null) {
            return false;
        }
        return iLiveAdvancedInitOptLIZ.enable();
    }
}
