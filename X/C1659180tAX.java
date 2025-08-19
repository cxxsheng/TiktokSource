package X;

import O.O;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.base.HorizonItemViewModelOwner;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659180tAX {
    public static final <T extends HorizonItemViewModelOwner> CommonHorizonItemViewModel LIZ(T t2, CommonHorizonParams params) {
        Object objCreateFailure;
        Object objCreateFailure2;
        FragmentActivity fragmentActivity;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = null;
        try {
            new StringBuilder();
            String strC = O.C(CommonHorizonItemViewModel.class.getName(), t2.getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            if (!(lifecycleOwner instanceof Fragment) || (fragment = (Fragment) lifecycleOwner) == null || (objCreateFailure = (CommonHorizonItemViewModel) ViewModelProviders.of(fragment, c0brw).get(strC, CommonHorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                if ((lifecycleOwner2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) lifecycleOwner2) != null) {
                    objCreateFailure = (CommonHorizonItemViewModel) ViewModelProviders.of(fragmentActivity, c0brw).get(strC, CommonHorizonItemViewModel.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hor.vie1.com140", "citvmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        CommonHorizonItemViewModel commonHorizonItemViewModel = (CommonHorizonItemViewModel) objCreateFailure;
        if (commonHorizonItemViewModel == null) {
            return null;
        }
        try {
            new StringBuilder();
            String name = HorizonItemViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC2 = O.C(name, t2.getUniqueKey());
            C0BRW c0brw2 = new C0BRW();
            LifecycleOwner lifecycleOwner3 = params.LIZ;
            if (!(lifecycleOwner3 instanceof Fragment)) {
                lifecycleOwner3 = null;
            }
            Fragment fragment2 = (Fragment) lifecycleOwner3;
            if (fragment2 == null || (objCreateFailure2 = ViewModelProviders.of(fragment2, c0brw2).get(strC2, (Class<Object>) HorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner4 = params.LIZ;
                if (!(lifecycleOwner4 instanceof FragmentActivity)) {
                    lifecycleOwner4 = null;
                }
                FragmentActivity fragmentActivity2 = (FragmentActivity) lifecycleOwner4;
                if (fragmentActivity2 != null) {
                    objCreateFailure2 = ViewModelProviders.of(fragmentActivity2, c0brw2).get(strC2, (Class<Object>) HorizonItemViewModel.class);
                } else {
                    objCreateFailure2 = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.hor.vie1.com140", "citvmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        commonHorizonItemViewModel.h = (HorizonItemViewModel) ((ViewModel) obj);
        return commonHorizonItemViewModel;
    }
}
