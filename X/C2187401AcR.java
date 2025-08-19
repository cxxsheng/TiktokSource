package X;

import com.bytedance.ies.logic.model.api.request.ProfileNaviUserConfigAcquirerRequest;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1AcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187401AcR {
    public static Single LIZ(String otherUidList, String otherSecUidList) {
        Intrinsics.checkNotNullParameter(otherUidList, "otherUidList");
        Intrinsics.checkNotNullParameter(otherSecUidList, "otherSecUidList");
        ProfileNaviUserConfigAcquirerRequest.Api api = ProfileNaviUserConfigAcquirerRequest.LIZ;
        if (StringsKt__StringsKt.isBlank(otherUidList)) {
            otherUidList = null;
        }
        if (StringsKt__StringsKt.isBlank(otherSecUidList)) {
            otherSecUidList = null;
        }
        return api.getUserConfig(otherUidList, otherSecUidList, 1);
    }
}
