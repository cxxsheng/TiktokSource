package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.openplatform.network.ContactsApi;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.099P, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C099P {
    public static Object LIZIZ(String str, String str2, Continuation continuation) throws Throwable {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ContactsApi.LIZ.getClass();
        C0LIN.LIZ().checkUrlExist(str, str2, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C544850LIi>() { // from class: X.095a
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C544850LIi t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                Continuation<C544850LIi> continuation2 = safeContinuation;
                Result.m1866constructorimpl(t2);
                continuation2.resumeWith(t2);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Continuation<C544850LIi> continuation2 = safeContinuation;
                Object objCreateFailure = ResultKt.createFailure(e);
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static Object LIZ(String str, Context context, Bundle bundle, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(context, str, "video_edit_page", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.090l
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    Continuation<Boolean> continuation2 = safeContinuation;
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    continuation2.resumeWith(bool);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle2) {
                    if (!booleanRef.element) {
                        Continuation<Boolean> continuation2 = safeContinuation;
                        Boolean bool = Boolean.FALSE;
                        Result.m1866constructorimpl(bool);
                        continuation2.resumeWith(bool);
                        booleanRef.element = true;
                    }
                }
            });
        } else {
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            Result.m1866constructorimpl(boolBoxBoolean);
            safeContinuation.resumeWith(boolBoxBoolean);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
