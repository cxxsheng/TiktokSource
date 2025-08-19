package X;

import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16Tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20822116Tg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IPoiLynxKitDelegate delegate, AbsDitoBaseLynxView view, JSONObject params) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        delegate.sendEvent("poi_d_event_on_back_pressed", params);
    }
}
