package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512490pLw extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "adInfo";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        Object objCreateFailure;
        Long adId;
        Integer num;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        Aweme awemeLIZJ = LIZJ();
        List<String> urlList = null;
        if (awemeLIZJ != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZJ);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (awemeRawAdLIZIZ != null) {
            jSONObject.put("cid", awemeRawAdLIZIZ.getCreativeIdStr());
            jSONObject.put("group_id", String.valueOf(awemeRawAdLIZIZ.getGroupId()));
            jSONObject.put("ad_type", awemeRawAdLIZIZ.getSystemOrigin());
            jSONObject.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
            jSONObject.put("download_url", awemeRawAdLIZIZ.getDownloadUrl());
            jSONObject.put(Constants.PACKAGE_NAME, awemeRawAdLIZIZ.getPackageName());
            jSONObject.put("app_name", awemeRawAdLIZIZ.getAppName());
            UrlModel clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList();
            if (clickTrackUrlList != null) {
                urlList = clickTrackUrlList.getUrlList();
            }
            jSONObject.put("track_url_list", new JSONArray((Collection) urlList));
            Aweme awemeLIZJ2 = LIZJ();
            if (awemeLIZJ2 != null && (num = awemeLIZJ2.duration) != null) {
                jSONObject.put("video_duration", num.intValue());
            }
            if (awemeRawAdLIZIZ.getAdId() != null && ((adId = awemeRawAdLIZIZ.getAdId()) == null || adId.longValue() != 0)) {
                jSONObject.put("code", 1);
                iReturn.onRawSuccess(jSONObject);
                return;
            }
        } else {
            try {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.lok16", "h", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        iReturn.onFailed(0, "cannot find raw_ad_data in host", jSONObject);
    }
}
