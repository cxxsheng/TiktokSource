package X;

import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.profile.ProfilePopViewTrigger;

@PopViewOwner(owner = "gouyang")
@PopViewDescription(description = "个人页投稿widget引导弹窗")
/* renamed from: X.11BW, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BW implements InterfaceC19821612aB {
    public static final C11BW LIZ = new C11BW();
    public static final C1117330f4a LIZIZ = new C1117330f4a();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "ProfilePublishGuideWidgetRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 680;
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
    public final AbstractC856610XcG getTask() {
        return LIZIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return ProfilePopViewTrigger.LIZ;
    }
}
