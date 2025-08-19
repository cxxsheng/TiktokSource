package X;

import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.power.ui.ThemeGuideForPowerTrigger;

@PopViewBusiness(business = "品质优化")
@PopViewOwner(owner = "gaoyuan.mmm")
@PopViewDescription(description = "低电量或发热时引导切换深色模式弹窗")
/* renamed from: X.11DE, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11DE implements InterfaceC19821612aB {
    public static final C11DE LIZ = new C11DE();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "ThemeGuideForPowerRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 1;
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
        return ThemeGuideForPowerTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C0X56();
    }
}
