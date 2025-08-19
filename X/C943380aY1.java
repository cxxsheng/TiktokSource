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
import com.ss.android.ugc.pendant_base.playlet_tab.network.IPlayletTabNetApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* renamed from: X.0aY1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943380aY1 {
    public static final IPlayletTabNetApi LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (IPlayletTabNetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(IPlayletTabNetApi.class);
    }

    public static Disposable LIZ(JSONObject bodyJson, Function1 onSuccess, Function1 onFailed) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(bodyJson, "bodyJson");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        IPlayletTabNetApi iPlayletTabNetApi = LIZ;
        try {
            jsonObject = (JsonObject) GsonHolder.LIZIZ().getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(bodyJson), JsonObject.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla28.n.pla122", "gerebo", "java/lang/Throwable", ProfileManager.VERSION);
            jsonObject = new JsonObject();
        }
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), jsonObject.toString());
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        return iPlayletTabNetApi.getPlayletTabTaskInfo("/aweme/ug/lite/playlet/done/read", requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(onSuccess, (Function1<Object, Unit>) onFailed, (Function1<Object, Unit>) 133), 257), new AConsumerS109S0100000_22((Function1) new ALambdaS888S0100000_4(onFailed, 802), 257));
    }
}
