package X;

import Y.AConsumerS110S0100000_23;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideTtAvatarSyncDialogFragment;
import com.ss.android.ugc.aweme.profile.guide.ToutiaoUserProfileSyncDialogCheckApi;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019100cW9 {
    public static final /* synthetic */ C1019100cW9 LIZ = new C1019100cW9();

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (fragmentManager != null) {
                ProfileGuideTtAvatarSyncDialogFragment.Companion.getClass();
                if (!C1019090cW8.LIZIZ()) {
                    ((ToutiaoUserProfileSyncDialogCheckApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ToutiaoUserProfileSyncDialogCheckApi.class)).needToShowSyncDialog(0).flatMap(new Function() { // from class: X.0Vwy
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            final String response = (String) obj;
                            Intrinsics.checkNotNullParameter(response, "response");
                            return new ObservableSource() { // from class: X.0G7T
                                @Override // io.reactivex.ObservableSource
                                public final void subscribe(Observer<? super Boolean> it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    try {
                                        JSONObject jSONObject = new JSONObject(response);
                                        if (jSONObject.has("message") && Intrinsics.areEqual(JSONObjectProtectorUtils.getString(jSONObject, "message"), "success")) {
                                            if (jSONObject.has("data") && JSONObjectProtectorUtils.getJSONObject(jSONObject, "data").has("can_show")) {
                                                it.onNext(Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "can_show")));
                                                return;
                                            } else {
                                                it.onNext(Boolean.FALSE);
                                                return;
                                            }
                                        }
                                        it.onNext(Boolean.FALSE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.gu.ToutiaoUserProfileSyncDialogCheckApi$Companion$checkShowSyncDialogDefault$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                        it.onNext(Boolean.FALSE);
                                    }
                                }
                            };
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(fragmentManager, 453), 73), new AConsumerS110S0100000_23((Function1) AFLambdaS356S0000000_4.get$arr$(527), 73));
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
