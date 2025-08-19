package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19NO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19NO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(EventMapBuilder eventMapBuilder, C19NJ c19nj) {
        HashMap<String, String> map;
        if (c19nj != null && (map = c19nj.LIZLLL) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, C19NJ c19nj, boolean z) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (c19nj != null) {
            str = c19nj.LIZ;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("enter_from", str);
        if (c19nj != null) {
            str2 = c19nj.LIZJ;
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("to_app", str2);
        if (c19nj != null) {
            str4 = c19nj.LIZIZ;
        }
        eventMapBuilder.appendParam("group_id", str4);
        if (z) {
            str3 = "wakeup";
        } else {
            str3 = "download";
        }
        eventMapBuilder.appendParam("window_type", str3);
        LIZIZ(eventMapBuilder, c19nj);
    }

    public static void LIZJ(C19NJ c19nj, Long l, Integer num, String str, int i) {
        if ((i & 2) != 0) {
            l = 0L;
        }
        if ((i & 4) != 0) {
            num = 0;
        }
        String str2 = null;
        if ((i & 8) != 0) {
            str = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZIZ(eventMapBuilderNewBuilder, c19nj);
        if (c19nj != null) {
            str2 = c19nj.LIZJ;
        }
        eventMapBuilderNewBuilder.appendParam("to_app", str2);
        eventMapBuilderNewBuilder.appendParam("error_code", num);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str);
        eventMapBuilderNewBuilder.appendParam("cost_time", l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("diversion_app_download_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "com.ss.android.ugc.aweme.diversion.DiversionEventReportHelper", "mobDownloadResult", "(Lcom/ss/android/ugc/aweme/diversion/model/DiversionEnterParams;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }
}
