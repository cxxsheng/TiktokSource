package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.bullet.redirect.data.RedirectException;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qWG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557330qWG {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(String str, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
        if (iExternalBrowserService != null) {
            iExternalBrowserService.initAnnie();
        }
        IExternalBrowserService iExternalBrowserService2 = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
        if (iExternalBrowserService2 != null) {
            Boxing.boxBoolean(iExternalBrowserService2.initAnnieXCardLiveEnv());
        }
        ((InterfaceC1484020oc1) Annie.LJIIIZ(InterfaceC1484020oc1.class, "webcast")).LJIILL(str, new InterfaceC1483040oaR() { // from class: X.020C
            @Override // X.InterfaceC1483040oaR
            public final void onSuccess(String str2) {
                if (str2 != null && str2.length() != 0) {
                    Continuation<String> continuation2 = safeContinuation;
                    Result.m1866constructorimpl(str2);
                    continuation2.resumeWith(str2);
                } else {
                    Continuation<String> continuation3 = safeContinuation;
                    Object objCreateFailure = ResultKt.createFailure(new RuntimeException("annie convert success with null"));
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation3.resumeWith(objCreateFailure);
                }
            }

            @Override // X.InterfaceC1483040oaR
            public final void onFail(int i, String str2) {
                Continuation<String> continuation2 = safeContinuation;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('_');
                sb.append(str2);
                Object objCreateFailure = ResultKt.createFailure(new RuntimeException(StringBuilderCache.release(sb)));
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

    public static Object LIZIZ(Context context, String str, Continuation continuation) {
        String strReplace$default = str;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (context == null) {
            Object objCreateFailure = ResultKt.createFailure(new RedirectException(-1, "", null));
            Result.m1866constructorimpl(objCreateFailure);
            safeContinuation.resumeWith(objCreateFailure);
        } else {
            if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "webcast_redirect", false, 2, (Object) null)) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "webcast_redirect", "annie_redirect", false, 4, (Object) null);
            }
            AnnieX annieX = AnnieX.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            annieX.getClass();
            if (!Boxing.boxBoolean(AnnieX.LJFF((Application) applicationContext).redirect(strReplace$default, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0LQK
                @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                public final void onSuccess(String finalSchema) {
                    Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                    Continuation<String> continuation2 = safeContinuation;
                    Result.m1866constructorimpl(finalSchema);
                    continuation2.resumeWith(finalSchema);
                }

                @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                public final void onFail(int i, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Continuation<String> continuation2 = safeContinuation;
                    Object objCreateFailure2 = ResultKt.createFailure(new RedirectException(i, msg, null));
                    Result.m1866constructorimpl(objCreateFailure2);
                    continuation2.resumeWith(objCreateFailure2);
                }
            })).booleanValue()) {
                Object objCreateFailure2 = ResultKt.createFailure(new RedirectException(-1, "", null));
                Result.m1866constructorimpl(objCreateFailure2);
                safeContinuation.resumeWith(objCreateFailure2);
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
