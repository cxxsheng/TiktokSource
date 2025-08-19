package com.bytedance.android.livesdk.dslservice.lynx;

import X.C2323631Fqg;
import X.C2323711Fqo;
import X.C2323751Fqs;
import X.C950980akH;
import X.C955860as9;
import X.C956230ask;
import X.InterfaceC1510040pHz;
import X.InterfaceC2323641Fqh;
import X.InterfaceC956240asl;
import X.InterfaceC956410at2;
import X.InterfaceC956450at6;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.ImageInterceptor;
import java.util.ArrayList;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS26S2000000_19;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class LynxProcess implements InterfaceC956410at2 {
    @Override // X.InterfaceC956410at2
    public final void LIZIZ(Context context, InterfaceC956450at6 interfaceC956450at6, ArrayList<InterfaceC1510040pHz> arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC956410at2
    public final void LIZJ(Map map, C2323751Fqs key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC956410at2
    public final void LIZLLL(C2323751Fqs key, InterfaceC956240asl interfaceC956240asl) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC956410at2
    public final boolean LJFF(C2323751Fqs c2323751Fqs, String str) {
        return false;
    }

    @Override // X.InterfaceC956410at2
    public final void LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC956410at2
    public final void release() {
    }

    @Override // X.InterfaceC956410at2
    public final InterfaceC956240asl LJ(C956230ask template, String data, ViewGroup viewGroup, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC956240asl interfaceC956240aslLIZ = LIZ(template, data, context, c955860as9, interfaceC2323641Fqh);
        viewGroup.addView(((C2323711Fqo) interfaceC956240aslLIZ).LIZJ);
        return interfaceC956240aslLIZ;
    }

    @Override // X.InterfaceC956410at2
    public final InterfaceC956240asl LIZ(C956230ask template, String data, Context context, C955860as9 c955860as9, final InterfaceC2323641Fqh interfaceC2323641Fqh) {
        Map mapLJII;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = template.LIZIZ.LIZIZ;
        if (str != null && str.length() == 0) {
            C2323631Fqg c2323631Fqg = C2323631Fqg.LIZLLL;
            ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(template, 44);
            c2323631Fqg.getClass();
            c2323631Fqg.LJ(2, aLambdaS934S0100000_50);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = template.LIZIZ.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        Uri uri = Uri.parse(str2);
        boolean zAreEqual = Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("air_strict_mode"));
        boolean zAreEqual2 = Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("enable_code_cache"));
        boolean zAreEqual3 = Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("compact_mode"));
        if (data.length() == 0) {
            mapLJII = MapsKt__MapsKt.emptyMap();
        } else {
            mapLJII = C950980akH.LJII(data);
        }
        TemplateData templateDataFromMap = TemplateData.fromMap(mapLJII);
        Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("webcast", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, zAreEqual, zAreEqual2, null, false, 1.0f), false);
        Intrinsics.checkNotNull(uri);
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, templateDataFromMap, null, zAreEqual3, "annieXCard");
        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelBuild);
        annieXLynxViewCreateLynxView.markOpenTime(annieXLynxModelBuild, Long.valueOf(jCurrentTimeMillis));
        final String str3 = template.LIZ.LIZ;
        annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, new IAnnieXLifeCycle() { // from class: com.bytedance.android.livesdk.dslservice.lynx.LynxProcess$getLifecycleObserve$1
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str4) {
                return null;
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
            public final void onTimingSetup(Map<String, Object> map) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                C2323631Fqg.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(str3, 4));
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                C2323631Fqg.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(str3, 5));
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri2, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri2, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str4) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str4);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str4) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str4);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String str4, boolean z) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str4, z);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri2, Throwable e) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri2, e);
                C2323631Fqg.LIZLLL.LIZLLL(new ALambdaS144S1100000_19(str3, e, 0));
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str4) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str4);
                C2323631Fqg.LIZLLL.LIZLLL(new ALambdaS26S2000000_19(str3, str4, 1));
                InterfaceC2323641Fqh interfaceC2323641Fqh2 = interfaceC2323641Fqh;
                if (interfaceC2323641Fqh2 != null) {
                    if (str4 == null) {
                        str4 = "UnKnow";
                    }
                    interfaceC2323641Fqh2.LIZJ("Lynx", str4, null);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri2, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri2, annieXLynxView);
                C2323631Fqg.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(str3, 6));
                InterfaceC2323641Fqh interfaceC2323641Fqh2 = interfaceC2323641Fqh;
                if (interfaceC2323641Fqh2 != null) {
                    interfaceC2323641Fqh2.LIZIZ(null, false, "");
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                C2323631Fqg.LIZLLL.LIZLLL(new ALambdaS174S1100000_50(str3, lynxError, 4));
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str4, String str5, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str4, str5, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str4) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str4);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context2, String str4, String str5, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str4, str5, f, f2, transformer, completionHandler);
            }
        });
        C2323751Fqs key = template.LIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        C2323711Fqo c2323711Fqo = new C2323711Fqo(annieXLynxViewCreateLynxView, key);
        c2323711Fqo.LIZLLL = c955860as9;
        return c2323711Fqo;
    }
}
