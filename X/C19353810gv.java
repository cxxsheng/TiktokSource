package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.10gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19353810gv {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public Aweme LJFF;

    public final void onShowEvent() {
        if (this.LJ) {
            return;
        }
        this.LJ = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_type", this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("module_id", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("cell_name", "show_fixed_buttom_appointment_button");
        eventMapBuilderNewBuilder.appendParam("ad_info", C10T0.LIZ(this.LJFF));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_homepage_cell", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.EnterpriseAppointmentServiceButtonHelper", "com.ss.android.ugc.aweme.profile.util.EnterpriseAppointmentServiceButtonHelper", "onShowEvent", "()V", "0");
    }
}
