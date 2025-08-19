package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListOtherVM;

/* renamed from: X.0FFC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FFC {
    public static MateSimpleListOtherVM LIZ(LifecycleOwner lifecycleOwner) {
        ViewModel viewModel = null;
        if (lifecycleOwner == null) {
            return null;
        }
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner).get((Class<ViewModel>) MateSimpleListOtherVM.class);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner).get((Class<ViewModel>) MateSimpleListOtherVM.class);
        }
        return (MateSimpleListOtherVM) viewModel;
    }
}
