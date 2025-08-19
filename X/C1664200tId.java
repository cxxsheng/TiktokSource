package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664200tId {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(HorizonImageLoadParams params, List trackContexts) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        JSONObject jSONObject = new JSONObject();
        String str = params.LJIIJ;
        if (str == null) {
            str = "";
        }
        jSONObject.put("url", str);
        params.LIZ(jSONObject);
        TrackerAttributionWrapper.LJI("slides_image_load", jSONObject, trackContexts, "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.utils.ImageLoadMonitor", "reportSlidesImageLoad", "(Lcom/ss/android/ugc/aweme/horizon/model/HorizonImageLoadParams;Ljava/util/List;)V", "0");
    }
}
