package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.viewmodel.PartSeePermissionViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0jqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300620jqD {
    public static final PartSeePermissionViewModel LIZ(final PermissionPanelParams params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = null;
        try {
            String name = PartSeePermissionViewModel.class.getName();
            ViewModelProvider.Factory factory = new ViewModelProvider.Factory(params) { // from class: X.0jqE
                public final PermissionPanelParams a;

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                }

                {
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.a = params;
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new PartSeePermissionViewModel(this.a);
                }
            };
            LifecycleOwner innerLifecycleOwner = params.getInnerLifecycleOwner();
            if (innerLifecycleOwner instanceof Fragment) {
                ViewModelProvider viewModelProviderOf = ViewModelProviders.of((Fragment) innerLifecycleOwner, factory);
                Intrinsics.checkNotNull(name);
                objCreateFailure = (PartSeePermissionViewModel) viewModelProviderOf.get(name, PartSeePermissionViewModel.class);
            } else if (innerLifecycleOwner instanceof FragmentActivity) {
                ViewModelProvider viewModelProviderOf2 = ViewModelProviders.of((FragmentActivity) innerLifecycleOwner, factory);
                Intrinsics.checkNotNull(name);
                objCreateFailure = (PartSeePermissionViewModel) viewModelProviderOf2.get(name, PartSeePermissionViewModel.class);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pri.permissionpanel.vie1.PartSeePermissionViewModelKt", "createPartSeePermissionViewModel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (PartSeePermissionViewModel) obj;
    }
}
