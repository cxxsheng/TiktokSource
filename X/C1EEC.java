package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.commenttopbarcontentconsumption.ECVideoExpandContentFragment;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.commenttopbarcontentconsumption.VideoExpandContentParam;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EEC, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EEC {
    public static String LIZ = "";

    public static void LIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LIZ = C1027220cjF.LIZIZ().createDurationMonitor("ec_trend_feed_render_duration");
        C1027220cjF.LIZIZ().startOrStopMetricDurationMonitor(true, LIZ, "duration");
        C1027220cjF.LIZIZ().preloadLayout(context, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.layout.__res_0x7f0d0d92), Integer.valueOf(R.layout.__res_0x7f0d0d21), Integer.valueOf(R.layout.__res_0x7f0d0d20), Integer.valueOf(R.layout.__res_0x7f0d0d1e), Integer.valueOf(R.layout.__res_0x7f0d0d1d), Integer.valueOf(R.layout.__res_0x7f0d0d1b), Integer.valueOf(R.layout.__res_0x7f0d0d22), Integer.valueOf(R.layout.__res_0x7f0d0734), Integer.valueOf(R.layout.__res_0x7f0d0d1c)}), false);
        C1EED c1eed = ECVideoExpandContentFragment.Companion;
        Activity activity = (Activity) context;
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        C1EEE c1eee = VideoExpandContentParam.Companion;
        String mCurMonitorId = LIZ;
        c1eee.getClass();
        Intrinsics.checkNotNullParameter(mCurMonitorId, "mCurMonitorId");
        String strLJFF = C028B.LJFF(uri, "aweme_id");
        String str = "";
        if (strLJFF == null) {
            strLJFF = "";
        }
        String strLJFF2 = C028B.LJFF(uri, "enter_from");
        if (strLJFF2 == null) {
            strLJFF2 = "";
        }
        String strLJFF3 = C028B.LJFF(uri, "author_id");
        if (strLJFF3 != null) {
            str = strLJFF3;
        }
        VideoExpandContentParam videoExpandContentParam = new VideoExpandContentParam(C1027390cjW.LIZJ(C028B.LJFF(uri, "screen_size"), 0), C1027390cjW.LIZJ(C028B.LJFF(uri, "total_panel_height"), 0), C1027390cjW.LIZJ(C028B.LJFF(uri, "scene_id"), 1), new VideoDoubleFeedParam(mCurMonitorId, strLJFF, strLJFF2, str, C1027390cjW.LIZJ(C028B.LJFF(uri, "card_reform"), 0), C1027390cjW.LIZJ(C028B.LJFF(uri, "entrance_from"), 0), C028B.LJFF(uri, "label_name"), C028B.LJFF(uri, "entrance_info")));
        c1eed.getClass();
        ECVideoExpandContentFragment eCVideoExpandContentFragment = new ECVideoExpandContentFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("param_key", videoExpandContentParam);
        eCVideoExpandContentFragment.setArguments(bundle);
        eCVideoExpandContentFragment.showFragment(activity, supportFragmentManager);
    }
}
