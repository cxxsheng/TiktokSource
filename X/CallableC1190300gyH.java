package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0gyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class CallableC1190300gyH<V> implements Callable {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ int e;

    public CallableC1190300gyH(int i, int i2, long j, Bitmap bitmap, Long l) {
        this.a = bitmap;
        this.b = i;
        this.c = j;
        this.d = l;
        this.e = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int length;
        Long lValueOf;
        Integer num = C1190230gyA.LIZIZ;
        if (num != null) {
            length = num.intValue();
        } else {
            length = C1218180hhF.LIZJ(95, this.a).length / 1024;
        }
        if (this.b == 1) {
            lValueOf = Long.valueOf(this.c);
        } else {
            lValueOf = this.d;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("pre_success", this.b);
        eventMapBuilderNewBuilder.appendParam("pre_process_time", lValueOf);
        eventMapBuilderNewBuilder.appendParam("upload_data_size", this.e / 1024);
        eventMapBuilderNewBuilder.appendParam("origin_data_size", length);
        Long l = this.d;
        if (l != null) {
            l.longValue();
            eventMapBuilderNewBuilder.appendParam("task_running_duration", l.longValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vision_search_image_compression", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.visualsearch.utils.VSearchOptUtils", "com.ss.android.ugc.aweme.search.visualsearch.utils.VSearchOptUtils$doMob$1", "call", "()V", "0");
        C1190230gyA.LIZ();
        return Unit.INSTANCE;
    }
}
