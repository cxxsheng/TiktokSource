package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.SpecificMsgListViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398100FcT {
    public static SpecificMsgListViewModel LIZ(int i, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (i != 2) {
            if (i != 3) {
                SpecificMsgListViewModel specificMsgListViewModel = (SpecificMsgListViewModel) ViewModelProviders.of(activity).get(SpecificMsgListViewModel.class);
                specificMsgListViewModel.b = activity;
                specificMsgListViewModel.p = i;
                return specificMsgListViewModel;
            }
            ViewModel viewModel = ViewModelProviders.of(activity).get((Class<ViewModel>) C398120FcV.class);
            SpecificMsgListViewModel specificMsgListViewModel2 = (SpecificMsgListViewModel) viewModel;
            specificMsgListViewModel2.b = activity;
            specificMsgListViewModel2.p = i;
            return (SpecificMsgListViewModel) viewModel;
        }
        ViewModel viewModel2 = ViewModelProviders.of(activity).get((Class<ViewModel>) C398110FcU.class);
        SpecificMsgListViewModel specificMsgListViewModel3 = (SpecificMsgListViewModel) viewModel2;
        specificMsgListViewModel3.b = activity;
        specificMsgListViewModel3.p = i;
        return (SpecificMsgListViewModel) viewModel2;
    }
}
