package X;

import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.ss.android.ugc.aweme.awemepaas_adapt.MiniAppImplFlavorServiceDefault;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;

/* renamed from: X.11G7, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11G7 implements BdpInfoService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService
    public final boolean isDebugMode() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService
    public final BdpHostInfo getHostInfo() {
        return MiniAppImplFlavorServiceDefault.LIZIZ().getHostInfo();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService
    public final boolean isAndroidPad() {
        return PadCommonServiceImpl.LIZJ().isPad();
    }
}
