package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.MiniAppApi;
import com.bytedance.iac.iacGen.impl.MiniAppImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552000qNf {
    @JvmStatic
    public static final MiniAppApi LIZ() {
        MiniAppApi miniAppApiLIZ;
        Intrinsics.checkNotNullParameter(IaC.INSTANCE, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MiniAppApi.class, false);
        if (serviceFromMap != null) {
            miniAppApiLIZ = (MiniAppApi) serviceFromMap;
        } else {
            miniAppApiLIZ = MiniAppImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(miniAppApiLIZ, "getService(...)");
        return miniAppApiLIZ;
    }
}
