package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166M, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C166M {
    public final SmartRoute LIZ;

    public final void LIZ() {
        this.LIZ.open();
    }

    public final C166M LIZJ(final C2405361IzD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.withCallback(new OpenResultCallback() { // from class: X.1IzB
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
        return this;
    }

    public final C166M LIZLLL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ.withParam(bundle);
        return this;
    }

    public final C166M LJ(PoiBundle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.withParam("poi_bundle", value);
        return this;
    }

    public final void LIZIZ(int i, int i2) {
        this.LIZ.withAnimation(i, i2);
    }

    public final C166M LJFF(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.withParam(key, value);
        return this;
    }

    public C166M(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        this.LIZ = smartRouteBuildRoute;
    }
}
