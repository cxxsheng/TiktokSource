package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SKN, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SKN {
    public final FragmentActivity LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C0SKN(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    public final void LIZIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C2268221DjV.LIZ().LJJLI().LJ(this.LIZ, model, "video_post_page");
        PublishMobHelper.LJI(model, "video_post_page", null, false, null);
    }

    public final void LIZ(VideoPublishEditModel model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.LIZJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        PublishMobHelper.LJI(model, "video_post_page", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("first_enter", str)));
        this.LIZJ = true;
        FragmentActivity activity = this.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, C717990RzG.LIZ(activity, model, null, "video_post_page"), 4);
        activity.overridePendingTransition(R.anim.bottom_in, R.anim.bottom_out);
    }
}
