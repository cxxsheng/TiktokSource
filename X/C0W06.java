package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W06, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0W06 implements C0W08 {
    public final FragmentActivity a;
    public final PrivacySettingViewModel b;

    public C0W06(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.a = fragmentActivity;
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        this.b = C0W02.LIZ(fragmentActivity);
    }
}
