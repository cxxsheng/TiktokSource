package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139070fde extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1139070fde(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "uniAppInstalled";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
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
            java.lang.String r0 = "packageName"
            java.lang.String r2 = r5.optString(r0)
            java.lang.String r0 = "openURL"
            java.lang.String r3 = r5.optString(r0)
            com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils r1 = com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils.INSTANCE
            boolean r0 = r1.isNotNullOrEmpty(r2)
            if (r0 == 0) goto L2a
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = com.ss.android.common.util.ToolUtils.isInstalledApp(r0, r2)
            if (r0 != 0) goto L4a
        L2a:
            boolean r0 = r1.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L59
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r2 = r0.getApplicationContext()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r1.<init>(r0)
            android.net.Uri r0 = android.net.Uri.parse(r3)
            r1.setData(r0)
            boolean r0 = com.ss.android.common.util.ToolUtils.isInstalledApp(r2, r1)
            if (r0 == 0) goto L59
        L4a:
            r2 = 1
        L4b:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "code"
            r1.put(r0, r2)
            r6.onRawSuccess(r1)
            return
        L59:
            r2 = 0
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1139070fde.handle(org.json.JSONObject, X.0KvI):void");
    }
}
