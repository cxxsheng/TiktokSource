package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664210tIe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1661790tEk params) {
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject();
        String str = params.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("group_id", str);
        jSONObject.put("index", 0);
        jSONObject.put("image_index", params.LIZIZ);
        String str3 = params.LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("enter_from", str3);
        jSONObject.put("duration", 0L);
        jSONObject.put("video_bitrate", Float.valueOf(0.0f));
        jSONObject.put("block_type", 0);
        jSONObject.put("format", "mp4");
        jSONObject.put("video_duration", 0L);
        String str4 = params.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put(PushMessageHelper.ERROR_TYPE, str4);
        String str5 = params.LJ;
        if (str5 != null) {
            str2 = str5;
        }
        jSONObject.put("url", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("image_play_fail", jSONObject, "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.utils.SlidesMonitor", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.utils.SlidesMonitor", "reportSlidesVideoClipFailed", "(Lcom/ss/android/ugc/aweme/discover/mixfeed/ui/photosview/model/SlidesVideoClipParams;)V", "0");
    }

    public static void LIZ(HorizonImageLoadParams params, List trackContexts) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        JSONObject jSONObject = new JSONObject();
        String str = params.LJIIJ;
        if (str == null) {
            str = "";
        }
        jSONObject.put("url", str);
        params.LIZ(jSONObject);
        TrackerAttributionWrapper.LJI("slides_image_load", jSONObject, trackContexts, "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.utils.SlidesMonitor", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.utils.SlidesMonitor", "reportSlidesImageLoad", "(Lcom/ss/android/ugc/aweme/horizon/model/HorizonImageLoadParams;Ljava/util/List;)V", "0");
    }
}
