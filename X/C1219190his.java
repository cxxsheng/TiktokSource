package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0his, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219190his {
    public static C1167800gNz LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1167800gNz) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(activity).get(C1167800gNz.class);
    }
}
