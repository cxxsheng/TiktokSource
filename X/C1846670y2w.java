package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0y2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846670y2w {
    public static final String LIZ(SharePackage sharePackage) throws JSONException {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Set<String> setKeySet2 = sharePackage.getExtras().keySet();
            if (setKeySet2 == null) {
                return null;
            }
            for (String str : setKeySet2) {
                if (!Intrinsics.areEqual(str, "invite_share_biz_extra")) {
                    jSONObject2.put(str, sharePackage.getExtras().get(str));
                } else {
                    Bundle bundle = sharePackage.getExtras().getBundle(str);
                    JSONObject jSONObject3 = new JSONObject();
                    if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                        for (String str2 : setKeySet) {
                            jSONObject3.put(str2, bundle.get(str2));
                        }
                    }
                    jSONObject.put(str, jSONObject3);
                }
            }
            jSONObject.put("extras", jSONObject2);
            jSONObject.put(MiPushMessage.KEY_TITLE, sharePackage.getTitle());
            jSONObject.put("url", sharePackage.getUrl());
            jSONObject.put("itemType", sharePackage.getItemType());
            jSONObject.put("identifier", sharePackage.getIdentifier());
            jSONObject.put(MiPushMessage.KEY_DESC, sharePackage.getDescription());
            jSONObject.put("urlV2", sharePackage.getUrlV2());
            jSONObject.put("urlV2Version", sharePackage.getUrlV2Version());
            jSONObject.put("isFeedLiveShare", sharePackage.isFeedLiveShare());
            jSONObject.put("isLocal", sharePackage.isLocal());
            jSONObject.put("distanceKm", sharePackage.getDistanceKm());
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sha.mo.img15", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
            return null;
        }
    }
}
