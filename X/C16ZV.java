package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.router.OpenResultCallback;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.16ZV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZV {
    public final Context LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final C1020280cY3 LJ = new OpenResultCallback() { // from class: X.0cY3
        @Override // com.bytedance.router.OpenResultCallback
        public final void onActionResult(Object obj) {
        }

        @Override // com.bytedance.router.OpenResultCallback
        public final void onIntercept(String str) {
        }

        @Override // com.bytedance.router.OpenResultCallback
        public final void onMatched(String str) {
        }

        @Override // com.bytedance.router.OpenResultCallback
        public final void onMissed(String str) {
        }

        @Override // com.bytedance.router.OpenResultCallback
        public final void onSuccess() {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("open_result", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_open_schema", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.route.EnterpriseRoute", "com.ss.android.ugc.aweme.enterprise.route.EnterpriseRoute$defaultEnterpriseOpenCallback$1", "onSuccess", "()V", "0");
        }

        @Override // com.bytedance.router.OpenResultCallback
        public final void onFail(String str, String str2) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("open_result", 0);
            eventMapBuilderNewBuilder.appendParam("failure_reason", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_open_schema", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.route.EnterpriseRoute", "com.ss.android.ugc.aweme.enterprise.route.EnterpriseRoute$defaultEnterpriseOpenCallback$1", "onFail", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0cY3] */
    public C16ZV(Context context, String str, Bundle bundle, boolean z, String str2, boolean z2, Integer num, Integer num2) {
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
