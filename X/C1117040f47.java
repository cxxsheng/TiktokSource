package X;

import android.os.SystemClock;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f47, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117040f47 {
    public final String LIZ;
    public final AppWidgetKey LIZIZ;
    public long LIZJ;

    public final void LIZJ() {
        LIZ(SystemClock.elapsedRealtime() - this.LIZJ, "success");
    }

    public final void LIZIZ(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        LIZ(SystemClock.elapsedRealtime() - this.LIZJ, errorMessage);
    }

    public C1117040f47(AppWidgetKey widgetKey, String processName) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        this.LIZ = processName;
        this.LIZIZ = widgetKey;
    }

    public final void LIZ(long j, String str) {
        String str2 = this.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widgetKey", this.LIZIZ.getValue());
        eventMapBuilderNewBuilder.appendParam("result", str);
        eventMapBuilderNewBuilder.appendParam("timeCost", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.example.ug.explore.api.widget.utils.AppWidgetApmMonitorModel", "com.example.ug.explore.api.widget.utils.AppWidgetApmMonitorModel", "monWidgetMonitorModel", "(Ljava/lang/String;J)V", "0");
    }
}
