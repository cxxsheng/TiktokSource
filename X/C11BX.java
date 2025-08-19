package X;

import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;

@PopViewOwner(owner = "gouyang")
@PopViewDescription(description = "发布后投稿widget引导弹窗")
/* renamed from: X.11BX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BX implements InterfaceC19821612aB {
    public static final C11BX LIZ = new C11BX();
    public static final C1117380f4f LIZIZ = new C1117380f4f();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "AfterPublishGuideWidgetRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 150;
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
        return PublishSuccessPopViewTrigger.LIZ;
    }
}
