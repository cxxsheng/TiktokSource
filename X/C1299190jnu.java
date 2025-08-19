package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferSendViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jnu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299190jnu {
    @JvmStatic
    public static TransferSendViewModel LIZ(FragmentActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (TransferSendViewModel) ViewModelProviders.of(ctx).get(TransferSendViewModel.class);
    }
}
