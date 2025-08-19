package X;

import Y.AObserverS256S0100000_26;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hPT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207160hPT extends FeedKtAsyncPresenter {
    public boolean q;
    public final AObserverS256S0100000_26 r = new AObserverS256S0100000_26(this, 25);

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0hPS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1204600hLL.LIZ.removeObserver(this.a.r);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (getQuery().LJIIZILJ()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_show", LJJJJLI(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedAISearchPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedAISearchPresenter", "onPageSelected", "()V", "0");
            QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0hPR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1204600hLL.LIZ.observe(this.a.getQContext().lifecycleOwner(), this.a.r);
                }
            });
        }
    }

    public final Map<String, String> LJJJJLI() {
        String aid;
        String strOptString;
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        eventMapBuilderNewBuilder.appendParam("ai_chat_button_position", "on_avatar");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String strOptString2 = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(getView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry entry : MapsKt__MapsKt.toMap(btmSDK.createReportParams("a1128.b0438.c925375.d0", pageFinderVia)).entrySet()) {
            Object value = entry.getValue();
            if (value != null && (string = value.toString()) != null) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), string);
            }
        }
        if (Intrinsics.areEqual(this.h, "general_search")) {
            JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(LJJIZ().LJJ().getSearchParams());
            if (jSONObjectOrNull != null) {
                strOptString = jSONObjectOrNull.optString("outer_search_id");
            } else {
                strOptString = null;
            }
            eventMapBuilderNewBuilder.appendParam("search_id", strOptString);
            JSONObject jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(LJJIZ().LJJ().getSearchParams());
            if (jSONObjectOrNull2 != null) {
                strOptString2 = jSONObjectOrNull2.optString("outer_search_keyword");
            }
            eventMapBuilderNewBuilder.appendParam("search_query", strOptString2);
        }
        return eventMapBuilderNewBuilder.builder();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().LJJ(new ALambdaS857S0100000_26(this, 285));
    }
}
