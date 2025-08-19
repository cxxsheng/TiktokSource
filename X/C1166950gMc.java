package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.search.utils.SearchSugBannerSettings;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166950gMc {
    public static final C1170910gT0 LIZ = new JsEventSubscriber() { // from class: X.0gT0
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "marketing_lynx_global_params")) {
                XReadableMap params = jsEvent.getParams();
                if (params != null && params.hasKey("mid_coupon_banner_showed")) {
                    C1166950gMc.LIZJ = params.getInt("mid_coupon_banner_showed");
                }
                if (params != null && params.hasKey("sug_coupon_banner_showed")) {
                    C1166950gMc.LJ = params.getInt("sug_coupon_banner_showed");
                }
            }
        }
    };
    public static AnnieXLynxView LIZIZ;
    public static int LIZJ;
    public static Map<String, Object> LIZLLL;
    public static int LJ;
    public static boolean LJFF;

    public static void LIZIZ() {
        AnnieXLynxView annieXLynxView = LIZIZ;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        LIZIZ = null;
        EventCenter.unregisterJsEventSubscriber("marketing_lynx_global_params", LIZ);
        LIZLLL = null;
        LJ = 0;
        LIZJ = 0;
        LJFF = false;
    }

    public static void LIZJ(Context context) {
        if (LIZIZ == null && context != null) {
            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
            Uri uri = Uri.parse((String) SearchSugBannerSettings.LIZ.getValue());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, null, LIZLLL, "annieXCard");
            LIZIZ = AnnieXApi.INSTANCE.createLynxView(context, annieXLynxModelBuild);
            AnnieXLynxView annieXLynxView = LIZIZ;
            if (annieXLynxView != null) {
                annieXLynxView.load(annieXLynxModelBuild, null, null);
            }
        }
    }

    public static void LIZ(Context context, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        EventCenter.registerJsEventSubscriber("marketing_lynx_global_params", LIZ);
        if (map != null) {
            LIZLLL = map;
        }
    }
}
