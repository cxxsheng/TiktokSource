package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.bean.GuideViewType;
import com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15LY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15LY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String event, String from, Function1 function1) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(from, "from");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", from);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(event, mapBuilder);
    }

    public static void LIZ(String event, String from, String str, String str2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(from, "from");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", from);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("status", str);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("extra_report_params", str2);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(event, mapBuilder);
    }

    public static void LIZJ(String event, C20545615Kx config, String str, Function1 function1) {
        GuideViewType guideViewType;
        InAppDialogStyle inAppDialogStyle;
        C15LT c15lt;
        String str2;
        InAppDialogStyle inAppDialogStyle2;
        C15LZ c15lz;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(config, "config");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", config.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("cert_token", config.LIZJ.certToken());
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        String str3 = config.LJ;
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("extra_report_params", str3);
        }
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("status", str);
        }
        C20545915La c20545915La = config.LIZ;
        if (c20545915La == null || (guideViewType = c20545915La.LJFF) == null) {
            guideViewType = GuideViewType.DIALOG;
        }
        eventMapBuilderNewBuilder.appendParam("guide_view", guideViewType.reportName);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        if (config.LJII) {
            C20545915La c20545915La2 = config.LIZ;
            if (c20545915La2 == null || (c15lz = c20545915La2.LIZLLL) == null || (inAppDialogStyle2 = c15lz.LJFF) == null) {
                inAppDialogStyle2 = InAppDialogStyle.MIDDLE;
            }
            eventMapBuilderNewBuilder.appendParam("window_location", inAppDialogStyle2.reportName);
        } else {
            C20545915La c20545915La3 = config.LIZ;
            if (c20545915La3 == null || (c15lt = c20545915La3.LIZJ) == null || (inAppDialogStyle = c15lt.LJI) == null) {
                inAppDialogStyle = InAppDialogStyle.MIDDLE;
            }
            eventMapBuilderNewBuilder.appendParam("window_location", inAppDialogStyle.reportName);
        }
        Boolean bool = config.LJIIIZ;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            String str4 = "gif";
            if (config.LJIIIIZZ) {
                str2 = "gif";
            } else {
                str2 = "jpg";
            }
            eventMapBuilderNewBuilder.appendParam("expected_guide_pic_type", str2);
            if (!zBooleanValue) {
                str4 = "jpg";
            }
            eventMapBuilderNewBuilder.appendParam("guide_pic_type", str4);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(event, mapBuilder);
    }
}
