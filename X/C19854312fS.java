package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.IGuideAINetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.OpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackResponseData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordResponseData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugRequest;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS80S2100000_42;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12fS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19854312fS {
    public static final /* synthetic */ C19854312fS LIZ = new C19854312fS();

    @SettingPanel("请求超时时间")
    public static long LIZIZ() {
        Object obj = 15000L;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_ai_request_timeout_duration", Long.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.ne.igu", "get28llsho15aireq1tim14dur", "java/lang/Exception", ProfileManager.VERSION);
        }
        return ((Number) obj).longValue();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FuX] */
    public static C2326021FuX LIZ(String str, final OpType opType, String str2, Context context) {
        Intrinsics.checkNotNullParameter(opType, "opType");
        final IGuideAINetAPI iGuideAINetAPI = (IGuideAINetAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ecom.snssdk.com").build().create(IGuideAINetAPI.class);
        final Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS80S2100000_42(str, str2, context, 0));
        return new InterfaceC2325711Fu2() { // from class: X.1FuX
            @Override // X.InterfaceC2325711Fu2
            public final Observable<SearchWordResponseData> getSearchWord(SearchWordRequestData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return iGuideAINetAPI.getSearchWord(data);
            }

            @Override // X.InterfaceC2325711Fu2
            public final Observable<SubmitFeedBackResponseData> postSubmitFeedback(SubmitFeedBackRequestData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return iGuideAINetAPI.postSubmitFeedback(data);
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<C965790b8A> getDynamicData(C21324518Qm request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return iGuideAINetAPI.getDynamicData(C21324518Qm.LIZ(request, BtmExtKt.toMap(lazy.getValue())));
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<TypedInput> getDynamicStreamData(C805502yY data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return iGuideAINetAPI.getDynamicStreamData(new C805502yY(BtmExtKt.toMap(lazy.getValue())));
            }

            @Override // X.InterfaceC2325711Fu2
            public final Observable<C965800b8B> getStaticData(C21324518Qm request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return iGuideAINetAPI.getStaticData(C21324518Qm.LIZ(request, BtmExtKt.toMap(lazy.getValue())));
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<InputSuggestSugResponse> getSugList(InputSuggestSugRequest data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return iGuideAINetAPI.getSugList(data);
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<TypedInput> LIZ(JSONObject jSONObject) throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (jSONObject != null) {
                    jSONObject.put("op_type", opType.getValue());
                }
                RequestContext requestContext = new RequestContext();
                requestContext.timeout_read = C19854312fS.LIZIZ();
                if (jSONObject != null) {
                    jSONObject.put("param_extra", lazy.getValue());
                }
                IGuideAINetAPI iGuideAINetAPI2 = iGuideAINetAPI;
                MediaType mediaType = MediaType.parse("application/json");
                if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                RequestBody requestBodyCreate = RequestBody.create(mediaType, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
                return iGuideAINetAPI2.postChat(requestBodyCreate, requestContext);
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<TipSugResponse> getSugList(int i, String sessionId, String str3) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return iGuideAINetAPI.getSugList(i, sessionId, str3);
            }
        };
    }
}
