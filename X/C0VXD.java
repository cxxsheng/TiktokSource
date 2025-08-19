package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.SiyuZhanghaoApi;
import com.bytedance.iac.iacGen.impl.SiyuZhanghaoImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VXD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VXD {
    public static final SiyuZhanghaoApi LIZ(IaC iaC) {
        SiyuZhanghaoApi siyuZhanghaoApiLIZIZ;
        Intrinsics.checkNotNullParameter(iaC, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SiyuZhanghaoApi.class, false);
        if (serviceFromMap != null) {
            siyuZhanghaoApiLIZIZ = (SiyuZhanghaoApi) serviceFromMap;
        } else {
            siyuZhanghaoApiLIZIZ = SiyuZhanghaoImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(siyuZhanghaoApiLIZIZ, "getService(...)");
        return siyuZhanghaoApiLIZIZ;
    }
}
