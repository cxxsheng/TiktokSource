package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.MainStructureApi;
import com.bytedance.iac.iacGen.impl.MainStructureImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815690VsS {
    public static final MainStructureApi LIZ(IaC iaC) {
        MainStructureApi mainStructureApiLIZJ;
        Intrinsics.checkNotNullParameter(iaC, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MainStructureApi.class, false);
        if (serviceFromMap != null) {
            mainStructureApiLIZJ = (MainStructureApi) serviceFromMap;
        } else {
            mainStructureApiLIZJ = MainStructureImpl.LIZJ();
        }
        Intrinsics.checkNotNullExpressionValue(mainStructureApiLIZJ, "getService(...)");
        return mainStructureApiLIZJ;
    }
}
