package X;

import Y.AObjectS159S0100000_21;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895350Yxe extends C900150ZCw {
    public long l;

    @Override // X.C900150ZCw, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H<C898510Z6o> c0z4h = this.d;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 328));
        }
    }

    @Override // X.C900150ZCw
    public final void I0(C898510Z6o c898510Z6o, boolean z) {
        C1207750hQQ c1207750hQQ;
        String imprId;
        String str;
        String str2;
        LogPbBean logPb;
        String str3;
        String str4;
        String str5;
        String str6;
        BusinessConfig businessConfig;
        Map<String, String> nextPage;
        LogPbBean logPb2;
        FragmentActivity fragmentActivity;
        SearchAiEntityViewModel searchAiEntityViewModel;
        C0ZHL c0zhlB0 = B0();
        Fragment fragment = null;
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (searchAiEntityViewModel = (SearchAiEntityViewModel) new ViewModelProvider(fragmentActivity).get(SearchAiEntityViewModel.class)) != null) {
            c1207750hQQ = searchAiEntityViewModel.a;
        } else {
            c1207750hQQ = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.l;
        if (c898510Z6o == null || (logPb2 = c898510Z6o.getLogPb()) == null || (imprId = logPb2.getImprId()) == null) {
            imprId = "";
        }
        if (TextUtils.isEmpty(imprId) && (c898510Z6o == null || (businessConfig = c898510Z6o.c) == null || (nextPage = businessConfig.getNextPage()) == null || (imprId = nextPage.get("search_id")) == null)) {
            imprId = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c1207750hQQ != null) {
            str = c1207750hQQ.LIZLLL;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (c1207750hQQ != null) {
            str2 = c1207750hQQ.LJFF;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (c898510Z6o != null) {
            logPb = c898510Z6o.getLogPb();
        } else {
            logPb = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", logPb);
        if (c1207750hQQ != null) {
            str3 = c1207750hQQ.LJIIIZ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
        if (c1207750hQQ != null) {
            str4 = c1207750hQQ.LIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_keyword", str4);
        eventMapBuilderNewBuilder.appendParam("search_session_id", C1IUN.LIZJ.getSearchSessionId());
        if (c1207750hQQ != null) {
            str5 = c1207750hQQ.LIZIZ;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("conversation_id", str5);
        eventMapBuilderNewBuilder.appendParam("conversation_rank", "");
        eventMapBuilderNewBuilder.appendParam("search_type", "ai_chat_search");
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        if (c1207750hQQ != null) {
            str6 = c1207750hQQ.LIZJ;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("pre_search_id", str6);
        eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            fragment = c0zhlB02.LIZIZ;
        }
        Map mapLIZ = C897670Z3i.LIZ(fragment, "c556164.d0");
        if (mapLIZ != null) {
            for (Map.Entry entry : mapLIZ.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module.SearchAiEntityMobEventModule", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module.SearchAiEntityMobEventModule", "sendSearchMobEvent", "(Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/SearchFeedModel;ZLcom/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/page/module/net/NewRequestParamsWrapper;)V", "0");
    }
}
