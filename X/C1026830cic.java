package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026830cic {
    public static final /* synthetic */ int LIZ = 0;

    public static final void LIZIZ(Exception exc) {
        EnsureManager.ensureNotReachHere(exc);
    }

    public static String LIZ(Aweme aweme) {
        String shopAdData;
        JSONObject jSONObject = new JSONObject();
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (shopAdData = awemeRawAdLIZIZ.getShopAdData()) == null || !(!TextUtils.isEmpty(shopAdData))) {
            return null;
        }
        jSONObject.put("shop_ad_data", shopAdData);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
