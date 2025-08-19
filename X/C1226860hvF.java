package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.recent.RecentlyUpdateViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226860hvF {
    public static final C1226860hvF LIZ = new C1226860hvF();

    public static DmtStatusView.Builder LIZ(Context context, RecentlyUpdateViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(context, new ACListenerS40S0100000_2(viewModel, 2248));
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.LJFF(" ");
        builder.desc(R.string.__res_0x7f113259);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f113274, new ACListenerS40S0100000_2(context, 2247));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        return builderCreateDefaultBuilder;
    }
}
