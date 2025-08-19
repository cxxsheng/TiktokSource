package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.03nY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C992103nY {
    public static final String LIZ;
    public static final Map<Integer, String> LIZIZ;
    public static final Map<Integer, String> LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(600, "share_fission_red_packet_collect_lottie_600.json"), TuplesKt.to(800, "share_fission_red_packet_collect_lottie_800.json"), TuplesKt.to(1200, "share_fission_red_packet_collect_lottie_1200.json"), TuplesKt.to(1800, "share_fission_red_packet_collect_lottie_1800.json"), TuplesKt.to(2800, "share_fission_red_packet_collect_lottie_2800.json"));
        LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(600, "share_fission_complete_pendant_lottie_600.json"), TuplesKt.to(800, "share_fission_complete_pendant_lottie_800.json"), TuplesKt.to(1200, "share_fission_complete_pendant_lottie_1200.json"), TuplesKt.to(1800, "share_fission_complete_pendant_lottie_1800.json"), TuplesKt.to(2800, "share_fission_complete_pendant_lottie_2800.json"));
    }
}
