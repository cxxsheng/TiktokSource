package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.ZlinkHostListServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService;
import java.util.List;

/* renamed from: X.032k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8207032k implements IZlinkHostListService {
    public static final C8207032k LIZIZ = new C8207032k();
    public final /* synthetic */ IZlinkHostListService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService
    public final List<String> getHostList() {
        return this.LIZ.getHostList();
    }

    public C8207032k() {
        IZlinkHostListService iZlinkHostListServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IZlinkHostListService.class, false);
        if (serviceFromMap != null) {
            iZlinkHostListServiceLIZ = (IZlinkHostListService) serviceFromMap;
        } else {
            iZlinkHostListServiceLIZ = ZlinkHostListServiceImpl.LIZ();
        }
        this.LIZ = iZlinkHostListServiceLIZ;
    }
}
