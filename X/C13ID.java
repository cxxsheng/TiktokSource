package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ID, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ID {
    public static final String LIZ(TabLandGuideTriggerEventType tabLandGuideTriggerEventType) {
        Intrinsics.checkNotNullParameter(tabLandGuideTriggerEventType, "<this>");
        switch (C13IE.LIZ[tabLandGuideTriggerEventType.ordinal()]) {
            case 1:
                return "none";
            case 2:
                return "play";
            case 3:
                return "digg";
            case 4:
                return UGCMonitor.EVENT_COMMENT;
            case 5:
                return "favorite";
            case 6:
                return "share";
            case 7:
                return "click_poi";
            case 8:
                return "shopping_inner";
            case 9:
                return "life_client_ai";
            default:
                return "";
        }
    }
}
