package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.activity.CastInnerActivity;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerComponentExtension;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.extension.CastInnerDataExtension;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250371Cvo {
    public static final void LIZ(Context context, Aweme aweme, List<? extends Aweme> list, HashMap<String, String> extras) {
        String aid;
        Intrinsics.checkNotNullParameter(extras, "extras");
        Activity resumedActivity = ActivityStack.getResumedActivity();
        if (resumedActivity == null) {
            return;
        }
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        detailFeedParam.setAid(aid);
        detailFeedParam.setEnterFrom("screencast_inner_list");
        detailFeedParam.setEventType("screencast_inner_list");
        detailFeedParam.extra = extras;
        DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
        if (context == null) {
            context = resumedActivity;
        }
        DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
        detailFeedRouterBuildRoute.animConfig(new C1BGF(R.anim.__res_0x7f010486, Integer.valueOf(R.anim.__res_0x7f010485), null, Integer.valueOf(R.anim.__res_0x7f010484), 6));
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.dataExtension(CastInnerDataExtension.class, list);
        detailFeedRouterBuildRoute.componentExtension(CastInnerComponentExtension.class);
        detailFeedRouterBuildRoute.open(CastInnerActivity.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("use_portrait_list", Intrinsics.areEqual(extras.get("use_portrait_list"), "true") ? 1 : 0);
        jSONObject.put("enter_method", extras.get("enter_method"));
        jSONObject.put("cast_list_count", ((ArrayList) list).size());
        jSONObject.put("has_more", Intrinsics.areEqual(extras.get("has_more"), "true") ? 1 : 0);
        C2264901De9 castParams = C2264821De1.LIZJ(null, aweme);
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        C2264761Ddv.LIZ(jSONObject, castParams);
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_enter_inner_feed", jSONObject);
    }
}
