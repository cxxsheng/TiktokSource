package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.lynx.ui.EcomCustomUIImage;
import com.bytedance.android.live.lynx.ui.MultiLinkCustomUIImage;
import com.bytedance.android.live.lynx.ui.WebcastImage;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486600ogB {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0QF0] */
    public static C1486630ogE LIZ(Context context, final Uri uri, final CommonLifecycle commonLifecycle, long j, DataCenter dataCenter) {
        TemplateData templateDataFromMap;
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(commonLifecycle, "commonLifecycle");
        ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnie();
        C07Y1 c07y1 = new C07Y1(uri);
        Map<String, String> mapLJJLIIIJLJLI = ((InterfaceC1923607Yp) Annie.LJIIIZ(InterfaceC1923607Yp.class, "host")).LJJLIIIJLJLI();
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        for (Map.Entry<String, String> entry : mapLJJLIIIJLJLI.entrySet()) {
            String strLIZ2 = c07y1LIZLLL.LIZ(entry.getKey());
            if (strLIZ2 == null || strLIZ2.length() == 0) {
                c07y1LIZLLL.LIZIZ(entry.getKey(), entry.getValue());
            }
        }
        String strLIZ3 = c07y1LIZLLL.LIZ("business_type");
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZ3) && ((strLIZ = c07y1.LIZ("group")) == null || strLIZ.length() == 0)) {
            c07y1.LIZIZ("group", strLIZ3);
        }
        Uri uriLIZJ = c07y1.LIZJ();
        C0C7R c0c7r = C0C7R.LIZ;
        Uri uriLIZJ2 = c07y1LIZLLL.LIZJ();
        c0c7r.getClass();
        GsonMap gsonMapLIZ = C0C7R.LIZ(uriLIZJ, uriLIZJ2, dataCenter);
        if (gsonMapLIZ != null) {
            templateDataFromMap = TemplateData.fromMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("initialProps", gsonMapLIZ)));
        } else {
            templateDataFromMap = null;
        }
        AnnieXLynxModel annieXLynxModelBuild = new AnnieXLynxModelBuilder("webcast", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("location", c07y1LIZLLL.toString())), LynxViewBuilderParams.copy$default(LynxViewBuilderParams.Companion.parseUri(uriLIZJ), false, null, null, null, 0, 0, 0.0f, false, false, null, false, 0, 0, CollectionsKt__CollectionsKt.listOf((Object[]) new Behavior[]{new Behavior() { // from class: X.0qZ4
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new WebcastImage(context2);
            }
        }, new Behavior() { // from class: X.0qZ6
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<View> createUI(LynxContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new EcomCustomUIImage(context2);
            }
        }, new Behavior() { // from class: X.0qZ1
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<View> createUI(LynxContext lynxContext) {
                return new MultiLinkCustomUIImage(lynxContext);
            }
        }}), null, null, null, false, false, false, false, null, false, 0.0f, 16769023, null), false).build(uriLIZJ, true, templateDataFromMap, null, "annieXCard");
        final AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelBuild);
        if (C668520Q3z.LIZ.getValue().LIZIZ()) {
            annieXLynxViewCreateLynxView.setTag(R.id.ayd, commonLifecycle);
            annieXLynxViewCreateLynxView.addLynxViewClient(new LynxViewClient() { // from class: X.0ogC
                @Override // com.lynx.tasm.LynxViewClient
                public final void onRuntimeReady() {
                    CommonLifecycle commonLifecycle2;
                    super.onRuntimeReady();
                    Object tag = annieXLynxViewCreateLynxView.getTag(R.id.ayd);
                    if ((tag instanceof CommonLifecycle) && (commonLifecycle2 = (CommonLifecycle) tag) != null) {
                        commonLifecycle2.onLoadSuccess(annieXLynxViewCreateLynxView);
                    }
                }
            });
        } else {
            annieXLynxViewCreateLynxView.addLynxViewClient(new LynxViewClient() { // from class: X.0ogD
                @Override // com.lynx.tasm.LynxViewClient
                public final void onRuntimeReady() {
                    super.onRuntimeReady();
                    commonLifecycle.onLoadSuccess(annieXLynxViewCreateLynxView);
                }
            });
        }
        annieXLynxViewCreateLynxView.markOpenTime(annieXLynxModelBuild, Long.valueOf(j));
        return new C1486630ogE(annieXLynxViewCreateLynxView, annieXLynxModelBuild, new InterfaceC1009640cGt() { // from class: X.0QF0
            @Override // X.InterfaceC1009640cGt
            public final void onRuntimeReady(View view) {
                commonLifecycle.onLoadSuccess(view);
            }

            @Override // X.InterfaceC1009640cGt
            public final void onLoadFailed(View view, String str) {
                commonLifecycle.onLoadFail(view, uri.toString(), str);
            }

            @Override // X.InterfaceC1009640cGt
            public final void onLoadStart(Uri uri2, View view) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                commonLifecycle.onLoadStart(view, true);
            }
        });
    }
}
