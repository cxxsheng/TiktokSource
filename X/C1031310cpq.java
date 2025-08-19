package X;

import Y.ACListenerS37S0200000_24;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix.BottomBarConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix.SearchAISearchMoreCardModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031310cpq extends AbstractCachalotCard<SearchAISearchMoreCardModel> {
    public final TextView e;
    public SearchAISearchMoreCardModel f;
    public JSONObject g;
    public final View h;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.h;
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", LJJLIIIJJIZ(this.g), "com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix.SearchAiSearchMoreCard", "com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix.SearchAiSearchMoreCard", "mobShow", "(Lorg/json/JSONObject;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1031310cpq(CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context.LIZJ).inflate(R.layout.__res_0x7f0d2f18, (ViewGroup) null);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xcs);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = (int) C938603ev.LIZ(8);
        marginLayoutParams.rightMargin = (int) C938603ev.LIZ(8);
        marginLayoutParams.leftMargin = (int) C938603ev.LIZ(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS37S0200000_24(context, this, 105));
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        this.h = viewInflate;
    }

    public static JSONObject LJJLIIIJJIZ(JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("impr_id");
        } else {
            strOptString = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("enter_from");
        } else {
            strOptString2 = null;
        }
        jSONObject2.put("enter_from", strOptString2);
        jSONObject2.put("impr_id", strOptString);
        jSONObject2.put("is_aladdin", ProfileManager.VERSION);
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        jSONObject2.put("log_pb", GsonUtil.toJson(logPbBean));
        jSONObject2.put("rank", "0");
        jSONObject2.put("search_id", strOptString);
        if (jSONObject != null) {
            strOptString3 = jSONObject.optString("search_keyword");
        } else {
            strOptString3 = null;
        }
        jSONObject2.put("search_keyword", strOptString3);
        if (jSONObject != null) {
            strOptString4 = jSONObject.optString("search_result_id");
        } else {
            strOptString4 = null;
        }
        jSONObject2.put("search_result_id", strOptString4);
        if (jSONObject != null) {
            strOptString5 = jSONObject.optString("token_type");
        }
        jSONObject2.put("token_type", strOptString5);
        return jSONObject2;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        String content;
        BottomBarConfig bottomBarConfigLJJLIIIJLJLI;
        SearchAISearchMoreCardModel searchAISearchMoreCardModel = (SearchAISearchMoreCardModel) obj;
        TextView textView = this.e;
        if (textView != null) {
            if (searchAISearchMoreCardModel != null && (bottomBarConfigLJJLIIIJLJLI = searchAISearchMoreCardModel.LJJLIIIJLJLI()) != null) {
                content = bottomBarConfigLJJLIIIJLJLI.getContent();
            } else {
                content = null;
            }
            textView.setText(content);
        }
        this.f = searchAISearchMoreCardModel;
        this.g = jSONObject;
    }
}
