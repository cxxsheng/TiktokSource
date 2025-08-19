package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Ks6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C535190Ks6 implements Function1 {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;

    public /* synthetic */ C535190Ks6(long j, int i, Intent intent) {
        this.a = intent;
        this.b = j;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Intent intent = this.a;
        long j = this.b;
        int i = this.c;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("activity_id", intent.getStringExtra("dynamic_activity_id"));
        EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        eventMapBuilder.appendParam("shoot_way", editReportModelLIZIZ.getShootWay());
        eventMapBuilder.appendParam("enter_from", editReportModelLIZIZ.getEnterFrom());
        eventMapBuilder.appendParam("poi_id", intent.getStringExtra("poi_id"));
        eventMapBuilder.appendParam("activity_anchor_itemid", intent.getStringExtra("activity_anchor_itemid"));
        eventMapBuilder.appendParam("duration", j);
        eventMapBuilder.appendParam("status", i);
        return null;
    }
}
