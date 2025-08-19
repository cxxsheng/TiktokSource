package X;

import android.app.Activity;
import com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorsKt;

/* renamed from: X.0zWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903680zWt {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LinkedHashMap();
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        ExecutorsKt.from(iOExecutor);
    }

    public static void LIZLLL(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    public static void LIZ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        PoiPreloadManager.LJIIJJI().LJ(uuid);
    }

    public static String LIZIZ(Activity activity, PreloadConfig config, String poiSchema, String predictionMode, boolean z, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(poiSchema, "poiSchema");
        Intrinsics.checkNotNullParameter(predictionMode, "predictionMode");
        return PoiPreloadManager.LJIIJJI().LJFF(activity, config, poiSchema, predictionMode, z, map, map2);
    }
}
