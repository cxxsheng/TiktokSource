package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906840zbz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DitoViewModel viewModel) {
        Integer num;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Object obj = viewModel.z.get("experiment_ugc_score");
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num == null || num.intValue() <= 0) {
            return false;
        }
        return true;
    }
}
