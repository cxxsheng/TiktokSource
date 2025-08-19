package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0kLV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320020kLV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AbstractC1320090kLc abstractC1320090kLc, AbstractC1320090kLc abstractC1320090kLc2) {
        String strLIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (abstractC1320090kLc != null) {
            strLIZJ = abstractC1320090kLc.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("curLoadNode", strLIZJ);
        eventMapBuilderNewBuilder.appendParam("newLoadNode", abstractC1320090kLc2.LIZJ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fop_request_dispose", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.fop.FopMobHelper", "com.ss.android.ugc.aweme.hotspot.fop.FopMobHelper", "reportRequestDispose", "(Lcom/ss/android/ugc/aweme/hotspot/fop/FopBaseNode;Lcom/ss/android/ugc/aweme/hotspot/fop/FopBaseNode;)V", "0");
    }
}
