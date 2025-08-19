package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.model.Payload;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324021FrJ extends AbstractC2324261Frh<C2301721EwR> {
    public final FrameLayout d;
    public AnnieXLynxView e;
    public boolean f;
    public boolean g;
    public final List<Object> h;
    public final C2323491FqS i;
    public final C2323481FqR j;
    public final /* synthetic */ C2324051FrM k;

    @Override // X.AbstractC2324271Fri
    public final View i2() {
        return this.d;
    }

    @Override // X.AbstractC2324261Frh, X.AbstractC2294591Ekw
    public final void onDetached() {
        super.onDetached();
        this.g = false;
    }

    @Override // X.AbstractC2324261Frh, X.AbstractC2294591Ekw
    public final void LLJILJIL() {
        super.LLJILJIL();
        this.g = true;
        k2();
    }

    public final void k2() {
        AnnieXLynxView annieXLynxView;
        if (this.g && this.f && (annieXLynxView = this.e) != null) {
            annieXLynxView.sendEvent("commerceCardShow", null, true);
        }
    }

    @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public final void onBind(Object obj) {
        C2301721EwR data = (C2301721EwR) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        h2(data, this.h);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1FqS] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FqR] */
    public C2324021FrJ(final C2324051FrM c2324051FrM, View itemView) {
        super(itemView, c2324051FrM.LIZ);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.k = c2324051FrM;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gm_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = new ArrayList();
        this.i = new IAnnieXLifeCycle() { // from class: X.1FqS
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingSetup(Map<String, Object> map) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                T t2 = this.a.b;
                c2325451Ftc.getClass();
                C2325451Ftc.LJIJI(t2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String str, boolean z) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                this.a.f = false;
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
                this.a.f = false;
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                C2324021FrJ c2324021FrJ = this.a;
                c2324021FrJ.f = true;
                c2324021FrJ.k2();
                c2324051FrM.LIZIZ.LIZJ();
                C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                T t2 = this.a.b;
                c2325451Ftc.getClass();
                C2325451Ftc.LJIJI(t2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str, String str2, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
            }
        };
        this.j = new IAnnieXLifeCycle() { // from class: X.1FqR
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingSetup(Map<String, Object> map) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                T t2 = this.a.b;
                c2325451Ftc.getClass();
                C2325451Ftc.LJIJI(t2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String str, boolean z) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                this.a.f = false;
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
                this.a.f = false;
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                C2324021FrJ c2324021FrJ = this.a;
                c2324021FrJ.f = true;
                c2324021FrJ.k2();
                C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                T t2 = this.a.b;
                c2325451Ftc.getClass();
                C2325451Ftc.LJIJI(t2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str, String str2, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
            }
        };
    }

    @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public final void h2(C2301721EwR data, List<Object> payloads) {
        String str;
        int iLIZ;
        C2324911Fsk c2324911Fsk;
        String str2;
        C2324911Fsk c2324911Fsk2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 1) {
            String strLIZ = this.k.LIZIZ.LIZ();
            C2324921Fsl c2324921Fsl = data.LJFF;
            if (c2324921Fsl != null && (c2324911Fsk2 = c2324921Fsl.LIZ) != null) {
                str2 = c2324911Fsk2.LIZIZ;
            } else {
                str2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(strLIZ, str2);
            if (payloads.contains(Payload.UPDATE_LAST_NEW_MSG) && Intrinsics.areEqual(data.LJII, Boolean.valueOf(zAreEqual))) {
                return;
            }
        }
        super.onBind(data);
        AnnieXLynxModel annieXLynxModel = data.LJIIIIZZ;
        this.f = false;
        String strLIZ2 = this.k.LIZIZ.LIZ();
        C2324921Fsl c2324921Fsl2 = data.LJFF;
        if (c2324921Fsl2 != null && (c2324911Fsk = c2324921Fsl2.LIZ) != null) {
            str = c2324911Fsk.LIZIZ;
        } else {
            str = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(strLIZ2, str);
        data.LJII = Boolean.valueOf(zAreEqual2);
        TemplateData templateData = annieXLynxModel.getTemplateData();
        if (templateData != null) {
            Lazy lazy = DataUtil.LIZ;
            templateData.put("ui_data", DataUtil.LJFF(data.LIZIZ, data.LIZJ, zAreEqual2));
        }
        if (this.e == null) {
            int i = data.LJIIJ;
            if (i > 0) {
                iLIZ = C047S.LIZ(Integer.valueOf(i));
            } else {
                iLIZ = -2;
            }
            AnnieX annieX = AnnieX.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(annieX, context, annieXLynxModel);
            this.d.addView(annieXLynxViewCreateLynxView, new FrameLayout.LayoutParams(-1, iLIZ));
            this.e = annieXLynxViewCreateLynxView;
            annieXLynxViewCreateLynxView.load(annieXLynxModel, null, this.i);
            AnnieXLynxView annieXLynxView = this.e;
            if (annieXLynxView != null) {
                this.k.LIZIZ.LIZIZ(annieXLynxView);
                return;
            }
            return;
        }
        AnnieXLynxView annieXLynxView2 = this.e;
        if (annieXLynxView2 == null) {
            return;
        }
        annieXLynxView2.updateData(annieXLynxModel, null, this.j);
    }
}
