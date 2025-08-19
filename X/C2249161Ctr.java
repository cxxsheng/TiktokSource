package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ctr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249161Ctr {
    public final void LIZLLL(String url, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJFF(url, map);
    }

    public final void LIZ(Context context, Bundle extraParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/add");
        smartRouteBuildRoute.withParam(extraParams);
        smartRouteBuildRoute.open(100);
    }

    public final void LIZIZ(Context context, Bundle extraParams, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, url);
        smartRouteBuildRoute.withParam(extraParams);
        smartRouteBuildRoute.open();
    }

    public final void LIZJ(Context context, String url, Bundle extraParams, final C1385400m2x callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, url);
        smartRouteBuildRoute.withParam(extraParams);
        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.1Cts
            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                callback.onSuccess();
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
                callback.onActionResult(obj);
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str) {
                callback.onIntercept(str);
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str) {
                callback.onMatched(str);
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str) {
                callback.onMissed(str);
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) {
                callback.onFail(str, str2);
            }
        });
        smartRouteBuildRoute.open();
    }
}
