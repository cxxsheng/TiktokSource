package X;

import com.ss.android.ugc.aweme.frame_extract.model.ExtractConfig;
import com.ss.android.ugc.aweme.frame_extract.model.MediaInfo;
import com.ss.android.ugc.aweme.poi.anchor.recommend.model.PoiFrameMediaSourceInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.0SHG, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHG {
    public static final C0SHG LIZ = new C0SHG();

    public static MediaInfo LIZ(PoiFrameMediaSourceInfo poiFrameMediaSourceInfo, int i, int i2) {
        return new MediaInfo(1, poiFrameMediaSourceInfo.LIZ, (int) poiFrameMediaSourceInfo.LIZJ, (int) poiFrameMediaSourceInfo.LIZLLL, 0, 0, new ExtractConfig(true, 0, null, 0, 0, 1, Math.max(i2, i)));
    }

    public static MediaInfo LIZIZ(PoiFrameMediaSourceInfo poiFrameMediaSourceInfo, List list, int i, int i2) {
        new ExtractConfig(true, 1, list, 0, 0, 1, Math.max(i2, i));
        return new MediaInfo(2, poiFrameMediaSourceInfo.LIZ, (int) poiFrameMediaSourceInfo.LIZJ, (int) poiFrameMediaSourceInfo.LIZLLL, 0, 0, new ExtractConfig(false, 0, null, 0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 256));
    }
}
