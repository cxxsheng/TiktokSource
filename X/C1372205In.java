package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05In, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1372205In {
    @JvmStatic
    public static SelfFansGroupViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (SelfFansGroupViewModel) ViewModelProviders.of(fragmentActivity).get(SelfFansGroupViewModel.class);
    }
}
