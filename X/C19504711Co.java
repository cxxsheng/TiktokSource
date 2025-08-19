package X;

import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask;
import com.ss.android.ugc.aweme.goldbooster_api.popup.WatchVideoTrigger;

@PopViewBusiness(business = "激励")
@PopViewOwner(owner = "fanlulin")
@PopViewDescription(description = "看视频一段时间后触发")
/* renamed from: X.11Co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19504711Co implements InterfaceC19821612aB {
    public static final C19504711Co LIZ = new C19504711Co();
    public static final ActivityPopupTask LIZIZ = new ActivityPopupTask();
    public static final WatchVideoTrigger LIZJ = WatchVideoTrigger.LIZ;
    public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "ActivityPopupWatchVideoRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 100;
    }

    @Override // X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return LIZLLL;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return LIZIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return LIZJ;
    }
}
