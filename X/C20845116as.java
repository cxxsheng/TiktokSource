package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.IGuideAINetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.IGuideNetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.OpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackResponseData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordResponseData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugRequest;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS80S2100000_42;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16as, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20845116as {
    public static final /* synthetic */ C20845116as LIZ = new C20845116as();

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FuY] */
    public static C2326031FuY LIZ(String str, final OpType opType, String str2, Context context) {
        Intrinsics.checkNotNullParameter(opType, "opType");
        final IGuideNetAPI iGuideNetAPI = (IGuideNetAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ecom.snssdk.com").build().create(IGuideNetAPI.class);
        final Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS80S2100000_42(str, str2, context, 1));
        return new InterfaceC2325711Fu2() { // from class: X.1FuY
            @Override // X.InterfaceC2325711Fu2
            public final Observable<SearchWordResponseData> getSearchWord(SearchWordRequestData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return iGuideNetAPI.getSearchWord(data);
            }

            @Override // X.InterfaceC2325711Fu2
            public final Observable<SubmitFeedBackResponseData> postSubmitFeedback(SubmitFeedBackRequestData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return iGuideNetAPI.postSubmitFeedback(data);
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<C965790b8A> getDynamicData(C21324518Qm request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return iGuideNetAPI.getDynamicData(C21324518Qm.LIZ(request, BtmExtKt.toMap(lazy.getValue())));
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<TypedInput> getDynamicStreamData(C805502yY data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return iGuideNetAPI.getDynamicStreamData(new C805502yY(BtmExtKt.toMap(lazy.getValue())));
            }

            @Override // X.InterfaceC2325711Fu2
            public final Observable<C965800b8B> getStaticData(C21324518Qm request) {
                Intrinsics.checkNotNullParameter(request, "request");
                Observable<C965800b8B> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0bPz
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<C965800b8B> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.onNext(new C965800b8B(0, null, new C965810b8C(null, ToolsKt.LJJIIZ(new C2325221FtF(null, null, null, null, null, null, -1, null, new C964180b5Z(CollectionsKt__CollectionsJVMKt.listOf(new C1018870cVm("https://lf3-static.bytednsdoc.com/obj/eden-cn/upkv/ljhwZthlaukjlkulzlp/shopping_guide_ai_bot/toolbar_icon_more.png", "{\"popover_list\":[{\"action_params\":\"\",\"action_type\":\"clear_history\",\"icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/upkv/ljhwZthlaukjlkulzlp/shopping_guide_ai_bot/toolbar_icon_clear.png\",\"icon_light\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/upkv/ljhwZthlaukjlkulzlp/shopping_guide_ai_bot/toolbar_icon_clear_light.png\",\"text\":\"清空历史\"},{\"action_params\":\"{\\\"scheme\\\": \\\"aweme://webview/?url=https%3A%2F%2Fschool.jinritemai.com%2Fdoudian%2Fweb%2Farticle%2FaHyhYTmN5whH&trans_status_bar=0&use_webview_title=1&nav_bar_color=%23161823FF&title_color=%23FFFFFFFF&status_bar_bg_color=%23161823FF&status_font_mode=light&disable_pia=true\\\"}\",\"action_type\":\"scheme\",\"icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/upkv/ljhwZthlaukjlkulzlp/shopping_guide_ai_bot/toolbar_icon_rule.png\",\"text\":\"用户协议\",\"icon_light\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/upkv/ljhwZthlaukjlkulzlp/shopping_guide_ai_bot/toolbar_icon_rule_light.png\"}]}", "show_popover"))), null, null, null))), null));
                        it.onComplete();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<InputSuggestSugResponse> getSugList(InputSuggestSugRequest data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return iGuideNetAPI.getSugList(data);
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<TypedInput> LIZ(JSONObject jSONObject) throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (jSONObject != null) {
                    jSONObject.put("op_type", opType.getValue());
                }
                RequestContext requestContext = new RequestContext();
                IGuideAINetAPI.LIZ.getClass();
                requestContext.timeout_read = C19854312fS.LIZIZ();
                if (jSONObject != null) {
                    jSONObject.put("param_extra", lazy.getValue());
                }
                IGuideNetAPI iGuideNetAPI2 = iGuideNetAPI;
                MediaType mediaType = MediaType.parse("application/json");
                if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                RequestBody requestBodyCreate = RequestBody.create(mediaType, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
                return iGuideNetAPI2.postChat(requestBodyCreate, requestContext);
            }

            @Override // X.InterfaceC2325711Fu2
            public final Call<TipSugResponse> getSugList(int i, String sessionId, String str3) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return iGuideNetAPI.getSugList(i, sessionId, str3);
            }
        };
    }
}
