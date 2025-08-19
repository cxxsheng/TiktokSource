package X;

import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.18nV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21433018nV {
    @JvmStatic
    public static final JSONObject LIZ(VideoCacheModel videoCacheModel, JSONObject jSONObject) {
        String str;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (videoCacheModel != null) {
            C18O6 oneStageModel = videoCacheModel.getOneStageModel();
            if (oneStageModel != null) {
                C1758450vke c1758450vke = oneStageModel.LIZIZ;
                if (c1758450vke != null) {
                    str = c1758450vke.LIZIZ;
                } else {
                    str = null;
                }
                ExtensionsKt.safePut(jSONObject, "post_done_extra", str);
            }
            VideoAd videoAd = videoCacheModel.getVideoAd();
            if (videoAd != null) {
                ExtensionsKt.safePut(jSONObject, "cid", Long.valueOf(videoAd.getId()));
                ExtensionsKt.safePut(jSONObject, "req_id", videoAd.getRequestId());
                ExtensionsKt.safePut(jSONObject, "rit", Integer.valueOf(videoAd.getRit()));
            }
        }
        return jSONObject;
    }
}
