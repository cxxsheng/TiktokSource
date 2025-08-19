package X;

import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZ0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZ0 {
    public static final QLiveData<C409450Fum> LIZ = new QLiveData<>();
    public static final HashMap<String, Long> LIZIZ;
    public static boolean LIZJ;
    public static long LIZLLL;

    static {
        Keva keva = C829100WXp.LIZ;
        LIZJ = keva.getBoolean("close_all_video_danmaku", false);
        LIZLLL = keva.getLong("last_check_cache_time", 0L);
        keva.getInt("close_all_danmaku_guide_shown_times", 0);
        keva.getLong("close_all_danmaku_guide_last_show_time", 0L);
        String string = keva.getString("closed_aids", "{}");
        AhaUtil.Companion.getClass();
        Object objFromJson = GsonProtectorUtils.fromJson(Json.INSTANCE.getGson(), string, new TypeToken<HashMap<String, Long>>() { // from class: X.0WYX
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        LIZIZ = (HashMap) objFromJson;
    }
}
