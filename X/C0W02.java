package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W02, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W02 {
    public static MutableLiveData LIZIZ() {
        return PrivacySettingViewModel.R.getValue();
    }

    public static PrivacySettingViewModel LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (PrivacySettingViewModel) ViewModelProviders.of(fragmentActivity).get(PrivacySettingViewModel.class);
    }
}
