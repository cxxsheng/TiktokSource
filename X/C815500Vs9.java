package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.bridge.api.annotation.AdBridge;
import kotlin.jvm.internal.Intrinsics;

@AdBridge(desc = "获取端智能数据参数", group = {16908546}, name = "getPersonAiModel", owner = "shaodong")
/* renamed from: X.0Vs9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815500Vs9 extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getPersonAiModel";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C815500Vs9(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r5, X.InterfaceC537170KvI r6) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            com.ss.android.ugc.aweme.ml.api.SmartOHRService r0 = X.C1212510hY6.LIZ
            X.0b2S r0 = r0.LIZ()
            if (r0 == 0) goto L3d
            int r0 = r0.LIZ()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L3d
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L33
            java.lang.String r1 = "left"
        L2a:
            java.lang.String r0 = "hand"
            r3.put(r0, r1)
            r6.onSuccess(r3)
            return
        L33:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L3d
            java.lang.String r1 = "right"
            goto L2a
        L3d:
            java.lang.String r1 = ""
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C815500Vs9.handle(org.json.JSONObject, X.0KvI):void");
    }
}
