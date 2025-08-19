package X;

import Y.ACallableS1S1001000_19;
import Y.AConsumerS106S0100000_19;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.utils.PrivacyItemClickMobParams;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820240Vzn {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0;
    }

    public static String LIZJ(FragmentActivity context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            i = R.string.__res_0x7f116c5f;
        } else {
            i = R.string.__res_0x7f116c5e;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LIZLLL(String event, PrivacyItemClickMobParams mobParams) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        String enterFrom = mobParams.getEnterFrom();
        if (enterFrom != null && enterFrom.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        }
        String previousPage = mobParams.getPreviousPage();
        if (previousPage != null && previousPage.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        }
        String enterMethod = mobParams.getEnterMethod();
        if (enterMethod != null && enterMethod.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        }
        Boolean fromStatus = mobParams.getFromStatus();
        String str2 = "on";
        if (fromStatus != null) {
            if (fromStatus.booleanValue()) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("from_status", str);
        }
        Boolean toStatus = mobParams.getToStatus();
        if (toStatus != null) {
            if (!toStatus.booleanValue()) {
                str2 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("to_status", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.PrivacySettingItemUtils", "com.ss.android.ugc.aweme.setting.utils.PrivacySettingItemUtils", "mobClickEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/setting/utils/PrivacyItemClickMobParams;)V", "0");
    }

    public static Disposable LIZIZ(int i, String key, Function1 callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePrivacySettings start, key=");
        sb.append(key);
        sb.append(", value=");
        sb.append(i);
        C779810Ubg.LIZ(StringBuilderCache.release(sb));
        Disposable disposableSubscribe = Observable.fromCallable(new ACallableS1S1001000_19(key, i, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS885S0100000_1(callback, (Function1<? super Boolean, Unit>) 270), 219), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(callback, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 648), 219));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static void LJ(final int i, Function0 successCallback, Function0 failedCallback) {
        final String str = "find_my_way_settings";
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        Observable.fromCallable(new Callable() { // from class: X.01VW
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objCreateFailure;
                boolean z;
                try {
                    objCreateFailure = C2397761Imx.LIZIZ.syncSearchMobileSwitchStatus(i, str);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ut.PrivacySettingItemUtils$syncCanBeSearchedByPhoneNumberSwitchStatus$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                BaseResponse baseResponse = (BaseResponse) objCreateFailure;
                if (baseResponse != null && baseResponse.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS896S0100000_12(successCallback, (Function0<Unit>) 800), 219), new AConsumerS106S0100000_19((Function1) new ALambdaS888S0100000_4(failedCallback, (Function0<Unit>) 683), 219));
    }
}
