package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.paycard.SearchCardApi;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170930gT2 {
    public static ECSearchParam LIZ;
    public static SearchResultParam LIZIZ;
    public static final C1170900gSz LIZJ = new JsEventSubscriber() { // from class: X.0gSz
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
            String strAsString;
            String enterSearchFrom;
            String enterFromSecond;
            SearchEnterParam searchEnterParam;
            SearchEnterParam searchEnterParam2;
            XDynamic xDynamic;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            String enterFromSecond2 = null;
            if (params != null && (xDynamic = params.get("purchase_order_id")) != null) {
                strAsString = xDynamic.asString();
            } else {
                strAsString = null;
            }
            JSONObject jSONObject = new JSONObject();
            ECSearchParam eCSearchParam = C1170930gT2.LIZ;
            if (eCSearchParam != null) {
                enterSearchFrom = eCSearchParam.getEnterFrom();
            } else {
                enterSearchFrom = null;
            }
            if (TextUtils.isEmpty(enterSearchFrom)) {
                SearchResultParam searchResultParam = C1170930gT2.LIZIZ;
                if (searchResultParam != null && (searchEnterParam2 = searchResultParam.getSearchEnterParam()) != null) {
                    enterSearchFrom = searchEnterParam2.getEnterSearchFrom();
                } else {
                    enterSearchFrom = null;
                }
            }
            ECSearchParam eCSearchParam2 = C1170930gT2.LIZ;
            if (eCSearchParam2 != null) {
                enterFromSecond = eCSearchParam2.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            if (TextUtils.isEmpty(enterFromSecond)) {
                SearchResultParam searchResultParam2 = C1170930gT2.LIZIZ;
                if (searchResultParam2 != null && (searchEnterParam = searchResultParam2.getSearchEnterParam()) != null) {
                    enterFromSecond2 = searchEnterParam.getEnterFromSecond();
                }
                if (TextUtils.isEmpty(enterFromSecond2)) {
                    enterFromSecond = "xtab_homepage__homepage_top_tab";
                } else {
                    enterFromSecond = enterFromSecond2;
                }
            }
            try {
                jSONObject.putOpt("enter_from", enterSearchFrom);
                jSONObject.putOpt("enter_from_second", enterFromSecond);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.pay20.rec121", "resug1q", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            SearchCardApi.LIZ.getClass();
            SearchCardApi value = SearchCardApi.Companion.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            value.getSearchCardData("90506", strAsString, "ecom", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).enqueue(new Callback<String>() { // from class: X.0gT1
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                }

                /* JADX WARN: Removed duplicated region for block: B:61:0x0144  */
                @Override // com.bytedance.retrofit2.Callback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onResponse(com.bytedance.retrofit2.Call<java.lang.String> r13, com.bytedance.retrofit2.SsResponse<java.lang.String> r14) {
                    /*
                        Method dump skipped, instructions count: 326
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1170920gT1.onResponse(com.bytedance.retrofit2.Call, com.bytedance.retrofit2.SsResponse):void");
                }
            });
        }
    };

    public static boolean LIZ(Activity activity, String str) {
        String className = activity.getComponentName().getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) str, false, 2, (Object) null);
    }
}
