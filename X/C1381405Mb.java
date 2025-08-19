package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1381405Mb {
    @JvmStatic
    public static OtherPublicGroupViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (OtherPublicGroupViewModel) ViewModelProviders.of(fragmentActivity).get(OtherPublicGroupViewModel.class);
    }
}
