package X;

import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ytz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893080Ytz {
    public static LifecycleOwner LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity instanceof InterfaceC562740LvR) {
            return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getLifecycleOwnerCompatV1(fragmentActivity);
        }
        if (!(fragmentActivity instanceof LifecycleOwner)) {
            return null;
        }
        return fragmentActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LifecycleOwner LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (activity instanceof InterfaceC562740LvR) {
            LifecycleOwner lifecycleOwnerCompatV1 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getLifecycleOwnerCompatV1((ComponentActivity) activity);
            Intrinsics.checkNotNull(lifecycleOwnerCompatV1);
            return lifecycleOwnerCompatV1;
        }
        return (LifecycleOwner) activity;
    }

    public static final ViewModelProvider LIZIZ(FragmentActivity fragmentActivity, boolean z) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        if (fragmentActivity instanceof InterfaceC562740LvR) {
            if (z) {
                return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompatV1(fragmentActivity);
            }
            return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(fragmentActivity);
        }
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        return viewModelProviderOf;
    }

    public static final LifecycleOwner LIZJ(LifecycleOwner lifecycleOwner, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        if (lifecycleOwner instanceof InterfaceC562740LvR) {
            if (z) {
                LifecycleOwner lifecycleOwnerCompatV1 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getLifecycleOwnerCompatV1(lifecycleOwner);
                Intrinsics.checkNotNull(lifecycleOwnerCompatV1);
                return lifecycleOwnerCompatV1;
            }
            LifecycleOwner lifecycleOwnerCompat = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getLifecycleOwnerCompat(lifecycleOwner);
            Intrinsics.checkNotNull(lifecycleOwnerCompat);
            return lifecycleOwnerCompat;
        }
        return lifecycleOwner;
    }
}
