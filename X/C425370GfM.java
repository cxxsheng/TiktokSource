package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425370GfM {
    public static final List<InterfaceC425380GfN> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC425380GfN() { // from class: X.0GfK
            /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
            
                if (r0 != null) goto L9;
             */
            @Override // X.InterfaceC425380GfN
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZ(com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName r10, java.lang.Object r11) {
                /*
                    Method dump skipped, instructions count: 302
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C425350GfK.LIZ(com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName, java.lang.Object):java.util.Map");
            }
        });
        arrayList.add(new InterfaceC425380GfN() { // from class: X.0GfL
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
            
                if (r0 != null) goto L6;
             */
            @Override // X.InterfaceC425380GfN
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZ(com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName r3, java.lang.Object r4) {
                /*
                    r2 = this;
                    java.lang.String r0 = "coreEventName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    boolean r0 = r4 instanceof com.ss.android.ugc.aweme.shortvideo.ShortVideoContext
                    r1 = 0
                    if (r0 == 0) goto L23
                    com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r4 = (com.ss.android.ugc.aweme.shortvideo.ShortVideoContext) r4
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r4.getEditReportModel()
                    com.ss.ugc.aweme.creative.CreativeRecommendMobModel r0 = r0.getCreativeRecommendmobModel()
                L14:
                    if (r0 == 0) goto L72
                L16:
                    java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                    r1.<init>()
                    java.util.Map r0 = X.C2318591FiY.LIZLLL(r0)
                    r1.putAll(r0)
                    return r1
                L23:
                    boolean r0 = r4 instanceof com.ss.android.ugc.aweme.shortvideo.infini.CreationData
                    if (r0 == 0) goto L32
                    com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r4 = (com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext) r4
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r4.getEditReportModel()
                    com.ss.ugc.aweme.creative.CreativeRecommendMobModel r0 = r0.getCreativeRecommendmobModel()
                    goto L14
                L32:
                    boolean r0 = r4 instanceof com.ss.android.ugc.aweme.draft.model.AwemeDraft
                    if (r0 == 0) goto L49
                    com.ss.android.ugc.aweme.draft.model.AwemeDraft r4 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r4
                    com.ss.ugc.aweme.AwemeDraftModel r0 = r4.LJJIJ()
                    if (r0 == 0) goto L72
                    com.ss.ugc.aweme.creative.ReportModel r0 = r0.getReport()
                    if (r0 == 0) goto L72
                    com.ss.ugc.aweme.creative.CreativeRecommendMobModel r0 = r0.getCreativeRecommendmobModel()
                    goto L14
                L49:
                    boolean r0 = r4 instanceof X.InterfaceC744940T3x
                    if (r0 == 0) goto L6a
                    X.0T3x r4 = (X.InterfaceC744940T3x) r4
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r4.rl()
                    if (r0 == 0) goto L61
                    com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
                    if (r0 == 0) goto L61
                    com.ss.ugc.aweme.creative.CreativeRecommendMobModel r0 = r0.getCurRecommendMobModel()
                    if (r0 != 0) goto L16
                L61:
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r4.getEditReportModel()
                    com.ss.ugc.aweme.creative.CreativeRecommendMobModel r0 = r0.getCreativeRecommendmobModel()
                    goto L14
                L6a:
                    boolean r0 = r4 instanceof com.ss.ugc.aweme.creative.CreativeRecommendMobModel
                    if (r0 == 0) goto L72
                    r0 = r4
                    com.ss.ugc.aweme.creative.CreativeRecommendMobModel r0 = (com.ss.ugc.aweme.creative.CreativeRecommendMobModel) r0
                    goto L14
                L72:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C425360GfL.LIZ(com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName, java.lang.Object):java.util.Map");
            }
        });
        LIZ = arrayList;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, CreativeBizCoreMobEventName bizCoreMobEventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(bizCoreMobEventName, "bizCoreMobEventName");
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            Map<String, String> mapLIZ = ((InterfaceC425380GfN) it.next()).LIZ(bizCoreMobEventName, obj);
            if (mapLIZ != null) {
                eventMapBuilder.appendParam(mapLIZ);
            }
        }
    }
}
