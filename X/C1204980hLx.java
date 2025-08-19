package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0hLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204980hLx extends BaseQueryCardPresenter {
    public View g;
    public TextView h;
    public SearchAiQueryData i;

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter
    public final void Y(QueryBindingStateViewModel.BindStat data) {
        SearchAiQueryData searchAiQueryDataU;
        String conversationId;
        Integer conversationRank;
        String searchId;
        String str;
        AiConversationInfo aiConversationInfo;
        AiConversationInfo aiConversationInfo2;
        TextView textView;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data == QueryBindingStateViewModel.BindStat.ON_BIND && (searchAiQueryDataU = U()) != null) {
            Integer numValueOf = null;
            if (this.g == null) {
                View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w29)).inflate();
                this.g = viewInflate;
                if (viewInflate != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._27k_res_0x7f0abd58);
                } else {
                    textView = null;
                }
                this.h = textView;
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 3676));
                }
            }
            this.i = searchAiQueryDataU;
            TextView textView2 = this.h;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n            conv: ");
                AiCardClientDataHolder localData = searchAiQueryDataU.getLocalData();
                if (localData == null || (aiConversationInfo2 = localData.q) == null || (conversationId = aiConversationInfo2.getConversationId()) == null) {
                    AiQueryBubbleInfo bubbleInfo = searchAiQueryDataU.getBubbleInfo();
                    if (bubbleInfo != null) {
                        conversationId = bubbleInfo.getConversationId();
                    } else {
                        conversationId = null;
                    }
                }
                sb.append(conversationId);
                sb.append("|\n                  ");
                AiCardClientDataHolder localData2 = searchAiQueryDataU.getLocalData();
                if (localData2 == null || (aiConversationInfo = localData2.q) == null || (conversationRank = aiConversationInfo.getConversationRank()) == null) {
                    AiQueryBubbleInfo bubbleInfo2 = searchAiQueryDataU.getBubbleInfo();
                    if (bubbleInfo2 != null) {
                        conversationRank = bubbleInfo2.getConversationRank();
                    } else {
                        conversationRank = null;
                    }
                }
                sb.append(conversationRank);
                sb.append("\n            ids: ");
                AiCardClientDataHolder localData3 = searchAiQueryDataU.getLocalData();
                if (localData3 == null || (searchId = localData3.c) == null) {
                    AiQueryBubbleInfo bubbleInfo3 = searchAiQueryDataU.getBubbleInfo();
                    if (bubbleInfo3 != null) {
                        searchId = bubbleInfo3.getSearchId();
                    } else {
                        searchId = null;
                    }
                }
                sb.append(searchId);
                sb.append(" | ");
                AiCardClientDataHolder localData4 = searchAiQueryDataU.getLocalData();
                if (localData4 != null) {
                    str = localData4.p;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" |\n                 ");
                AiCardClientDataHolder localData5 = searchAiQueryDataU.getLocalData();
                if (localData5 != null) {
                    numValueOf = Integer.valueOf(localData5.a);
                }
                sb.append(numValueOf);
                textView2.setText(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
            }
            TextView textView3 = this.h;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f060198));
            }
        }
    }
}
