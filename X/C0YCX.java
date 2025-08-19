package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.detail.model.DetailCityCardModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.util.SearchMixFeedMobHelper;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0YCX, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YCX extends AbstractC1506330pC0 {
    public final String a;
    public boolean b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.b) {
            this.b = false;
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        ComponentActivity componentActivity;
        Object objProvideInstance = getContextProviderFactory().provideInstance(Context.class);
        if ((objProvideInstance instanceof FragmentActivity) && (componentActivity = (ComponentActivity) objProvideInstance) != null) {
            componentActivity.getLifecycle().removeObserver(this);
        }
        C0YR2.LJII(SearchResultActivity.M);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YCX(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "enterCityCard";
    }

    public static void LIZIZ(JSONObject jSONObject) {
        DetailCityCardModel detailCityCardModel = new DetailCityCardModel();
        detailCityCardModel.LJJI().LIZ = jSONObject.optString("ala_src");
        detailCityCardModel.LJJI().LIZIZ = jSONObject.optString("keyword");
        detailCityCardModel.LJJI().LJFF = 0L;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("city_info");
        if (jSONObjectOptJSONObject != null) {
            detailCityCardModel.LJJI().LIZJ = jSONObjectOptJSONObject.optString("city_id");
            detailCityCardModel.LJJI().LIZLLL = jSONObjectOptJSONObject.optString("tab_id");
            detailCityCardModel.LJJI().LJ = jSONObjectOptJSONObject.optString("collection_id");
        }
        C562600LvD.LIZ = detailCityCardModel;
    }

    public final void LIZJ(JSONObject jSONObject) {
        int iHashCode;
        int iIntValue;
        ItemMobParam itemMobParamLIZ;
        ComponentActivity componentActivity;
        Bundle bundle = new Bundle();
        bundle.putString("video_from", "from_city_card");
        bundle.putString("previous_page", "from_city_card");
        bundle.putBoolean("report_play_time_in_detail", true);
        bundle.putInt("page_type", 9);
        bundle.putString("search_keyword", jSONObject.optString("keyword"));
        ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
        Lazy lazy = SearchTools.LIZ;
        Activity activityByContext = activityUtilActivity.getActivityByContext(SearchTools.LIZIZ());
        if (activityByContext != null) {
            iHashCode = activityByContext.hashCode();
        } else {
            iHashCode = -1;
        }
        bundle.putInt("enter_from_hash_code", iHashCode);
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("log");
        if (jSONObjectOptJSONObject != null) {
            bundle.putString("refer", jSONObjectOptJSONObject.optString("enter_from"));
            bundle.putString("enter_from", jSONObjectOptJSONObject.optString("enter_from"));
            Integer numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("rank", -1));
            if (numValueOf.intValue() >= 0 && 1 != 0 && (itemMobParamLIZ = SearchMixFeedMobHelper.LIZ(SearchResultActivity.M, (iIntValue = numValueOf.intValue()))) != null) {
                Object objProvideInstance = getContextProviderFactory().provideInstance(Context.class);
                if ((objProvideInstance instanceof FragmentActivity) && (componentActivity = (ComponentActivity) objProvideInstance) != null) {
                    componentActivity.getLifecycle().addObserver(this);
                }
                C878160YQh c878160YQh = C878160YQh.LIZ;
                itemMobParamLIZ.LJIIZILJ = iIntValue;
                String strOptString = jSONObjectOptJSONObject.optString("enter_from");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                itemMobParamLIZ.LJIIIZ(strOptString);
                String strOptString2 = jSONObjectOptJSONObject.optString("search_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                itemMobParamLIZ.LJIIZILJ(strOptString2);
                itemMobParamLIZ.LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.EnterCityCardMethod$register$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                        String strOptString3 = jSONObjectOptJSONObject.optString("search_result_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        return strOptString3;
                    }
                };
                itemMobParamLIZ.LJIIJJI(AFLambdaS362S0000000_9.get$arr$(106));
                AFLambdaS353S0000000_1 provider = AFLambdaS353S0000000_1.get$arr$(144);
                Intrinsics.checkNotNullParameter(provider, "provider");
                itemMobParamLIZ.LJJII = provider;
                itemMobParamLIZ.LJJIII = new ALambdaS905S0100000_21(jSONObjectOptJSONObject, 117);
                c878160YQh.LIZ(itemMobParamLIZ);
                AbstractC878150YQg abstractC878150YQg = new AbstractC878150YQg() { // from class: X.0YCY
                    @Override // X.AbstractC878150YQg
                    public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
                        String string;
                        if (itemMobParam == null || (string = Integer.valueOf(itemMobParam.LJIIZILJ).toString()) == null) {
                            return "";
                        }
                        return string;
                    }
                };
                C0YR2.LJI("video_play", "rank", abstractC878150YQg, SearchResultActivity.M);
                C0YR2.LJI("play_time", "rank", abstractC878150YQg, SearchResultActivity.M);
                C0YR2.LJI("video_play_finish", "rank", abstractC878150YQg, SearchResultActivity.M);
            }
        }
        Context context = getContext();
        if (context == null) {
            context = ActivityStack.getTopActivity();
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/detail");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0YCc
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                this.LIZ.b = true;
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) {
                this.LIZ.LIZLLL();
            }
        });
        smartRouteBuildRoute.open();
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            LIZIZ(params);
            LIZJ(params);
            iReturn.onSuccess(new JSONArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.ent57", "h", "java/lang/Exception", ProfileManager.VERSION);
            LIZLLL();
            C1166420gLl.LIZ(e, "EnterCityCardMethod");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
