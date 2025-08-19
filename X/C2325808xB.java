package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.sdk.share.utils.IIMSharePanelRemoveRecoverApi;
import com.ss.android.ugc.aweme.im.share.impl.IMSharePanelRemoveRecoverImpl;
import java.util.List;

/* renamed from: X.08xB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2325808xB implements IIMSharePanelRemoveRecoverApi {
    public static final C2325808xB LIZIZ = new C2325808xB();
    public final /* synthetic */ IIMSharePanelRemoveRecoverApi LIZ;

    @Override // com.ss.android.ugc.aweme.im.sdk.share.utils.IIMSharePanelRemoveRecoverApi
    public final void LIZ(List<C1082780eAr> list) {
        this.LIZ.LIZ(list);
    }

    public C2325808xB() {
        IIMSharePanelRemoveRecoverApi iIMSharePanelRemoveRecoverApiLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMSharePanelRemoveRecoverApi.class, false);
        if (serviceFromMap != null) {
            iIMSharePanelRemoveRecoverApiLIZIZ = (IIMSharePanelRemoveRecoverApi) serviceFromMap;
        } else {
            iIMSharePanelRemoveRecoverApiLIZIZ = IMSharePanelRemoveRecoverImpl.LIZIZ();
        }
        this.LIZ = iIMSharePanelRemoveRecoverApiLIZIZ;
    }
}
