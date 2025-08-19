package X;

import Y.AObjectS175S0100000_38;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10VO, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10VO implements C10VR {
    public final C10VT a;
    public final ProfileMoreItemViewModel b;
    public User c;

    public boolean LIZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return false;
    }

    public C10VO(C10VT helper) {
        ProfileMoreItemViewModel profileMoreItemViewModelLIZ;
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.a = helper;
        if (Intrinsics.areEqual(helper.getExtra().get("enter_from"), "profile_avatar_detail")) {
            ProfileMoreItemViewModel.Companion companion = ProfileMoreItemViewModel.Companion;
            FragmentActivity windowContext = helper.getWindowContext();
            companion.getClass();
            profileMoreItemViewModelLIZ = ProfileMoreItemViewModel.Companion.LIZIZ(windowContext);
        } else {
            ProfileMoreItemViewModel.Companion companion2 = ProfileMoreItemViewModel.Companion;
            Fragment windowPartentFragment = helper.getWindowPartentFragment();
            companion2.getClass();
            profileMoreItemViewModelLIZ = ProfileMoreItemViewModel.Companion.LIZ(windowPartentFragment);
        }
        this.b = profileMoreItemViewModelLIZ;
        this.c = profileMoreItemViewModelLIZ.getUser();
        profileMoreItemViewModelLIZ.ql1().observe(helper.getWindowContext(), new AObjectS175S0100000_38(this, 167));
    }
}
