package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.RequestContext;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VCAudioResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionApi;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionApi$Companion$downloadVoiceConversion$2$intercept$1;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.HttpUrl;

/* renamed from: X.0zSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901010zSa {
    public static Object LIZ(String str, List list, List list2, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        JsonArray jsonArray = new JsonArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jsonArray.add((String) it.next());
        }
        JsonArray jsonArray2 = new JsonArray();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            jsonArray2.add((String) it2.next());
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("format", "aac");
        VoiceConversionApi$Companion$downloadVoiceConversion$2$intercept$1 voiceConversionApi$Companion$downloadVoiceConversion$2$intercept$1 = new Interceptor() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionApi$Companion$downloadVoiceConversion$2$intercept$1
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse intercept(Interceptor.Chain chain) {
                Request request = chain.request();
                HttpUrl httpUrl = HttpUrl.parse(request.getUrl());
                if (httpUrl != null) {
                    HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                    builderNewBuilder.removeAllQueryParameters("channel");
                    String string = builderNewBuilder.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Request.Builder builderNewBuilder2 = request.newBuilder();
                    builderNewBuilder2.url(string);
                    request = builderNewBuilder2.build();
                }
                return chain.proceed(request);
            }
        };
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(voiceConversionApi$Companion$downloadVoiceConversion$2$intercept$1);
        VoiceConversionApi.Api api = (VoiceConversionApi.Api) CreativeNetworkFactory.LIZ("https://sami.bytedance.com", VoiceConversionApi.Api.class, 1109, c0gh8);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("appkey", str);
        jsonObject2.add("vids", jsonArray);
        jsonObject2.add("speakers", jsonArray2);
        jsonObject2.add("audio_config", jsonObject);
        jsonObject2.addProperty("response_type", Boxing.boxInt(1));
        RequestContext requestContext = new RequestContext();
        requestContext.force_handle_response = true;
        try {
            SsResponse<VCAudioResponse> ssResponseExecute = api.downloadVoiceConversion(jsonObject2, requestContext).execute();
            VCAudioResponse vCAudioResponseBody = ssResponseExecute.body();
            if (vCAudioResponseBody == null && ssResponseExecute.errorBody() != null) {
                Gson gson = GsonUtil.getGson();
                TypedInput typedInputErrorBody = ssResponseExecute.errorBody();
                Intrinsics.checkNotNull(typedInputErrorBody, "null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
                byte[] bytes = ((TypedByteArray) typedInputErrorBody).getBytes();
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                vCAudioResponseBody = (VCAudioResponse) gson.fromJson(new String(bytes, Charsets.UTF_8), VCAudioResponse.class);
            }
            C0SJA c0sja = C0SJA.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadVoiceConversion-->realBody:");
            sb.append(vCAudioResponseBody);
            ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
            Result.m1866constructorimpl(vCAudioResponseBody);
            safeContinuation.resumeWith(vCAudioResponseBody);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.aud1.vc.voi14", "dowvoicon43", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
