package X;

import android.text.TextUtils;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18XP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C18YD c18yd, String label, JSONObject extraData, JSONObject adExtraData) throws JSONException {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        if (!TextUtils.isEmpty(label) && c18yd != null) {
            if (!TextUtils.isEmpty(c18yd.getLogExtra())) {
                extraData.put("log_extra", c18yd.getLogExtra());
            }
            extraData.put("ad_fetch_time", c18yd.c);
            adExtraData.putOpt("load_type", Integer.valueOf(c18yd.F));
            extraData.put("is_ad_event", ProfileManager.VERSION);
            extraData.putOpt("ad_extra_data", adExtraData);
            IAdEventDepend iAdEventDepend = (IAdEventDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdEventDepend.class, null, 2, null);
            if (iAdEventDepend != null) {
                iAdEventDepend.onAdEvent("splash_ad", label, c18yd.k, 0L, extraData, "umeng");
            }
        }
    }
}
