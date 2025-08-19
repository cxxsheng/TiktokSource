package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouMallBizApi;
import com.ss.android.ugc.aweme.legou.biz.api.LegouMallBizServiceDefault;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592910N7e {
    public static final /* synthetic */ C592910N7e LIZ = new C592910N7e();

    @JvmStatic
    public static ILegouMallBizApi LIZ() {
        ILegouMallBizApi iLegouMallBizApiLJIIJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegouMallBizApi.class, false);
        if (serviceFromMap != null) {
            iLegouMallBizApiLJIIJJI = (ILegouMallBizApi) serviceFromMap;
        } else {
            iLegouMallBizApiLJIIJJI = LegouMallBizServiceDefault.LJIIJJI();
        }
        Intrinsics.checkNotNullExpressionValue(iLegouMallBizApiLJIIJJI, "getService(...)");
        return iLegouMallBizApiLJIIJJI;
    }
}
