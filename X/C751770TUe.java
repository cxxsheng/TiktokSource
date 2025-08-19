package X;

import com.ss.android.ugc.aweme.setting.EnableNativeTextUpgrade;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.OriginTextModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751770TUe {
    public static boolean LIZ(C0GJR params) {
        AwemeDraftModel awemeDraftModelLJJIJ;
        OriginTextModel originTextModel;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!EnableNativeTextUpgrade.enable()) {
            return true;
        }
        boolean z = false;
        if (params.LIZIZ.LJJIJ().getOriginTextModel() != null && ((awemeDraftModelLJJIJ = params.LIZIZ.LJJIJ()) == null || (originTextModel = awemeDraftModelLJJIJ.getOriginTextModel()) == null || !Intrinsics.areEqual(Boolean.TRUE, originTextModel.isAiText()))) {
            z = true;
        }
        return !z;
    }
}
