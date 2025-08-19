package X;

import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.applog.IAppLogDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qPG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1552990qPG implements IAdEventDepend {
    @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
    public final void onEventV3(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        if (companion.getService(IAppLogDepend.class, null) != null) {
            IAppLogDepend iAppLogDepend = (IAppLogDepend) companion.getService(IAppLogDepend.class, null);
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3(eventName, jSONObject);
                return;
            }
            return;
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, jSONObject, "com.bytedance.android.ad.sdk.impl.AdEventDepend", "com.bytedance.android.ad.sdk.impl.AdEventDepend", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // com.bytedance.android.ad.sdk.api.IAdEventDepend
    public void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3) {
        if (str2 == null) {
            return;
        }
        if (Intrinsics.areEqual(str2, "click")) {
            str2 = "realtime_click";
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("tag", str);
        pairArr[1] = TuplesKt.to("value", Long.valueOf(j));
        pairArr[2] = TuplesKt.to("ext_value", Long.valueOf(j2));
        if (str3 == null) {
            str3 = "umeng";
        }
        pairArr[3] = TuplesKt.to("category", str3);
        pairArr[4] = TuplesKt.to("is_ad_event", ProfileManager.VERSION);
        ExtensionsKt.putAll(jSONObject, MapsKt__MapsKt.mapOf(pairArr));
        onEventV3(str2, jSONObject);
    }
}
