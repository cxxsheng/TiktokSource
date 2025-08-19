package X;

import android.text.TextUtils;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.proxy.CommerceMainServiceUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027120cj5 {
    public static final C1027120cj5 LIZ = new C1027120cj5();

    public static JSONObject LIZ(Aweme aweme, SimplePromotion simplePromotion, String str) throws JSONException {
        String metaParam;
        JSONObject jSONObject;
        boolean z;
        String shopAdData;
        String metaParam2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str2 = null;
        if (simplePromotion == null) {
            metaParam = null;
        } else {
            try {
                metaParam = simplePromotion.getMetaParam();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.met26", "gmet1", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.ensureNotReachHere("MetaUtil" + e);
                return new JSONObject();
            }
        }
        if (!TextUtils.isEmpty(metaParam)) {
            if (simplePromotion != null) {
                metaParam2 = simplePromotion.getMetaParam();
            } else {
                metaParam2 = null;
            }
            jSONObject = new JSONObject(metaParam2);
        } else {
            jSONObject = new JSONObject();
        }
        if (CommerceMainServiceUtil.LIZ().LIZLLL(aweme) && aweme.isAd()) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("is_ad_traffic", z);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (shopAdData = awemeRawAdLIZIZ.getShopAdData()) != null) {
            if (!(!TextUtils.isEmpty(shopAdData))) {
                shopAdData = null;
            }
            if (shopAdData != null) {
                jSONObject.put("shop_ad_data", shopAdData);
            }
        }
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                str2 = str;
            }
            if (str2 != null) {
                jSONObject.put("entrance_info", str);
            }
        }
        return jSONObject;
    }
}
