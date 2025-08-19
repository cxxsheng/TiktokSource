package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.videocover.ProfileVideoCoverPreviewActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540090L0a {
    public static void LIZ(Fragment fragment, Aweme aweme, String enterFrom, int i, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (fragment.getActivity() == null) {
            return;
        }
        ProfileVideoCoverPreviewActivity.c = aweme;
        Intent intent = new Intent(fragment.getActivity(), (Class<?>) ProfileVideoCoverPreviewActivity.class);
        intent.putExtra("preview_mode", i);
        intent.putExtra("open_action_sheet", z);
        intent.putExtra("enter_from", enterFrom);
        fragment.startActivityForResult(intent, i2);
    }

    public static void LIZIZ(FragmentActivity context, Aweme aweme, String enterFrom, int i, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ProfileVideoCoverPreviewActivity.c = aweme;
        Intent intent = new Intent(context, (Class<?>) ProfileVideoCoverPreviewActivity.class);
        intent.putExtra("preview_mode", i);
        intent.putExtra("open_action_sheet", z);
        intent.putExtra("enter_from", enterFrom);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent, i2);
    }
}
