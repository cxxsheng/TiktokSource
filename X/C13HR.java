package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SimilarAdGapType;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONObject;

/* renamed from: X.13HR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13HR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        List<String> lokiComponents;
        SimilarAdGapType similarAdGapType;
        AwemeRawAd awemeRawAdLIZIZ2;
        List<String> lokiComponents2;
        String str;
        Object objCreateFailure;
        SimilarAdInfo similarAdInfo;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (lokiComponents = awemeRawAdLIZIZ.getLokiComponents()) != null && lokiComponents.size() == 1) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            Object obj = null;
            if (awemeRawAdLIZIZ3 != null && (similarAdInfo = awemeRawAdLIZIZ3.getSimilarAdInfo()) != null) {
                similarAdGapType = similarAdInfo.getSimilarAdGapType();
            } else {
                similarAdGapType = null;
            }
            if (similarAdGapType == SimilarAdGapType.GAP_0 && CommercializeFeedServiceImpl.LJJJJZI().LJJJ().LJFF() == 1 && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (lokiComponents2 = awemeRawAdLIZIZ2.getLokiComponents()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) lokiComponents2)) != null) {
                try {
                    objCreateFailure = new JSONObject(str);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.but.adb5", "issim2adlokcom2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("host_data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("is_similar_ad_full_screen_container")) {
                    return true;
                }
            }
        }
        return false;
    }
}
