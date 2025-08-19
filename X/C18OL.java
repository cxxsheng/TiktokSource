package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.18OL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18OL {
    public static final /* synthetic */ int LIZJ = 0;
    public boolean LIZ;
    public boolean LIZIZ = true;

    public final void LIZ(boolean z) {
        boolean z2;
        if (!this.LIZIZ) {
            return;
        }
        int i = 0;
        this.LIZIZ = false;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (AccountProxyService.userService().getCurUser().getAwemeCount() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("has_output", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_shoot_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.adapter.ProfileShootEvent", "com.ss.android.ugc.aweme.profile.adapter.ProfileShootEvent", "reportShootShow", "(Z)V", "0");
    }
}
