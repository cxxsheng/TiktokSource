package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJLynxError;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieLifeCycle;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Fzq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329311Fzq implements IAnnieXLifeCycle {
    public final ICJAnnieLifeCycle a;
    public final /* synthetic */ C1527840pkh b;

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onTimingSetup(map);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onDataUpdated(this.b);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onFirstScreen(this.b);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onPageUpdate(this.b);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onRuntimeReady(this.b);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            return iCJAnnieLifeCycle.shouldRedirectImageUrl(str);
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String str, boolean z) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
    }

    public C2329311Fzq(C1527840pkh c1527840pkh, ICJAnnieLifeCycle iCJAnnieLifeCycle) {
        this.b = c1527840pkh;
        this.a = iCJAnnieLifeCycle;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onFirstLoadPerfReady(this.b, jSONObject);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onLoadFailed(this.b, new CJLynxError(null, str));
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onLoadStart(uri, this.b);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onLoadUriSuccess(uri, this.b);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onPageStart(this.b, str);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onReceivedError(this.b, new CJLynxError(null, str));
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onUpdatePerfReady(this.b, jSONObject);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onLoadFail(uri, e, this.b);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        CJLynxError cJLynxError;
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            C1527840pkh c1527840pkh = this.b;
            if (lynxError != null) {
                c1527840pkh.getClass();
                cJLynxError = new CJLynxError(Integer.valueOf(lynxError.getErrorCode()), lynxError.getMsg());
            } else {
                cJLynxError = null;
            }
            iCJAnnieLifeCycle.onReceivedError(c1527840pkh, cJLynxError);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onModuleMethodInvoked(str, str2, i);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        ICJAnnieLifeCycle iCJAnnieLifeCycle = this.a;
        if (iCJAnnieLifeCycle != null) {
            iCJAnnieLifeCycle.onTimingUpdate(map, map2, str);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, handler);
    }
}
