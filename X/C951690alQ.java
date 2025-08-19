package X;

import android.app.Application;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0alQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951690alQ {
    @JvmStatic
    public static final ViewModelProvider LIZIZ(FragmentActivity fragmentActivity, ViewModelProvider.Factory factory, boolean z) {
        ViewModelProvider viewModelProviderOf = null;
        if (fragmentActivity == null) {
            if (z) {
                EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper Can't create ViewModelProvider for null activity"));
                return null;
            }
            AdALogHelper.LIZJ("ViewModelProvidersWrapper", "Can't create ViewModelProvider for null activity");
            return null;
        }
        if (fragmentActivity.getApplication() == null) {
            if (z) {
                EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call."));
                return null;
            }
            AdALogHelper.LIZJ("ViewModelProvidersWrapper", "Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
            return null;
        }
        try {
            viewModelProviderOf = ViewModelProviders.of(fragmentActivity, factory);
            return viewModelProviderOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.vie1.vie22", "of", "java/lang/Throwable", ProfileManager.VERSION);
            if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                if (z) {
                    EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper Can't create ViewModelProvider in background thread", th));
                    return viewModelProviderOf;
                }
                AdALogHelper.LIZLLL("ViewModelProvidersWrapper", "Can't create ViewModelProvider in background thread", th);
                return viewModelProviderOf;
            }
            if (z) {
                EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper unknown error ", th));
                return viewModelProviderOf;
            }
            AdALogHelper.LIZLLL("ViewModelProvidersWrapper", " unknown error ", th);
            return viewModelProviderOf;
        }
    }

    @JvmStatic
    public static final ViewModelProvider LIZ(Fragment fragment, ViewModelProvider.Factory factory, boolean z) {
        Application application;
        ViewModelProvider viewModelProviderOf = null;
        if (fragment == null) {
            if (z) {
                EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper Can't create ViewModelProvider for null fragment"));
                return null;
            }
            AdALogHelper.LIZJ("ViewModelProvidersWrapper", "Can't create ViewModelProvider for null fragment");
            return null;
        }
        if (fragment.getActivity() == null) {
            if (z) {
                EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper Can't create ViewModelProvider for detached fragment"));
                return null;
            }
            AdALogHelper.LIZJ("ViewModelProvidersWrapper", "Can't create ViewModelProvider for detached fragment");
            return null;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            application = activity.getApplication();
        } else {
            application = null;
        }
        if (application == null) {
            if (z) {
                EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call."));
                return null;
            }
            AdALogHelper.LIZJ("ViewModelProvidersWrapper", "Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
            return null;
        }
        try {
            viewModelProviderOf = ViewModelProviders.of(fragment, factory);
            return viewModelProviderOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.vie1.vie22", "of", "java/lang/Throwable", ProfileManager.VERSION);
            if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                if (z) {
                    EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper Can't create ViewModelProvider in background thread", th));
                    return viewModelProviderOf;
                }
                AdALogHelper.LIZLLL("ViewModelProvidersWrapper", "Can't create ViewModelProvider in background thread", th);
                return viewModelProviderOf;
            }
            if (z) {
                EnsureManager.ensureNotReachHere(new Exception("ViewModelProvidersWrapper unknown error ", th));
                return viewModelProviderOf;
            }
            AdALogHelper.LIZLLL("ViewModelProvidersWrapper", " unknown error ", th);
            return viewModelProviderOf;
        }
    }
}
