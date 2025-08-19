package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RME, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RME {
    public static final void LIZ(CreationData creationData, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        eventMapBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJZ(creationData));
    }

    public static final EventMapBuilder LIZIZ(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        C0T70.LIZ(1, eventMapBuilder, "is_restore_crash", model.isFromCrash());
        eventMapBuilder.appendParamIfNotNull("restore_crash_source", model.getEditReportModel().getRestoreCrashSource());
        eventMapBuilder.appendParam("shoot_enter_from", model.getEditReportModel().getShootEnterFrom());
        return eventMapBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r8, com.ss.android.ugc.aweme.app.event.EventMapBuilder r9) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r2 = r8.getRecommendStickerID()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L15
            return r9
        L15:
            java.lang.String r3 = r8.getStickers()
            r8 = 0
            if (r3 == 0) goto L89
            int r0 = r3.length()
            r5 = 0
            if (r0 == 0) goto L89
            java.lang.String r0 = ","
            java.lang.String[] r4 = new java.lang.String[]{r0}
            r7 = 6
            r6 = r5
            java.util.List r3 = kotlin.text.StringsKt.split$default(r3, r4, r5, r6, r7, r8)
            if (r3 == 0) goto L89
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L84
            int r0 = r3.size()
            java.util.ListIterator r1 = r3.listIterator(r0)
        L3f:
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L84
            java.lang.Object r0 = r1.previous()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L3f
            int r0 = r0.length()
            if (r0 == 0) goto L3f
            int r0 = r1.nextIndex()
            int r0 = r0 + 1
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r3, r0)
        L5d:
            if (r1 == 0) goto L89
            java.util.ArrayList r8 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r8.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L6e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r0 = r1.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r8.add(r0)
            goto L6e
        L84:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L5d
        L89:
            java.lang.String r0 = "is_pop_up_recommend_prop"
            r9.appendParam(r0, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RME.LIZJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, com.ss.android.ugc.aweme.app.event.EventMapBuilder):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }
}
