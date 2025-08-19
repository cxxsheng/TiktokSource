package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyServiceImpl;
import com.ss.android.ugc.aweme.account.service.AwemeTwiceVerifyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813750VpK {
    @JvmStatic
    public static final boolean LIZ(Activity activity, Exception exc, final SingleObserver<String> observer) throws Throwable {
        ApiServerException apiServerException;
        Single<String> singleLIZIZ;
        Single<String> singleSubscribeOn;
        Single<String> singleObserveOn;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (activity != null && exc != null) {
            if (exc instanceof ApiServerException) {
                apiServerException = (ApiServerException) exc;
            } else if (exc.getCause() instanceof ApiServerException) {
                Throwable cause = exc.getCause();
                Intrinsics.checkNotNull(cause, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                apiServerException = (ApiServerException) cause;
            }
            if (apiServerException.getErrorCode() != 3299) {
                return false;
            }
            try {
                String strOptString = new JSONObject(apiServerException.convertResponseToString()).optString("second_verify_type");
                if (!TextUtils.isEmpty(strOptString)) {
                    AwemeTwiceVerifyService awemeTwiceVerifyServiceLIZJ = AwemeTwiceVerifyServiceImpl.LIZJ();
                    if (awemeTwiceVerifyServiceLIZJ != null && (singleLIZIZ = awemeTwiceVerifyServiceLIZJ.LIZIZ(activity, strOptString, "feed")) != null && (singleSubscribeOn = singleLIZIZ.subscribeOn(AndroidSchedulers.mainThread())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                        singleObserveOn.subscribe(new SingleObserver<String>() { // from class: X.0VpL
                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                observer.onError(e);
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                                observer.onSubscribe(d);
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(String str) {
                                String t2 = str;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                if (Intrinsics.areEqual("success", t2)) {
                                    observer.onSuccess(t2);
                                } else {
                                    observer.onError(new Throwable(t2));
                                }
                            }
                        });
                        return true;
                    }
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.se.fee300", "trhtwi1ver", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return false;
    }
}
