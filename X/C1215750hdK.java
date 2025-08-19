package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215750hdK extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;
    public String c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1215750hdK(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "open_short_video";
        this.b = IBridgeMethod.Access.PRIVATE;
        this.c = "";
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(C1215880hdX event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.c)) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("play_state", event.LIZIZ);
            jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
            jSONObject2.put("current_item_id", event.LIZLLL);
            jSONObject2.put("react_id", this.c);
            jSONObject.put("data", jSONObject2);
            jSONObject.put("eventName", "video_state_change");
            sendEvent("notification", jSONObject);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean z;
        String str;
        String str2;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (!h.LIZ()) {
            return;
        }
        if (params.has("current_item_id") && params.has("item_ids") && params.has("react_id")) {
            this.c = params.optString("react_id");
            String strOptString = params.optString("current_item_id");
            JSONArray jSONArrayOptJSONArray = params.optJSONArray("item_ids");
            JSONArray jSONArrayOptJSONArray2 = params.optJSONArray("item_cids");
            String strOptString2 = params.optString("enter_from");
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("log");
            JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("raw_ad_map");
            if (jSONObjectOptJSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            String strOptString3 = params.optString("live_aweme_item");
            if (strOptString3 != null && strOptString3.length() != 0) {
                try {
                    aweme = (Aweme) GsonHolder.LIZIZ().getGson().fromJson(strOptString3, Aweme.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.OpenShortVideoMethod", "paaw", "java/lang/Exception", ProfileManager.VERSION);
                    C1181120gjT.LIZJ("open_short_video", "", e);
                    aweme = null;
                }
                C1321460kNp.LIZ = aweme;
                z = true;
            } else {
                z = false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("id", strOptString);
            bundle.putString("react_session_id", this.c);
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                IntRange intRangeUntil = RangesKt___RangesKt.until(0, length);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    arrayList.add(jSONArrayOptJSONArray.get(((IntIterator) it).nextInt()));
                }
                bundle.putString("ids", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                IntRange intRangeUntil2 = RangesKt___RangesKt.until(0, length);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil2, 10));
                Iterator<Integer> it2 = intRangeUntil2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(jSONArrayOptJSONArray2.get(((IntIterator) it2).nextInt()));
                }
                bundle.putString("cids", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                bundle.putString("rawAdMap", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            if (params.has("current_time")) {
                bundle.putInt("video_current_position", (int) (params.optDouble("current_time") * 1000.0f));
            }
            if (strOptString2 != null && strOptString2.length() != 0) {
                bundle.putString("enter_from", strOptString2);
            }
            if (params.has("tracker_data")) {
                bundle.putString("tracker_data", params.optString("tracker_data"));
            }
            if (z) {
                str = "from_search_lynx_user";
            } else {
                str = "commerce_general";
            }
            bundle.putString("video_from", str);
            bundle.putString("from_group_id", params.optString("from_group_id"));
            bundle.putString("carrier_type", params.optString("carrier_type"));
            bundle.putString("refer_commodity_id", params.optString("refer_commodity_id"));
            bundle.putString("data_type", params.optString("data_type"));
            bundle.putString("previous_page", params.optString("previous_page"));
            bundle.putString("enter_method", params.optString("enter_method"));
            bundle.putString("live_enter_method", params.optString("enter_method"));
            bundle.putString("anchor_id", params.optString("anchor_id"));
            if (jSONObjectOptJSONObject != null) {
                bundle.putString("search_result_id", jSONObjectOptJSONObject.optString("search_result_id"));
                bundle.putString("impr_id", jSONObjectOptJSONObject.optString("impr_id"));
                bundle.putString("search_id", jSONObjectOptJSONObject.optString("search_id"));
                bundle.putString("feed_param_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                bundle.putString("search_params", jSONObjectOptJSONObject.optString("search_params"));
            }
            String str3 = this.c;
            if (str3 != null) {
                EventBusWrapper.post(new C892800YtX(str3, params));
            }
            if (z) {
                bundle.putString("video_from", "from_search_lynx_user");
                bundle.putInt("search_result_level", 2);
                str2 = "//detail/live";
            } else {
                bundle.putString("video_from", "commerce_general");
                str2 = "//aweme/detail";
            }
            if (Intrinsics.areEqual(strOptString2, "interactive_AI_page")) {
                bundle.putString("video_from", "interactive_AI_page");
            }
            String strOptString4 = params.optString("biz_params");
            Intrinsics.checkNotNull(strOptString4);
            if (strOptString4.length() > 0) {
                bundle.putString("biz_params", strOptString4);
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), str2);
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        iReturn.onRawSuccess(jSONObject);
    }
}
