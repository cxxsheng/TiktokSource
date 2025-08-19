package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewActivity;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.160k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207471160k implements InterfaceC1489010ok4 {
    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        if (jSONObject != null && jSONObject.has("lat") && jSONObject.has("lon")) {
            String strOptString = jSONObject.optString("city_code");
            PoiMapParams poiMapParams = new PoiMapParams();
            String strOptString2 = jSONObject.optString("name");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            poiMapParams.setPoiName(strOptString2);
            String strOptString3 = jSONObject.optString("address");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            poiMapParams.setPoiAddress(strOptString3);
            poiMapParams.setPoiLatitude(String.valueOf(jSONObject.optDouble("lat")));
            poiMapParams.setPoiLongitude(String.valueOf(jSONObject.optDouble("lon")));
            poiMapParams.setLocal(C160M.LIZJ(strOptString));
            String strOptString4 = jSONObject.optString("sale_channel");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            poiMapParams.setSaleChannel(strOptString4);
            Intent intent = new Intent(context, (Class<?>) PoiRouteNewActivity.class);
            intent.putExtra("poi_map_params", poiMapParams);
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(R.anim.slide_in_right, 0);
            }
        }
    }
}
