package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.pendant_base.api.PendantRequest;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.json.JSONException;

/* renamed from: X.0fd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138670fd0 implements PendantRequest {
    public static final C1138670fd0 LIZ = new C1138670fd0();
    public static final String LIZIZ;
    public static final PendantRequest LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ = strRelease;
        LIZJ = (PendantRequest) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(strRelease).build().create(PendantRequest.class);
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<Object>> watchScheduleTaskDone(JsonObject jsonObject) {
        return LIZJ.watchScheduleTaskDone(jsonObject);
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<String> activeProgressBar(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LIZJ.activeProgressBar(url);
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<C1133700fUz>> doneSwipeTask(JsonObject jsonObject) {
        Observable<C1139710feg<C1133700fUz>> observableObserveOn = LIZJ.doneSwipeTask(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<C1133700fUz>> doneSwipeTaskOnIo(JsonObject jsonObject) {
        Observable<C1139710feg<C1133700fUz>> observableSubscribeOn = LIZJ.doneSwipeTask(jsonObject).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<Object>> newbieTaskAccomplish(String str) {
        Observable<C1139710feg<Object>> observableObserveOn = LIZJ.newbieTaskAccomplish(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<C1133640fUt>> postAllowanceWatchTaskDone(JsonObject jsonObject) {
        Observable<C1139710feg<C1133640fUt>> observableObserveOn = LIZJ.postAllowanceWatchTaskDone(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<Object>> switchPendantType(JsonObject jsonObject) {
        Observable<C1139710feg<Object>> observableObserveOn = LIZJ.switchPendantType(jsonObject).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<C1129750fOc>> watchAdTaskDone(String url) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        if (TextUtils.isEmpty(url)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LuckyCatConfigManager.getInstance().getTaskAwardUrl());
            sb.append("read_top_view");
            String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(StringBuilderCache.release(sb), true);
            PendantRequest pendantRequest = LIZJ;
            Intrinsics.checkNotNull(strAddCommonParams);
            return pendantRequest.watchAdTaskDone(strAddCommonParams);
        }
        return LIZJ.watchAdTaskDone(url);
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<Object>> doneExternalGoldTask(String url, String taskKey) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        return LIZJ.doneExternalGoldTask(url, taskKey);
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<Object>> initExternalGoldWidget(String url, String reqFrom) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        return LIZJ.initExternalGoldWidget(url, reqFrom);
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<C1139710feg<C1133640fUt>> watchVideoTaskDone(String url, JsonObject jsonObject, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(url, "url");
        if (TextUtils.isEmpty(url)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LuckyCatConfigManager.getInstance().getTaskAwardUrl());
            sb.append("read");
            HttpUrl httpUrl = HttpUrl.parse(LuckyCatConfigManager.getInstance().addCommonParams(StringBuilderCache.release(sb), true));
            Intrinsics.checkNotNull(httpUrl);
            HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
            builderNewBuilder.addQueryParameter("launch_method", GoldBoosterDowngradeImpl.LIZ().getLaunchMethod());
            if (C0IJR.LIZIZ("com.eg.android.AlipayGphone")) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            builderNewBuilder.addQueryParameter("has_alipay", str2);
            PendantRequest pendantRequest = LIZJ;
            String string = builderNewBuilder.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (jsonObject == null) {
                jsonObject = new JsonObject();
            }
            return pendantRequest.watchVideoTaskDone(string, jsonObject, str);
        }
        PendantRequest pendantRequest2 = LIZJ;
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        return pendantRequest2.watchVideoTaskDone(url, jsonObject, str);
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<Object> postShoppingWatchTaskDone(String apiPath, String str, String str2, int i, String scmVersion, String str3) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(scmVersion, "scmVersion");
        Observable<Object> observableObserveOn = LIZJ.postShoppingWatchTaskDone(apiPath, str, str3, i, scmVersion, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.pendant_base.api.PendantRequest
    public final Observable<Object> postShoppingInnerWatchTaskDone(String apiPath, String str, String str2, String str3, int i, int i2, String str4) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Observable<Object> observableObserveOn = LIZJ.postShoppingInnerWatchTaskDone(apiPath, str, str2, str3, i, i2, str4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
