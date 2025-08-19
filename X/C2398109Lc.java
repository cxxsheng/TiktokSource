package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2398109Lc {
    public final LVImageScene LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;

    public final Map<String, Object> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ(Scene.SCENE_SERVICE, this.LIZ.getScene(), linkedHashMap);
        LIZIZ("albumId", this.LIZIZ, linkedHashMap);
        LIZIZ("seriesId", this.LIZJ, linkedHashMap);
        LIZIZ("liveRoomId", null, linkedHashMap);
        LIZIZ("episodeId", null, linkedHashMap);
        LIZIZ("enterFrom", null, linkedHashMap);
        LIZIZ("fromPage", null, linkedHashMap);
        LIZIZ("isLongVideo", String.valueOf(this.LIZLLL), linkedHashMap);
        return linkedHashMap;
    }

    public C2398109Lc(LVImageScene caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        this.LIZ = caller;
    }

    public static final void LIZIZ(String str, String str2, Map map) {
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            map.put(str, str2);
        }
    }
}
