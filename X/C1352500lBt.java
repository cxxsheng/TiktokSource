package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352500lBt {
    public static CutSameMaterialViewModel LIZ(ViewModelProvider viewModelProvider, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewModelProvider == null) {
            viewModelProvider = ViewModelProviders.of(activity);
        }
        return (CutSameMaterialViewModel) viewModelProvider.get(CutSameMaterialViewModel.class);
    }
}
