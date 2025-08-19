package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0E2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362490E2y implements InterfaceC361150Dz4 {
    public final Context LIZ;
    public final String LIZIZ;
    public final InterfaceC362450E2u LIZJ;
    public IECLiveHybridComponent LIZLLL;
    public final Lazy LJ;

    @Override // X.C0E34
    public final void release() {
        IECLiveHybridComponent iECLiveHybridComponent = this.LIZLLL;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
    }

    @Override // X.C0E34
    public final View getView() {
        return (View) this.LJ.getValue();
    }

    @Override // X.InterfaceC361150Dz4
    public final void LIZIZ(JSONObject jSONObject) {
        IECLiveHybridComponent iECLiveHybridComponent = this.LIZLLL;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.sendJsEvent("pageVisibilityChange", jSONObject);
        }
    }

    @Override // X.C0E34
    public final void LIZ(C361570Dzk config, RunnableC362480E2x firstCallback) {
        Lifecycle lifecycle;
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(firstCallback, "firstCallback");
        firstCallback.run();
        String queryParameter = Uri.parse(this.LIZIZ).getQueryParameter("url");
        if (queryParameter == null || !C337620D5h.LIZJ(queryParameter)) {
            queryParameter = "";
        }
        Context context = this.LIZ;
        ViewGroup viewGroup = (ViewGroup) this.LJ.getValue();
        IECLiveHybridCallback iECLiveHybridCallback = new IECLiveHybridCallback() { // from class: X.0E2z
            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onFirstScreen(View view) {
                IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadSuccess(View view) {
                IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onRuntimeReady(View view) {
                IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onInnerFallback(int i, String str) {
                IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageFinished(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onPageStart(View view, String str) {
                IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean onFallback(int i, String str) {
                return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onLoadFailed(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                InterfaceC362450E2u interfaceC362450E2u = this.a.LIZJ;
                if (interfaceC362450E2u != null) {
                    interfaceC362450E2u.dismiss();
                }
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onReceivedError(View view, String str, String str2) {
                IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final void onTemplateLoaded(View view, boolean z, String str) {
                IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
            }
        };
        ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            lifecycle = componentActivity.getLifecycle();
        } else {
            lifecycle = null;
        }
        IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, queryParameter, null, viewGroup, iECLiveHybridCallback, hybridType, lifecycle, true, false, null, null);
        if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
            this.LIZLLL = iECLiveHybridComponentCreateLiveHybridComponent;
        }
    }

    public C362490E2y(Context context, String schema, C362460E2v c362460E2v) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = context;
        this.LIZIZ = schema;
        this.LIZJ = c362460E2v;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1038));
    }
}
