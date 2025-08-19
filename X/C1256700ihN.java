package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.AppLinkHandlerServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ihN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256700ihN implements IAppLinkHandlerService {
    public static final C1256700ihN LIZIZ = new C1256700ihN();
    public final /* synthetic */ IAppLinkHandlerService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public final boolean containHost(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return this.LIZ.containHost(host);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLinkHandlerService
    public final String[] getShortUrlHosts() {
        return this.LIZ.getShortUrlHosts();
    }

    public C1256700ihN() {
        IAppLinkHandlerService iAppLinkHandlerServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAppLinkHandlerService.class, false);
        if (serviceFromMap != null) {
            iAppLinkHandlerServiceLIZ = (IAppLinkHandlerService) serviceFromMap;
        } else {
            iAppLinkHandlerServiceLIZ = AppLinkHandlerServiceImpl.LIZ();
        }
        this.LIZ = iAppLinkHandlerServiceLIZ;
    }
}
