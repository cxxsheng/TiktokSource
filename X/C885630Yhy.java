package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yhy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885630Yhy {
    @JvmStatic
    public static C887310Ykg LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C887310Ykg) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(activity).get(C887310Ykg.class);
    }
}
