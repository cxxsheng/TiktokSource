package X;

import Y.AConsumerS109S0100000_22;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.pendant_base.playlet_video.net.IPlayletVideoNetApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* renamed from: X.0aY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943410aY4 {
    public static final IPlayletVideoNetApi LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (IPlayletVideoNetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(IPlayletVideoNetApi.class);
    }

    public static void LIZIZ(int i, String enterFrom, Function1 onSuccess, Function1 onFailed) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        LIZ.doReadTaskGet("/aweme/ug/lite/mini_series/read_task/get", enterFrom, Integer.valueOf(i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(onSuccess, (Function1<Object, Unit>) onFailed, (Function1<Object, Unit>) 135), 258), new AConsumerS109S0100000_22((Function1) new ALambdaS888S0100000_4(onFailed, 804), 258));
    }

    public static void LIZ(String enterFrom, int i, int i2, Function1 onSuccess, Function1 onFailed) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        IPlayletVideoNetApi iPlayletVideoNetApi = LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("task_id", i);
        jSONObject.put("inspire_type", i2);
        try {
            jsonObject = (JsonObject) GsonHolder.LIZIZ().getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), JsonObject.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.ne.pla63", "gerebo", "java/lang/Throwable", ProfileManager.VERSION);
            jsonObject = new JsonObject();
        }
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), jsonObject.toString());
        Intrinsics.checkNotNull(requestBodyCreate);
        iPlayletVideoNetApi.doReadTaskPost("/aweme/ug/lite/mini_series/read_task/done", requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(onSuccess, (Function1<Object, Unit>) onFailed, (Function1<Object, Unit>) 134), 258), new AConsumerS109S0100000_22((Function1) new ALambdaS888S0100000_4(onFailed, 803), 258));
    }
}
