package X;

import android.os.Bundle;
import android.webkit.WebView;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.editor.text.ab.TextEditorTextAlignModeOptSwitch;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0m25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384860m25 implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final ArrayList<InterfaceC1384850m24> b;
    public final ArrayList<InterfaceC1384810m20> c;
    public boolean d;
    public TTWebViewExtension e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC720000S5z LIZ() {
        return (InterfaceC720000S5z) this.g.getValue();
    }

    @BridgeMethod("editor.hideMention")
    public final void hideMention(@BridgeContext IBridgeContext iBridgeContext) {
        ((InterfaceC719620S4n) this.f.getValue()).Fs();
    }

    public C1384860m25(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
        this.d = true;
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC719620S4n.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC720000S5z.class);
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC719990S5y.class);
    }

    @BridgeMethod("editor.hideKeyboard")
    public final void hideKeyboard(@BridgeContext IBridgeContext iBridgeContext) {
        try {
            ((InterfaceC719990S5y) this.h.getValue()).hideKeyboard();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.con4.we.edi12", "hikey", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                C535310KsI.LIZIZ("hideKeyboard error : ".concat(message));
            }
        }
    }

    @BridgeMethod("editor.optTextAlignMode")
    public final void optTextAlignMode(@BridgeContext IBridgeContext bridgeContext) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (((Boolean) TextEditorTextAlignModeOptSwitch.LIZ.getValue()).booleanValue()) {
            bridgeContext.callback(BridgeResult.Companion.createSuccessResult());
        } else {
            bridgeContext.callback(BridgeResult.Companion.createErrorResult("", null));
        }
    }

    @BridgeMethod("editor.showKeyboard")
    public final void showKeyboard(@BridgeContext IBridgeContext iBridgeContext) {
        try {
            if (this.d && iBridgeContext != null && iBridgeContext.getActivity() != null) {
                WebView webView = iBridgeContext.getWebView();
                if (webView != null) {
                    webView.requestFocus();
                }
                ((InterfaceC719990S5y) this.h.getValue()).E11(webView);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.con4.we.edi12", "skey", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                C535310KsI.LIZIZ("showKeyboard error : ".concat(message));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BridgeMethod("editor.getKeyboardHeight")
    public final void getKeyboardHeight(@BridgeContext IBridgeContext bridgeContext) throws JSONException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        BridgeResult.Companion companion = BridgeResult.Companion;
        JSONObject jSONObject = new JSONObject();
        Pair pair = (Pair) ((InterfaceC719990S5y) this.h.getValue()).jL().getValue();
        int iIntValue2 = 0;
        if (pair != null) {
            iIntValue = ((Number) pair.getSecond()).intValue();
        } else {
            iIntValue = 0;
        }
        jSONObject.put("height", UnitUtils.px2dp(iIntValue));
        Integer value = ((InterfaceC719620S4n) this.f.getValue()).DR().getValue();
        if (value != null) {
            iIntValue2 = value.intValue();
        }
        jSONObject.put("toolBarHeight", UnitUtils.px2dp(iIntValue2));
        bridgeContext.callback(companion.createSuccessResult(jSONObject, null));
    }

    @BridgeMethod("editor.setTextSizeChange")
    public final void setTextSizeChange(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("size") int i) {
        LIZ().lO().LJFF(Integer.valueOf(i));
    }

    @BridgeMethod("editor.showToast")
    public final void setToast(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("tip") String tip) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), tip);
    }

    @BridgeMethod("editor.log")
    public final void printLog(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("msg") String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JS print log, msg : ");
        sb.append(msg);
        C535310KsI.LIZ(StringBuilderCache.release(sb));
    }

    @BridgeMethod("editor.setDomReady")
    public final void setDomReady(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("__all_params__") JSONObject jSONObject) {
        Iterator<InterfaceC1384850m24> it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1384850m24 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            try {
                next.LIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.con4.we.edi12", "sedom3rea2", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null) {
                    C535310KsI.LIZIZ("setDomReady error : ".concat(message));
                }
            }
        }
    }

    @BridgeMethod("editor.setContentReady")
    public final void setContentReady(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("__all_params__") JSONObject jSONObject) {
        boolean z = false;
        if (jSONObject != null && jSONObject.optInt("text_length") > 0) {
            z = true;
        }
        if (!Intrinsics.areEqual(LIZ().F2().getValue(), Boolean.valueOf(z))) {
            LIZ().F2().LJFF(Boolean.valueOf(z));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setContentReady callback, params : ");
        sb.append(jSONObject);
        C535310KsI.LIZ(StringBuilderCache.release(sb));
    }

    @BridgeMethod("editor.chooseMention")
    public final void chooseMention(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("type") int i, @BridgeParam("value") String str) {
        ((InterfaceC719620S4n) this.f.getValue()).sr0(i, str);
    }

    @BridgeMethod("editor.menuActions")
    public final void updateMenuActions(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("disable") boolean z, @BridgeParam("allowMenuActions") String[] strArr) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable", z);
        TTWebViewExtension tTWebViewExtension = this.e;
        if (tTWebViewExtension != null) {
            tTWebViewExtension.execute("setInsertionHandleHidden", bundle);
        }
    }

    @BridgeMethod("editor.isTextInput")
    public final void isTextInput(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(defaultBoolean = false, value = "status") boolean z, @BridgeParam(defaultInt = 0, value = "textLength") int i) {
        boolean z2 = false;
        if (i < 0) {
            i = 0;
        }
        Iterator<InterfaceC1384810m20> it = this.c.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1384810m20 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ(i);
        }
        if (i > 0) {
            z2 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("textLength:");
        sb.append(i);
        sb.append(" before hasContent:");
        sb.append(LIZ().F2().getValue());
        sb.append(" after:");
        sb.append(z2);
        C535310KsI.LIZ(StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(LIZ().F2().getValue(), Boolean.valueOf(z2))) {
            LIZ().F2().LJFF(Boolean.valueOf(z2));
        }
    }
}
