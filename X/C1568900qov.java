package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568900qov extends AbstractC1558310qXq {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1558310qXq, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1568900qov(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "ad_download_list";
        this.b = IBridgeMethod.Access.PRIVATE;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IJsAppDownloadManager iJsAppDownloadManager = (IJsAppDownloadManager) getContextProviderFactory().provideInstance(IJsAppDownloadManager.class);
        if (iJsAppDownloadManager != null) {
            try {
                iJsAppDownloadManager.LJ(params, new C1568940qoz(iReturn));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.jsd.add28", "h", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Loki_Bridge-");
                sb.append(this.a);
                AdALogHelper.LIZJ(StringBuilderCache.release(sb), String.valueOf(th.getMessage()));
                return;
            }
        }
        iReturn.onFailed(-1, "ad_download_list missing");
    }
}
