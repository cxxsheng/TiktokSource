package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS100S0110000_32;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "banner动态化后不使用")
/* renamed from: X.0mxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420390mxO extends BaseStatefulMethod<JSONObject, Object> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        final JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = Single.fromCallable(new Callable() { // from class: X.01pE
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objCreateFailure;
                Object objCreateFailure2;
                Object objCreateFailure3;
                try {
                    objCreateFailure = JSONObjectProtectorUtils.getString(params, "gift_extra");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.j.met1.SaveGiftExtraDataToNativeMethod$invoke$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str = (String) objCreateFailure;
                try {
                    objCreateFailure2 = (JsonObject) GsonHelper.get().fromJson(str, JsonObject.class);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.gi.pla.bu.j.met1.SaveGiftExtraDataToNativeMethod$invoke$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                ResultKt.throwOnFailure(objCreateFailure2);
                try {
                    objCreateFailure3 = (GiftExtraInfo) GsonHelper.get().fromJson(str, GiftExtraInfo.class);
                    Result.m1866constructorimpl(objCreateFailure3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.li.gi.pla.bu.j.met1.SaveGiftExtraDataToNativeMethod$invoke$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                ResultKt.throwOnFailure(objCreateFailure3);
                return new Pair(objCreateFailure3, objCreateFailure2);
            }
        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS100S0110000_32(Intrinsics.areEqual(params.optString("biz_type"), "market_mission_finish"), this, 2), 505), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1118), 505));
    }
}
