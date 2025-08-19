package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.LiveApi;
import com.bytedance.iac.iacGen.impl.LiveImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854080XVr {
    @JvmStatic
    public static final LiveApi LIZ() {
        LiveApi liveApiLIZ;
        Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(LiveApi.class, false);
        if (serviceFromMap != null) {
            liveApiLIZ = (LiveApi) serviceFromMap;
        } else {
            liveApiLIZ = LiveImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(liveApiLIZ, "getService(...)");
        return liveApiLIZ;
    }
}
