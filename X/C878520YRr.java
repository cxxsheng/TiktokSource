package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878520YRr {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C1347120l3D c1347120l3D, View view, String buttonType) {
        String cid;
        Intrinsics.checkNotNullParameter(c1347120l3D, "<this>");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("token_type", "tag");
        eventMapBuilderNewBuilder.appendParam("is_aladdin", 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
        eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
        eventMapBuilderNewBuilder.appendParam("impr_id", c1347120l3D.LJJJIL().LJIILJJIL);
        eventMapBuilderNewBuilder.appendParam("rank", c1347120l3D.q);
        eventMapBuilderNewBuilder.appendParam("search_id", c1347120l3D.LJJJIL().LJIIL);
        eventMapBuilderNewBuilder.appendParam("search_keyword", c1347120l3D.LJJJIL().LJFF);
        Challenge challenge = c1347120l3D.l;
        if (challenge != null) {
            cid = challenge.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", cid);
        eventMapBuilderNewBuilder.appendParam("log_pb", c1347120l3D.LJJJIL().LJIILLIIL);
        eventMapBuilderNewBuilder.appendParam("btm_id", EventTrackingUtils.getBtmMobParam("a1128.b3509.c631497.d77981", view));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        EventTrackingUtils.mergeSearchParamsFromDcm(mapBuilder, c1347120l3D.f3250m, Boolean.FALSE);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", mapBuilder, "com.ss.android.ugc.aweme.discover.adapter.challenge.SearchChallengeViewHolderExt", "com.ss.android.ugc.aweme.discover.adapter.challenge.SearchChallengeViewHolderExt", "sendSearchResultClickEvent", "(Lcom/ss/android/ugc/aweme/discover/adapter/SearchChallengeViewHolder;Landroid/view/View;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
