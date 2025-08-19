package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0okp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489480okp implements InterfaceC1489010ok4 {
    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) {
        String str;
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        if (jSONObject == null) {
            return;
        }
        String fTask = jSONObject.optString("f_task_type");
        String fTaskSceneName = jSONObject.optString("f_scene_type");
        if (Intrinsics.areEqual(fTaskSceneName, "f_normal_task")) {
            str = "lifeservice_task_page";
        } else {
            str = "lifeservice_task_game";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//detail");
        Bundle bundle = new Bundle();
        bundle.putString("video_from", "lifeservice_task_page");
        bundle.putString("enter_from", str);
        C16DW c16dw = new C16DW();
        Intrinsics.checkNotNull(fTask);
        Intrinsics.checkNotNullParameter(fTask, "fTask");
        c16dw.LJJLIIIJLLLLLLLZ = fTask;
        Intrinsics.checkNotNull(fTaskSceneName);
        Intrinsics.checkNotNullParameter(fTaskSceneName, "fTaskSceneName");
        c16dw.LJJLIIJ = fTaskSceneName;
        bundle.putSerializable("poi_feed_param", c16dw.LIZIZ());
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
    }
}
