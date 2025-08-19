package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893480Yud {
    public static C893510Yug LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C893510Yug) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(activity).get(C893510Yug.class);
    }
}
