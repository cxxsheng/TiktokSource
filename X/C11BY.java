package X;

import com.bytedance.android.ug.expore.widget.popview.BackRecordPopViewTrigger;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

@PopViewOwner(owner = "gouyang")
@PopViewDescription(description = "发布页面返回widget引导弹窗")
/* renamed from: X.11BY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BY implements InterfaceC19821612aB {
    public static final C11BY LIZ = new C11BY();
    public static final C1117350f4c LIZIZ = new C1117350f4c();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "BackRecordPublishGuideWidgetRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return LivePhotoEditExperiments.DEFAULT;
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
        return BackRecordPopViewTrigger.LIZ;
    }
}
