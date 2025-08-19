package com.bytedance.android.live.room.report;

import X.C1134904Pg;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class LiveReportManager$d$1 extends FunctionReferenceImpl implements Function1<C1134904Pg, Unit> {
    public LiveReportManager$d$1(Object obj) {
        super(1, obj, LiveReportManager.class, "onReportConfigurationChanged", "onReportConfigurationChanged(Lcom/bytedance/android/live/room/api/userinfo/event/ReportConfigurationChangedEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1134904Pg c1134904Pg) {
        invoke2(c1134904Pg);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(X.C1134904Pg r8) {
        /*
            r7 = this;
            java.lang.Object r4 = r7.receiver
            com.bytedance.android.live.room.report.LiveReportManager r4 = (com.bytedance.android.live.room.report.LiveReportManager) r4
            r4.getClass()
            if (r8 == 0) goto L51
            long r5 = r8.LIZ
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 == 0) goto L51
            kotlin.Pair<java.lang.Long, java.lang.String> r0 = r4.LIZ
            if (r0 == 0) goto L51
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r5 = r0.longValue()
            long r1 = r8.LIZ
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L9e
            r0 = 1
        L26:
            r3 = 0
            if (r0 == 0) goto L54
            kotlin.Pair<java.lang.Long, java.lang.String> r0 = r4.LIZ
            if (r0 == 0) goto L52
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
        L33:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L54
            com.bytedance.android.live.room.report.ReportTracer$EventName r0 = com.bytedance.android.live.room.report.ReportTracer.EventName.on_report_configuration_changed
            com.bytedance.android.live.room.report.ReportTracer.LIZIZ(r0)
            kotlin.Pair<java.lang.Long, java.lang.String> r0 = r4.LIZ
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L4c
        L4a:
            java.lang.String r0 = ""
        L4c:
            com.bytedance.android.live.room.report.LiveReportManager.LJFF(r0)
        L4f:
            r4.LIZ = r3
        L51:
            return
        L52:
            r0 = r3
            goto L33
        L54:
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "event.roomId isn't equal to saved roomId, or url is null; event: "
            r6.append(r0)
            r6.append(r8)
            java.lang.String r0 = ", reportAnchorPair: "
            r6.append(r0)
            kotlin.Pair<java.lang.Long, java.lang.String> r5 = r4.LIZ
            if (r5 == 0) goto L9c
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "roomId: "
            r2.append(r0)
            java.lang.Object r0 = r5.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            r2.append(r0)
            java.lang.String r0 = ", url: "
            r2.append(r0)
            java.lang.Object r0 = r5.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L91:
            r6.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            X.C1956307eg.LIZ(r0)
            goto L4f
        L9c:
            r0 = r3
            goto L91
        L9e:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.report.LiveReportManager$d$1.invoke2(X.04Pg):void");
    }
}
