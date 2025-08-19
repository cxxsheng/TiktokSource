package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ksn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535620Ksn extends AbstractC1506330pC0 {
    public final String a;
    public final WeakReference<Context> b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C535620Ksn(ContextProviderFactory contextProviderFactory) {
        WeakReference<Context> weakReference;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "audioSelection";
        if (getContext() == null) {
            weakReference = null;
        } else {
            weakReference = new WeakReference<>(getContext());
        }
        this.b = weakReference;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IESJsBridge iESJsBridge = (IESJsBridge) getContextProviderFactory().provideInstance(IESJsBridge.class);
        if (this.b != null) {
            try {
                new C535660Ksr(this.b, iESJsBridge).handle(params, new BaseCommonJavaMethod.IReturn() { // from class: X.0Kso
                    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                    public final void onRawSuccess(JSONObject jSONObject) {
                        iReturn.onRawSuccess(jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                    public final void onSuccess(Object obj) {
                        iReturn.onSuccess(obj);
                    }

                    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                    public final void onFailed(int i, String str) {
                        iReturn.onFailed(i, str);
                    }

                    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn
                    public final void onSuccess(Object obj, int i, String str) {
                        iReturn.onSuccess(obj, i, str);
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.br.mus94", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upload fail: ");
                sb.append(e.getMessage());
                iReturn.onFailed(0, StringBuilderCache.release(sb));
                return;
            }
        }
        iReturn.onFailed(0, "context null");
    }
}
