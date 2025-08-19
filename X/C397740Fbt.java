package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397740Fbt {
    /* JADX WARN: Multi-variable type inference failed */
    public static CallingInviteFriendViewModelV2 LIZ(BaseSelectFragment vmOwner, FragmentActivity lifecycleOwner) {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(vmOwner, "vmOwner");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        AFLambdaS360S0000000_8 aFLambdaS360S0000000_8 = AFLambdaS360S0000000_8.get$arr$(217);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, vmOwner.f10833m).get(CallingInviteFriendViewModelV2.class.getName(), (Class<ViewModel>) CallingInviteFriendViewModelV2.class);
            aFLambdaS360S0000000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, vmOwner.f10833m).get(CallingInviteFriendViewModelV2.class.getName(), (Class<ViewModel>) CallingInviteFriendViewModelV2.class);
            aFLambdaS360S0000000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (CallingInviteFriendViewModelV2) viewModel;
    }
}
