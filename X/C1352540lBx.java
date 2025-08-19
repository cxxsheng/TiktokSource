package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352540lBx {
    public static CutSameTemplateViewModel LIZ(ViewModelProvider viewModelProvider, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewModelProvider == null) {
            viewModelProvider = ViewModelProviders.of(activity);
        }
        return (CutSameTemplateViewModel) viewModelProvider.get(CutSameTemplateViewModel.class);
    }
}
