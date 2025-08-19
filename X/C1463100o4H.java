package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.LiveOpenFeaturePanelViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o4H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463100o4H {
    @JvmStatic
    public static AbsOpenFeaturePanelViewModel LIZ(Fragment fragment) {
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (absOpenFeaturePanelViewModel = (AbsOpenFeaturePanelViewModel) ViewModelProviders.of(activity).get(LiveOpenFeaturePanelViewModel.class)) == null) {
            return (AbsOpenFeaturePanelViewModel) ViewModelProviders.of(fragment).get(LiveOpenFeaturePanelViewModel.class);
        }
        return absOpenFeaturePanelViewModel;
    }
}
