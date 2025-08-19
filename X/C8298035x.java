package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.diversion.DiversionAppService;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.035x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8298035x {
    public static final /* synthetic */ C8298035x LIZ = new C8298035x();

    @JvmStatic
    public static IDiversionAppService LIZ() {
        IDiversionAppService iDiversionAppServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDiversionAppService.class, false);
        if (serviceFromMap != null) {
            iDiversionAppServiceLJII = (IDiversionAppService) serviceFromMap;
        } else {
            iDiversionAppServiceLJII = DiversionAppService.LJII();
        }
        Intrinsics.checkNotNullExpressionValue(iDiversionAppServiceLJII, "getService(...)");
        return iDiversionAppServiceLJII;
    }
}
