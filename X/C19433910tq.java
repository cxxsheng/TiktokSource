package X;

import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.profile.ProfilePopViewTrigger;
import com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask;

@PopViewBusiness(business = "个人页")
@PopViewOwner(owner = "dqan")
@PopViewDescription(description = "抖音-轻颜邀请函")
/* renamed from: X.10tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19433910tq implements InterfaceC19821612aB {
    public static final C19433910tq LIZ = new C19433910tq();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "ProfileUlikeInvitationRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 3700;
    }

    @Override // X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return ProfilePopViewTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new ProfileUlikeInvitationTask();
    }
}
