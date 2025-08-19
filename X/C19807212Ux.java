package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.locallife.tempo2.view.holder.CustomTempoFrameLayout;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12Ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19807212Ux implements InterfaceC1871080ygJ {
    public static final C19807212Ux LIZ = new C19807212Ux();
    public static final ConcurrentHashSet<String> LIZIZ = new ConcurrentHashSet<>();

    @Override // X.InterfaceC1871080ygJ
    public final void LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (LIZIZ.add(url)) {
            Intrinsics.checkNotNullParameter(AnnieX.INSTANCE, "<this>");
            AnnieXApi.INSTANCE.preloadTemplate(url, false, null);
        }
    }

    @Override // X.InterfaceC1871080ygJ
    public final C1871090ygK LIZ(Context context, final C0Z18 params, final View view, C0Z18 c0z18, CustomTempoFrameLayout container) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(container, "container");
        if (c0z18 != null && (view instanceof AnnieXLynxView)) {
            if (Intrinsics.areEqual(params.LIZ, c0z18.LIZ)) {
                if (!Intrinsics.areEqual(params.LIZIZ, c0z18.LIZIZ)) {
                    LynxView lynxView = (LynxView) view;
                    Map<String, Object> mapEmptyMap = params.LIZIZ;
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    lynxView.updateData(mapEmptyMap);
                }
                if (!Intrinsics.areEqual(params.LIZJ, c0z18.LIZJ)) {
                    Map<String, Object> map = params.LIZJ;
                    Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    ((LynxView) view).updateGlobalProps(map);
                }
                Intrinsics.checkNotNull(view);
                return new C1871090ygK(view, new Runnable() { // from class: X.12Uz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LynxView lynxView2;
                        View view2 = view;
                        if ((view2 instanceof AnnieXLynxView) && (lynxView2 = (LynxView) view2) != null) {
                            lynxView2.destroy();
                        }
                    }
                });
            }
            ((LynxView) view).destroy();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        }
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("life_service_bid", MapsKt__MapsKt.emptyMap(), LynxViewBuilderParams.Companion.parseUri(params.LIZ), false);
        Uri uri = params.LIZ;
        TemplateData templateDataFromMap = TemplateData.fromMap(params.LIZIZ);
        Map<String, ? extends Object> map2 = params.LIZJ;
        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, false, templateDataFromMap, map2, "annieXCard");
        final AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelBuild);
        annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, new IAnnieXLifeCycle() { // from class: X.0Z17
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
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
            public final void onTimingSetup(Map<String, Object> map3) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map3);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri2, Throwable th) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri2, th);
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
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                Function1<? super String, Unit> function1 = params.LJ;
                if (function1 != null) {
                    function1.invoke(str);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri2, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri2, annieXLynxView);
                Function0<Unit> function0 = params.LJFF;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String resFrom, boolean z) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri2, AnnieXLynxView annieXLynxView) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri2, annieXLynxView);
                Function0<Unit> function0 = params.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                int errorCode;
                String msg;
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                Function2<? super Integer, ? super String, Unit> function2 = params.LJI;
                if (function2 != null) {
                    if (lynxError != null) {
                        errorCode = lynxError.getErrorCode();
                    } else {
                        errorCode = 0;
                    }
                    Integer numValueOf = Integer.valueOf(errorCode);
                    if (lynxError == null || (msg = lynxError.getMsg()) == null) {
                        msg = "";
                    }
                    function2.invoke(numValueOf, msg);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str, String str2, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map3, Map<String, Long> map4, String str) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map3, map4, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context2, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str, str2, f, f2, transformer, completionHandler);
            }
        });
        container.addView(annieXLynxViewCreateLynxView, new ViewGroup.LayoutParams(-1, -1));
        return new C1871090ygK(annieXLynxViewCreateLynxView, new Runnable() { // from class: X.12Uy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                annieXLynxViewCreateLynxView.destroy();
            }
        });
    }
}
