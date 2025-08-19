package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805610VcC extends AbstractC1506330pC0 {
    public final String a;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C805610VcC(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getNativeItem";
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r1 != null) goto L9;
     */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r7, X.InterfaceC537170KvI r8) {
        /*
            r6 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r5 = -1
            java.lang.String r0 = "repo_name"
            java.lang.String r3 = r7.optString(r0)     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "default_value"
            java.lang.Object r1 = r7.opt(r0)     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "key"
            java.lang.String r2 = r7.optString(r0)     // Catch: java.lang.Exception -> L47
            if (r3 == 0) goto L2f
            int r0 = r3.length()     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L2f
            java.lang.Object r1 = r6.LIZIZ(r1, r3, r2)     // Catch: java.lang.Exception -> L47
            if (r1 == 0) goto L41
        L2b:
            r8.onSuccess(r1)     // Catch: java.lang.Exception -> L47
            goto L40
        L2f:
            X.0Vfu r1 = X.C807920Vfv.LIZ     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = ""
            java.lang.String r1 = r1.LIZ(r2, r0)     // Catch: java.lang.Exception -> L47
            if (r1 == 0) goto L41
            int r0 = r1.length()     // Catch: java.lang.Exception -> L47
            if (r0 <= 0) goto L41
            goto L2b
        L40:
            return
        L41:
            java.lang.String r0 = "value is null"
            r8.onFailed(r5, r0)     // Catch: java.lang.Exception -> L47
            return
        L47:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bul.br.com.get90"
            java.lang.String r0 = "h"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = r4.getMessage()
            r8.onFailed(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C805610VcC.handle(org.json.JSONObject, X.0KvI):void");
    }

    public final Object LIZIZ(Object obj, String str, String str2) {
        String str3;
        String str4 = "";
        if (str2 == null) {
            return "";
        }
        Keva repo = Keva.getRepo(str);
        if (obj instanceof Long) {
            return Long.valueOf(repo.getLong(str2, ((Number) obj).longValue()));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(repo.getInt(str2, ((Number) obj).intValue()));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(repo.getBoolean(str2, ((Boolean) obj).booleanValue()));
        }
        if ((obj instanceof String) && (str3 = (String) obj) != null) {
            str4 = str3;
        }
        return repo.getString(str2, str4);
    }
}
