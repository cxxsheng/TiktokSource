package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Yhx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885620Yhx {
    public static C868310Xv8 LIZ(View view) {
        FragmentActivity fragmentActivity;
        Activity activity = ViewUtils.getActivity(view);
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        return LIZIZ(fragmentActivity);
    }

    @JvmStatic
    public static C868310Xv8 LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        if (fragmentActivity instanceof InterfaceC562740LvR) {
            return (C868310Xv8) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(fragmentActivity).get(C868310Xv8.class);
        }
        return (C868310Xv8) ViewModelProviders.of(fragmentActivity).get(C868310Xv8.class);
    }
}
