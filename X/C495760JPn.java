package X;

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import com.minigame.merge.miniapp.component.nativeview.liveplayer.LivePlayer;
import com.minigame.merge.miniapp.util.VideoFullScreenHelper;
import com.minigame.merge.miniapphost.util.IllegalColorException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.manager.NetStateManager;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0JPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495760JPn implements InterfaceC495720JPj {
    public static final C495760JPn LIZ = new C495760JPn();

    public final String[] LIZIZ() {
        return new String[]{"input", "text", "number", "idcard", "digit", "textarea", UGCMonitor.TYPE_VIDEO, "livePlayer", "ad", "webHtml"};
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC495720JPj
    public final AbstractC495700JPh LIZ(final C484670Iso appContext, String componentName) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        NativeComponentService.Companion.getClass();
        if (C495750JPm.LIZ(componentName)) {
            return new AbstractC495700JPh(appContext) { // from class: X.1HGS
                public C1HGO b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(appContext);
                    Intrinsics.checkNotNullParameter(appContext, "miniAppContext");
                }

                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final void onDestroy(WebEventCallback webEventCallback) throws JSONException {
                    C1HGO c1hgo = this.b;
                    Intrinsics.checkNotNull(c1hgo);
                    if (c1hgo.n != null) {
                        c1hgo.f4967m.getWebViewRuntime().LIZJ();
                    }
                    if (!c1hgo.f) {
                        c1hgo.LIZIZ();
                        TimonTransmit.android_view_View_removeCallbacks(c1hgo, c1hgo.p);
                    }
                    C477550IhK c477550IhK = new C477550IhK();
                    ((ArrayMap) c477550IhK.LIZIZ).put("value", c1hgo.getValue());
                    ((ArrayMap) c477550IhK.LIZIZ).put("inputId", Integer.valueOf(c1hgo.a));
                    ((ArrayMap) c477550IhK.LIZIZ).put("cursor", Integer.valueOf(c1hgo.getCursor()));
                    c1hgo.f4967m.publishEventToWebView("onKeyboardComplete", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c477550IhK.LIZ()));
                    if (C1HGO.q == c1hgo) {
                        C1HGO.q = null;
                    }
                }

                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
                    Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
                    C1HGO c1hgo = this.b;
                    Intrinsics.checkNotNull(c1hgo);
                    c1hgo.LIZJ(updateProperties);
                }

                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final View onCreateView(Context context, C1CCA c1cca, ParamsProvider properties, WebEventCallback webEventCallback) {
                    C1CCA container = c1cca;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(properties, "properties");
                    int componentId = getComponentId();
                    NativeComponentService nativeComponentService = (NativeComponentService) this.a.getService(NativeComponentService.class);
                    C1HGO c1hgo = C1HGO.q;
                    if (c1hgo != null && c1hgo.f4967m != null && nativeComponentService.hasComponent(c1hgo.a)) {
                        nativeComponentService.destroyComponent(C1HGO.q.a, null);
                    }
                    final C1HGO c1hgo2 = new C1HGO(componentId, container, getComponentName(), this);
                    C1HGO.q = c1hgo2;
                    this.b = c1hgo2;
                    Intrinsics.checkNotNull(c1hgo2);
                    c1hgo2.LIZJ(properties);
                    c1hgo2.l.addView(c1hgo2, c1hgo2.getLayoutParams());
                    c1hgo2.requestFocus();
                    TimonTransmit.android_view_View_postDelayed(c1hgo2, new Runnable() { // from class: X.1HGb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1HGO c1hgo3 = c1hgo2;
                            C496460JSf.LIZJ(c1hgo3, c1hgo3.getMiniAppContext().getApplicationContext());
                        }
                    }, 0L);
                    C1HGO c1hgo3 = this.b;
                    Intrinsics.checkNotNull(c1hgo3);
                    return c1hgo3;
                }
            };
        }
        switch (componentName.hashCode()) {
            case -1003243718:
                if (componentName.equals("textarea")) {
                    return new AbstractC495700JPh(appContext) { // from class: X.1HGP
                        public C1HGQ b;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(appContext);
                            Intrinsics.checkNotNullParameter(appContext, "miniAppContext");
                        }

                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final void onDestroy(WebEventCallback webEventCallback) {
                            C1HGQ c1hgq = this.b;
                            Intrinsics.checkNotNull(c1hgq);
                            if (c1hgq.s != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c1hgq.getViewTreeObserver(), c1hgq.s);
                                c1hgq.s = null;
                            }
                            if (c1hgq.e != null) {
                                c1hgq.d.getWebViewRuntime().LIZJ();
                            }
                            c1hgq.LIZLLL();
                        }

                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
                            int i;
                            boolean z;
                            boolean z2;
                            int i2;
                            int length;
                            Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
                            final C1HGQ c1hgq = this.b;
                            Intrinsics.checkNotNull(c1hgq);
                            c1hgq.getClass();
                            try {
                                JSONObject jSONObjectAsJsonObj = updateProperties.asJsonObj();
                                if (jSONObjectAsJsonObj.has("cursor") || jSONObjectAsJsonObj.has("selectionStart") || jSONObjectAsJsonObj.has("selectionEnd")) {
                                    if (jSONObjectAsJsonObj.has("selectionStart")) {
                                        c1hgq.n = jSONObjectAsJsonObj.optInt("selectionStart", -1);
                                        if (jSONObjectAsJsonObj.has("selectionEnd")) {
                                            int iOptInt = jSONObjectAsJsonObj.optInt("selectionEnd", -1);
                                            c1hgq.o = iOptInt;
                                            if (iOptInt <= c1hgq.n) {
                                                c1hgq.f4968m = iOptInt;
                                                c1hgq.n = -1;
                                                c1hgq.o = -1;
                                            }
                                            int i3 = c1hgq.p;
                                            if (i3 != -1) {
                                                int i4 = c1hgq.o;
                                                if (i4 >= i3) {
                                                    i4--;
                                                }
                                                c1hgq.o = i4;
                                            }
                                        }
                                    } else if (jSONObjectAsJsonObj.has("cursor")) {
                                        int iOptInt2 = jSONObjectAsJsonObj.optInt("cursor", -1);
                                        c1hgq.f4968m = iOptInt2;
                                        int i5 = c1hgq.p;
                                        if (i5 != -1) {
                                            if (iOptInt2 >= i5) {
                                                iOptInt2 = i5 - 1;
                                            }
                                            c1hgq.f4968m = iOptInt2;
                                        }
                                    }
                                    if (!c1hgq.v) {
                                        c1hgq.requestFocus();
                                    }
                                    if (c1hgq.s != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c1hgq.getViewTreeObserver(), c1hgq.s);
                                        c1hgq.s = null;
                                    }
                                    c1hgq.s = new C1HGZ(c1hgq);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c1hgq.getViewTreeObserver(), c1hgq.s);
                                    if (c1hgq.n != -1) {
                                        if (!c1hgq.v) {
                                            c1hgq.requestFocus();
                                        }
                                        int i6 = c1hgq.o;
                                        if (i6 == -1) {
                                            c1hgq.setSelection(c1hgq.n, c1hgq.getText().length());
                                        } else {
                                            if (i6 > c1hgq.getText().length()) {
                                                c1hgq.o = c1hgq.getText().length();
                                            }
                                            c1hgq.setSelection(c1hgq.n, c1hgq.o);
                                        }
                                    }
                                    int i7 = c1hgq.f4968m;
                                    if (i7 != -1) {
                                        if (i7 > c1hgq.getText().length()) {
                                            c1hgq.f4968m = c1hgq.getText().length();
                                        }
                                        c1hgq.setSelection(c1hgq.f4968m);
                                        return;
                                    }
                                    return;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.tex2", "ucur", "java/lang/Exception", ProfileManager.VERSION);
                                AppBrandLogger.e("tmg_Textarea", "", e);
                            }
                            C1HGU c1hgu = c1hgq.f;
                            try {
                                JSONObject jSONObjectAsJsonObj2 = updateProperties.asJsonObj();
                                if (jSONObjectAsJsonObj2.has("confirm")) {
                                    c1hgu.LJJ = jSONObjectAsJsonObj2.optBoolean("confirm");
                                }
                                if (jSONObjectAsJsonObj2.has("parentId")) {
                                    c1hgu.LIZ = jSONObjectAsJsonObj2.optInt("parentId");
                                }
                                if (jSONObjectAsJsonObj2.has("data")) {
                                    c1hgu.LJJIIJ = jSONObjectAsJsonObj2.optString("data");
                                }
                                if (jSONObjectAsJsonObj2.has("fixed")) {
                                    c1hgu.LJJIFFI = true;
                                    c1hgu.LJJI = jSONObjectAsJsonObj2.optBoolean("fixed");
                                } else {
                                    c1hgu.LJJIFFI = false;
                                }
                                JSONObject jSONObjectOptJSONObject = jSONObjectAsJsonObj2.optJSONObject("style");
                                if (jSONObjectOptJSONObject != null) {
                                    c1hgu.LJI = true;
                                    int iOptInt3 = jSONObjectOptJSONObject.optInt("width");
                                    c1hgu.LIZIZ = iOptInt3;
                                    if (iOptInt3 > 0) {
                                        c1hgu.LIZIZ = NativeDimenUtil.convertRxToPx(iOptInt3);
                                    }
                                    if (jSONObjectOptJSONObject.has("left")) {
                                        c1hgu.LIZJ = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left"));
                                    }
                                    int iOptInt4 = jSONObjectOptJSONObject.optInt("minHeight");
                                    c1hgu.LIZLLL = iOptInt4;
                                    if (iOptInt4 > 0) {
                                        c1hgu.LIZLLL = NativeDimenUtil.convertRxToPx(iOptInt4);
                                    }
                                    int iOptInt5 = jSONObjectOptJSONObject.optInt("maxHeight");
                                    c1hgu.LJ = iOptInt5;
                                    if (iOptInt5 > 0) {
                                        c1hgu.LJ = NativeDimenUtil.convertRxToPx(iOptInt5);
                                    }
                                    if (jSONObjectOptJSONObject.has("top")) {
                                        c1hgu.LJFF = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top"));
                                    }
                                    c1hgu.LJII = jSONObjectOptJSONObject.optString("fontWeight");
                                    c1hgu.LJIIIIZZ = jSONObjectOptJSONObject.optString("fontFamily");
                                    c1hgu.LJIIIZ = jSONObjectOptJSONObject.optInt("fontSize");
                                    int iOptInt6 = jSONObjectOptJSONObject.optInt("lineSpace");
                                    c1hgu.LJIIJ = iOptInt6;
                                    if (iOptInt6 > 0) {
                                        c1hgu.LJIIJ = NativeDimenUtil.convertRxToPx(iOptInt6);
                                    }
                                    c1hgu.LJIIJJI = jSONObjectOptJSONObject.optString("textAlign");
                                    c1hgu.LJIIL = jSONObjectOptJSONObject.optString("color");
                                    if (jSONObjectOptJSONObject.has("backgroundColor")) {
                                        c1hgu.LJIILJJIL = true;
                                        c1hgu.LJIILIIL = jSONObjectOptJSONObject.optString("backgroundColor");
                                    }
                                    int iOptInt7 = jSONObjectOptJSONObject.optInt("marginBottom");
                                    c1hgu.LJIILL = iOptInt7;
                                    if (iOptInt7 > 0) {
                                        c1hgu.LJIILL = NativeDimenUtil.convertRxToPx(iOptInt7);
                                    }
                                    int iOptInt8 = jSONObjectOptJSONObject.optInt("height");
                                    c1hgu.LJIILLIIL = iOptInt8;
                                    if (iOptInt8 > 0) {
                                        c1hgu.LJIILLIIL = NativeDimenUtil.convertRxToPx(iOptInt8);
                                    }
                                } else {
                                    c1hgu.LJI = false;
                                }
                                if (jSONObjectAsJsonObj2.has("maxLength")) {
                                    c1hgu.LJIIZILJ = jSONObjectAsJsonObj2.optInt("maxLength");
                                }
                                if (jSONObjectAsJsonObj2.has("placeholder")) {
                                    c1hgu.LJIJ = true;
                                    c1hgu.LJIJI = jSONObjectAsJsonObj2.optString("placeholder");
                                }
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectAsJsonObj2.optJSONObject("placeholderStyle");
                                if (jSONObjectOptJSONObject2 != null) {
                                    c1hgu.LJJIIJZLJL = true;
                                    c1hgu.LJJIJIIJI = jSONObjectOptJSONObject2.optString("color");
                                    c1hgu.LJJIIZ = jSONObjectOptJSONObject2.optInt("fontSize");
                                    c1hgu.LJJIIZI = jSONObjectOptJSONObject2.optString("fontWeight");
                                    c1hgu.LJJIJ = jSONObjectOptJSONObject2.optString("fontFamily");
                                }
                                if (jSONObjectAsJsonObj2.has("disabled")) {
                                    c1hgu.LJIJJ = jSONObjectAsJsonObj2.optBoolean("disabled");
                                }
                                if (jSONObjectAsJsonObj2.has("hidden")) {
                                    c1hgu.LJIJJLI = jSONObjectAsJsonObj2.optBoolean("hidden");
                                }
                                if (jSONObjectAsJsonObj2.has("autoSize")) {
                                    c1hgu.LJIL = jSONObjectAsJsonObj2.optBoolean("autoSize");
                                }
                                if (jSONObjectAsJsonObj2.has("value")) {
                                    c1hgu.LJJIJL = true;
                                    c1hgu.LJJIII = true;
                                    c1hgu.LJJII = jSONObjectAsJsonObj2.optString("value");
                                }
                                if (jSONObjectAsJsonObj2.has("autoBlur")) {
                                    JSONObjectProtectorUtils.getBoolean(jSONObjectAsJsonObj2, "autoBlur");
                                    c1hgu.getClass();
                                }
                                if (jSONObjectAsJsonObj2.has("zIndex")) {
                                    c1hgu.LJJIJIL = true;
                                    c1hgu.LJJIJIIJIL = jSONObjectAsJsonObj2.optInt("zIndex");
                                } else {
                                    c1hgu.LJJIJIL = false;
                                }
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.mi.me.m.com3.na.tex22", "utearemod1", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            if (c1hgu.LJIJ) {
                                c1hgq.setHint(c1hgu.LJIJI);
                            }
                            if (c1hgu.LJIILJJIL) {
                                try {
                                    c1hgq.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C1HGQ.LJI(c1hgu.LJIILIIL)));
                                } catch (IllegalArgumentException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.mi.me.m.com3.na.tex2", "uv", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                                    AppBrandLogger.e("tmg_Textarea", "TextArea parse backgroundColor failed");
                                }
                            }
                            if (c1hgu.LJJIIJZLJL) {
                                if (!TextUtils.isEmpty(c1hgu.LJJIJIIJI)) {
                                    try {
                                        c1hgq.setHintTextColor(C496360JRv.LJIILJJIL(c1hgu.LJJIJIIJI));
                                    } catch (IllegalColorException e4) {
                                        CatcherTrace.reportThrowable(e4, "c.mi.me.m.com3.na.tex2", "uv", "com/minigame/merge/miniapphost/util/IllegalColorException", ProfileManager.VERSION);
                                        AppBrandLogger.eWithThrowable("tmg_Textarea", "textarea placeHolderColor error", e4);
                                    }
                                }
                                int i8 = c1hgu.LJJIIZ;
                                if (i8 > 0) {
                                    c1hgq.setTextSize(i8);
                                }
                            }
                            if ("center".equalsIgnoreCase(c1hgu.LJIIJJI)) {
                                i = 1;
                            } else if ("right".equalsIgnoreCase(c1hgu.LJIIJJI)) {
                                i = 8388613;
                            } else {
                                i = 8388611;
                            }
                            c1hgq.setGravity(i);
                            if (c1hgu.LJIIZILJ > 0) {
                                c1hgq.setFilters(new InputFilter[]{new InputFilter.LengthFilter(c1hgu.LJIIZILJ)});
                            }
                            if (c1hgu.LJJIII && !TextUtils.equals(c1hgq.getText().toString(), c1hgu.LJJII) && c1hgu.LJJIJL) {
                                c1hgq.g = true;
                                c1hgq.setText(c1hgu.LJJII);
                                String str = c1hgu.LJJII;
                                if (str == null) {
                                    length = 0;
                                } else {
                                    length = str.length();
                                }
                                c1hgq.setSelection(length);
                            }
                            C1CB3 c1cb3 = (C1CB3) c1hgq.getLayoutParams();
                            if (c1hgu.LJI) {
                                int webScrollX = c1hgq.c.getWebScrollX();
                                int webScrollY = c1hgq.c.getWebScrollY();
                                if (c1hgu.LJJI) {
                                    webScrollX = 0;
                                    webScrollY = 0;
                                }
                                c1cb3.LIZ = c1hgu.LIZJ - webScrollX;
                                c1cb3.LIZIZ = c1hgu.LJFF - webScrollY;
                                ((ViewGroup.LayoutParams) c1cb3).width = c1hgu.LIZIZ;
                                if (c1hgu.LJIILLIIL > 0 && !c1hgq.LIZIZ()) {
                                    i2 = c1hgu.LJIILLIIL;
                                } else {
                                    i2 = -2;
                                }
                                ((ViewGroup.LayoutParams) c1cb3).height = i2;
                                try {
                                    c1hgq.setTextColor(C496360JRv.LJIILJJIL(c1hgu.LJIIL));
                                } catch (IllegalColorException e5) {
                                    CatcherTrace.reportThrowable(e5, "c.mi.me.m.com3.na.tex2", "uv", "com/minigame/merge/miniapphost/util/IllegalColorException", ProfileManager.VERSION);
                                    AppBrandLogger.eWithThrowable("tmg_Textarea", "textArea color error", e5);
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            if (c1hgu.LJJIJIL) {
                                c1cb3.LIZJ = c1hgu.LJJIJIIJIL;
                                z = true;
                            }
                            if (c1hgu.LJJIFFI) {
                                c1cb3.getClass();
                            }
                            c1hgq.setEnabled(!c1hgu.LJIJJ);
                            if (c1hgu.LJIJJLI) {
                                c1hgq.setVisibility(8);
                                z2 = false;
                            } else {
                                z2 = false;
                                c1hgq.setVisibility(0);
                            }
                            if (z) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c1hgq.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1GqF
                                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                    public final void onGlobalLayout() throws JSONException {
                                        int lineCount;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c1hgq.getViewTreeObserver(), this);
                                        if (c1hgq.getText().length() == 0) {
                                            lineCount = 0;
                                        } else {
                                            lineCount = c1hgq.getLineCount();
                                        }
                                        C1HGQ c1hgq2 = c1hgq;
                                        if (lineCount != c1hgq2.k) {
                                            c1hgq2.LJFF();
                                            c1hgq.k = lineCount;
                                        }
                                    }
                                });
                                c1hgq.requestLayout();
                            }
                            c1hgu.LJJIJL = z2;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:101:0x034f  */
                        /* JADX WARN: Removed duplicated region for block: B:102:0x0357  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x0369  */
                        /* JADX WARN: Removed duplicated region for block: B:122:0x03ca  */
                        /* JADX WARN: Removed duplicated region for block: B:126:0x03db  */
                        /* JADX WARN: Removed duplicated region for block: B:129:0x0413  */
                        /* JADX WARN: Removed duplicated region for block: B:132:0x0434  */
                        /* JADX WARN: Removed duplicated region for block: B:66:0x0252  */
                        /* JADX WARN: Removed duplicated region for block: B:69:0x02a4  */
                        /* JADX WARN: Removed duplicated region for block: B:73:0x02ab  */
                        /* JADX WARN: Removed duplicated region for block: B:76:0x02b2  */
                        /* JADX WARN: Removed duplicated region for block: B:83:0x02e5  */
                        /* JADX WARN: Removed duplicated region for block: B:86:0x02fe  */
                        /* JADX WARN: Removed duplicated region for block: B:89:0x0314  */
                        /* JADX WARN: Removed duplicated region for block: B:92:0x0324  */
                        /* JADX WARN: Removed duplicated region for block: B:95:0x0338  */
                        /* JADX WARN: Removed duplicated region for block: B:98:0x0346  */
                        /* JADX WARN: Type inference failed for: r0v55, types: [X.1HGf] */
                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final android.view.View onCreateView(android.content.Context r21, X.C1CCA r22, com.tt.miniapp.component.nativeview.ParamsProvider r23, com.tt.option.ext.WebEventCallback r24) {
                            /*
                                Method dump skipped, instructions count: 1078
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1HGP.onCreateView(android.content.Context, java.lang.Object, com.tt.miniapp.component.nativeview.ParamsProvider, com.tt.option.ext.WebEventCallback):android.view.View");
                        }
                    };
                }
                break;
            case 112202875:
                if (componentName.equals(UGCMonitor.TYPE_VIDEO)) {
                    return new C1CB7(appContext);
                }
                break;
            case 777049837:
                if (componentName.equals("livePlayer")) {
                    return new AbstractC495840JPv(appContext) { // from class: X.1CAc
                        public LivePlayer b;

                        @Override // X.AbstractC495840JPv, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final boolean onBackPressed() throws JSONException {
                            C1810850x7A c1810850x7A;
                            LivePlayer livePlayer = this.b;
                            if (livePlayer != null && (c1810850x7A = livePlayer.f) != null && c1810850x7A.h) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("livePlayerId", livePlayer.b.getComponentId());
                                C2230111CAc c2230111CAc = livePlayer.b;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
                                c2230111CAc.publishEventToWebView("onLivePlayerExitFullScreen", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                return true;
                            }
                            return false;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(appContext);
                            Intrinsics.checkNotNullParameter(appContext, "miniAppContext");
                        }

                        @Override // X.AbstractC495840JPv
                        public final void onPagePause(LifecycleOwner owner) {
                            C1810850x7A c1810850x7A;
                            Intrinsics.checkNotNullParameter(owner, "owner");
                            super.onPagePause(owner);
                            LivePlayer livePlayer = this.b;
                            if (livePlayer != null && (c1810850x7A = livePlayer.f) != null && c1810850x7A.c.isPlaying()) {
                                c1810850x7A.LJII();
                                c1810850x7A.o = true;
                            }
                        }

                        @Override // X.AbstractC495840JPv
                        public final void onPageResume(LifecycleOwner owner) {
                            C1810850x7A c1810850x7A;
                            Intrinsics.checkNotNullParameter(owner, "owner");
                            super.onPageResume(owner);
                            LivePlayer livePlayer = this.b;
                            if (livePlayer != null && (c1810850x7A = livePlayer.f) != null && c1810850x7A.o) {
                                c1810850x7A.LIZJ();
                                c1810850x7A.o = false;
                            }
                        }

                        @Override // X.AbstractC495840JPv, com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final void onDestroy(WebEventCallback webEventCallback) {
                            LivePlayer livePlayer = this.b;
                            if (livePlayer != null) {
                                livePlayer.LIZLLL(null, "stop");
                                C1810850x7A c1810850x7A = livePlayer.f;
                                Intrinsics.checkNotNull(c1810850x7A);
                                C1782450wNM c1782450wNM = c1810850x7A.e;
                                if (c1782450wNM != null) {
                                    c1782450wNM.LIZ();
                                }
                                c1810850x7A.c.release();
                                MediaService mediaService = c1810850x7A.k;
                                if (mediaService != null) {
                                    mediaService.abandonAudioFocus(c1810850x7A.l);
                                }
                                c1810850x7A.l = null;
                                NetStateManager.getInst().unregisterNetStateChangeReceiver(c1810850x7A);
                            }
                        }

                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
                            Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
                            LivePlayer livePlayer = this.b;
                            if (livePlayer != null) {
                                livePlayer.LJ(updateProperties);
                            }
                        }

                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final View onCreateView(Context context, C1CCA c1cca, ParamsProvider properties, WebEventCallback webEventCallback) {
                            C1CCA container = c1cca;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(container, "container");
                            Intrinsics.checkNotNullParameter(properties, "properties");
                            LivePlayer livePlayer = new LivePlayer(context, this, container);
                            this.b = livePlayer;
                            Intrinsics.checkNotNull(livePlayer);
                            livePlayer.LIZ(properties);
                            LivePlayer livePlayer2 = this.b;
                            Intrinsics.checkNotNull(livePlayer2);
                            return livePlayer2;
                        }
                    };
                }
                break;
            case 1223064863:
                if (componentName.equals("webHtml")) {
                    return new AbstractC495840JPv(appContext) { // from class: X.0JPr
                        public C495790JPq b;

                        @Override // X.AbstractC495840JPv, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final boolean onBackPressed() {
                            WebChromeClient.CustomViewCallback customViewCallback;
                            C495790JPq c495790JPq = this.b;
                            Intrinsics.checkNotNull(c495790JPq);
                            VideoFullScreenHelper videoFullScreenHelper = c495790JPq.i;
                            if (videoFullScreenHelper != null && (customViewCallback = videoFullScreenHelper.LIZIZ) != null) {
                                customViewCallback.onCustomViewHidden();
                            } else {
                                C0JS1 c0js1 = c495790JPq.h;
                                if (c0js1 != null) {
                                    c0js1.LIZLLL = true;
                                }
                                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(c495790JPq.f)) {
                                    return false;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(c495790JPq.f);
                            }
                            return true;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(appContext);
                            Intrinsics.checkNotNullParameter(appContext, "miniAppContext");
                        }

                        @Override // X.AbstractC495840JPv
                        public final void onPagePause(LifecycleOwner owner) {
                            Intrinsics.checkNotNullParameter(owner, "owner");
                            super.onPagePause(owner);
                            C495790JPq c495790JPq = this.b;
                            Intrinsics.checkNotNull(c495790JPq);
                            c495790JPq.getClass();
                            try {
                                c495790JPq.f.onPause();
                                c495790JPq.LIZJ();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.nat2", "opau", "java/lang/Exception", ProfileManager.VERSION);
                                AppBrandLogger.e("tmg_NativeWebView", "onPause", e);
                            }
                        }

                        @Override // X.AbstractC495840JPv
                        public final void onPageResume(LifecycleOwner owner) {
                            Intrinsics.checkNotNullParameter(owner, "owner");
                            super.onPageResume(owner);
                            C495790JPq c495790JPq = this.b;
                            Intrinsics.checkNotNull(c495790JPq);
                            c495790JPq.getClass();
                            try {
                                c495790JPq.f.onResume();
                                c495790JPq.LIZLLL();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.nat2", "ores3", "java/lang/Exception", ProfileManager.VERSION);
                                AppBrandLogger.e("tmg_NativeWebView", "onResume", e);
                            }
                        }

                        @Override // X.AbstractC495840JPv, com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final void onDestroy(WebEventCallback webEventCallback) throws JSONException {
                            C495790JPq c495790JPq = this.b;
                            Intrinsics.checkNotNull(c495790JPq);
                            WebView webView = c495790JPq.f;
                            if (webView != null) {
                                webView.setWebChromeClient(null);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(c495790JPq.f, null);
                                try {
                                    c495790JPq.f.destroy();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.mi.me.m.com3.na.nat2", "remv", "java/lang/Throwable", ProfileManager.VERSION);
                                    AppBrandLogger.e("tmg_NativeWebView", th);
                                }
                            }
                            c495790JPq.f.setWebChromeClient(null);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(c495790JPq.f, null);
                            ViewParent parent = c495790JPq.getParent();
                            if (parent instanceof ViewGroup) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c495790JPq);
                                try {
                                    c495790JPq.f.destroy();
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.mi.me.m.com3.na.nat2", "cle1wev", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            c495790JPq.LIZJ();
                        }

                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
                            C495810JPs c495810JPs;
                            Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
                            C495790JPq c495790JPq = this.b;
                            Intrinsics.checkNotNull(c495790JPq);
                            c495790JPq.getClass();
                            try {
                                JSONObject jSONObjectAsJsonObj = updateProperties.asJsonObj();
                                String strOptString = jSONObjectAsJsonObj.optString("src");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    c495790JPq.h.LJ = false;
                                    if (!((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).interceptOpenWebUrl(c495790JPq.getContext(), strOptString) && (C495790JPq.LIZ(strOptString) || (c495810JPs = c495790JPq.j) == null || !c495810JPs.LIZ(strOptString, false))) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(c495790JPq.f, strOptString);
                                    }
                                }
                                if (jSONObjectAsJsonObj.has("progressBarColor")) {
                                    c495790JPq.setProgressBarColor(jSONObjectAsJsonObj.optString("progressBarColor"));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.nat2", "uv", "java/lang/Exception", ProfileManager.VERSION);
                                AppBrandLogger.e("tmg_NativeWebView", "updateView error ", e);
                            }
                        }

                        @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                        public final View onCreateView(Context context, C1CCA c1cca, ParamsProvider properties, WebEventCallback webEventCallback) {
                            C1CCA container = c1cca;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(container, "container");
                            Intrinsics.checkNotNullParameter(properties, "properties");
                            C495790JPq c495790JPq = new C495790JPq(context, getComponentId(), container, getWebViewRuntime(), this.a);
                            this.b = c495790JPq;
                            Intrinsics.checkNotNull(c495790JPq);
                            if (c495790JPq.e != null && c495790JPq.d != null) {
                                try {
                                    JSONObject jSONObjectAsJsonObj = properties.asJsonObj();
                                    c495790JPq.d.getRenderWidth();
                                    c495790JPq.d.getRenderHeight();
                                    c495790JPq.e.addView(c495790JPq, new C1CB3(0, 0, -c495790JPq.e.getWebScrollX(), -c495790JPq.e.getWebScrollY()));
                                    c495790JPq.setProgressBarColor(jSONObjectAsJsonObj.optString("progressBarColor"));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.nat2", "av", "java/lang/Exception", ProfileManager.VERSION);
                                    AppBrandLogger.stacktrace(6, "tmg_NativeWebView", e.getStackTrace());
                                }
                            }
                            C495790JPq c495790JPq2 = this.b;
                            Intrinsics.checkNotNull(c495790JPq2);
                            return c495790JPq2;
                        }
                    };
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default component factory can't create component for ");
        sb.append(componentName);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
