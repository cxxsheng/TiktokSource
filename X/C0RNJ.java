package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RNJ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RNJ {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static volatile long LIZLLL;
    public static String LJ = "";
    public static volatile long LJFF;

    public static void LIZ(int i, int i2, String str, String str2, String str3) {
        if (LIZLLL > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - LIZLLL;
            LIZLLL = 0L;
            C0RNN c0rnnLIZLLL = TeenInnerServiceProxy.INSTANCE.LIZLLL();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("shoot_entrance", LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_shoot_page");
            eventMapBuilderNewBuilder.appendParam("start_method", LJ);
            eventMapBuilderNewBuilder.appendParam("end_method", str);
            eventMapBuilderNewBuilder.appendParam("end_status", str2);
            eventMapBuilderNewBuilder.appendParam("recognize_cnt", i);
            eventMapBuilderNewBuilder.appendParam("recognize_duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("recognize_groot_num", i2);
            eventMapBuilderNewBuilder.appendParam("recognize_pedia_id_list", str3);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c0rnnLIZLLL.onEvent("teen_recognize_end", mapBuilder);
        }
    }
}
