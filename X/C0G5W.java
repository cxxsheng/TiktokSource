package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageTypeKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0G5W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5W {
    public final NearbyPageType LIZ;

    public C0G5W(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public static String LIZ(Aweme aweme, NearbyPageType nearbyPageType) throws JSONException {
        String str;
        if (aweme != null) {
            aweme.hasLifeSpuPoi();
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("group_id", aweme.getAid());
                Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
                int i = NearbyPageTypeKt.WhenMappings.$EnumSwitchMapping$0[nearbyPageType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        str = "homepage_fresh";
                    } else {
                        str = "life_dual_idpt";
                    }
                } else {
                    str = "homepage_life";
                }
                jSONObject2.put("enter_from", str);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("like_info", jSONObject2));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.vh.nea138", "gnealifviliki", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
