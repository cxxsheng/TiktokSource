package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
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
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FrK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324031FrK implements InterfaceC2325011Fsu {
    public final ShoppingGuideViewModel LIZ;
    public final ViewGroup LIZIZ;
    public final InterfaceC2324001FrH LIZJ;
    public AnnieXLynxView LIZLLL;
    public AbstractC2301711EwQ LJ;
    public final C2323471FqQ LJFF;
    public final C2323461FqP LJI;

    @Override // X.InterfaceC2325011Fsu
    public final void remove() {
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.LIZLLL = null;
        this.LJ = null;
    }

    @Override // X.InterfaceC2325011Fsu
    public final void LIZ(C2324321Frn card) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(card, "card");
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            Context context = viewGroup.getContext();
            Lazy lazy = DataUtil.LIZ;
            AbstractC2301711EwQ abstractC2301711EwQLIZLLL = DataUtil.LIZLLL(this.LIZ, card.LIZ, card.LIZIZ, card.LIZJ, null, context, 0L, card.LIZLLL);
            this.LJ = abstractC2301711EwQLIZLLL;
            if (abstractC2301711EwQLIZLLL instanceof C2301721EwR) {
                Intrinsics.checkNotNull(context);
                C2301721EwR c2301721EwR = (C2301721EwR) abstractC2301711EwQLIZLLL;
                AnnieXLynxModel annieXLynxModel = c2301721EwR.LJIIIIZZ;
                if (this.LIZLLL == null) {
                    int i = c2301721EwR.LJIIJ;
                    if (i > 0) {
                        iLIZ = C047S.LIZ(Integer.valueOf(i));
                    } else {
                        iLIZ = -2;
                    }
                    AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModel);
                    viewGroup.addView(annieXLynxViewCreateLynxView, new FrameLayout.LayoutParams(-1, iLIZ));
                    this.LIZLLL = annieXLynxViewCreateLynxView;
                    annieXLynxViewCreateLynxView.load(annieXLynxModel, null, this.LJFF);
                    AnnieXLynxView annieXLynxView = this.LIZLLL;
                    if (annieXLynxView != null) {
                        this.LIZJ.LIZIZ(annieXLynxView);
                        return;
                    }
                    return;
                }
                AnnieXLynxView annieXLynxView2 = this.LIZLLL;
                if (annieXLynxView2 == null) {
                    return;
                }
                annieXLynxView2.updateData(annieXLynxModel, null, this.LJI);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1FqQ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1FqP] */
    public C2324031FrK(ShoppingGuideViewModel shoppingGuideViewModel, ViewGroup viewGroup, C2324231Fre handle) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = viewGroup;
        this.LIZJ = handle;
        this.LJFF = new IAnnieXLifeCycle() { // from class: X.1FqQ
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
                AbstractC2301711EwQ abstractC2301711EwQ = this.a.LJ;
                c2325451Ftc.getClass();
                C2325451Ftc.LJIJI(abstractC2301711EwQ);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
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
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                this.a.LIZJ.LIZJ();
                C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                AbstractC2301711EwQ abstractC2301711EwQ = this.a.LJ;
                c2325451Ftc.getClass();
                C2325451Ftc.LJIJI(abstractC2301711EwQ);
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
        this.LJI = new IAnnieXLifeCycle() { // from class: X.1FqP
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
                AbstractC2301711EwQ abstractC2301711EwQ = this.a.LJ;
                c2325451Ftc.getClass();
                C2325451Ftc.LJIJI(abstractC2301711EwQ);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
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
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                AbstractC2301711EwQ abstractC2301711EwQ = this.a.LJ;
                c2325451Ftc.getClass();
                C2325451Ftc.LJIJI(abstractC2301711EwQ);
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
}
