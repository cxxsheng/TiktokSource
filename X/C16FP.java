package X;

import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;

/* renamed from: X.16FP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16FP {
    public static String LIZ(UgcSceneType ugcSceneType) {
        if (ugcSceneType != null) {
            int i = C16FG.LIZ[ugcSceneType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return "native_poi_video_with_rate";
                        }
                        return "";
                    }
                    return "native_rate_list_goods";
                }
                return "native_rate_list_poi";
            }
            return "native_poi";
        }
        return "";
    }
}
