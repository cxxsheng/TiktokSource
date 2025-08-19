package X;

import com.ss.android.ugc.aweme.search.mob.RdSearchDynamicTabMonitorMobEvent;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0gSV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170600gSV {
    public static void LIZ(int i, Long l) {
        if (C147600ad.LIZ) {
            RdSearchDynamicTabMonitorMobEvent rdSearchDynamicTabMonitorMobEvent = new RdSearchDynamicTabMonitorMobEvent();
            rdSearchDynamicTabMonitorMobEvent.LJJI(PushMessageHelper.ERROR_TYPE, String.valueOf(i));
            if (l != null) {
                rdSearchDynamicTabMonitorMobEvent.LJJI("display_cost", String.valueOf(l.longValue()));
            }
            rdSearchDynamicTabMonitorMobEvent.post();
        }
    }
}
