package X;

import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.service.RelationService;

@PopViewBusiness(business = "社交")
@PopViewOwner(owner = "neil.zheng")
@PopViewDescription(description = "冷启推人弹窗")
/* renamed from: X.10t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19428910t2 implements InterfaceC19821612aB {
    public static final C19428910t2 LIZ = new C19428910t2();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "RecommendUserDialogRegistryForColdBoot";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 1300;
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
        return EnterHomeTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        RelationService relationService = RelationService.INSTANCE;
        EnterHomeTrigger enterHomeTrigger = EnterHomeTrigger.LIZ;
        enterHomeTrigger.getClass();
        return relationService.getRecommendUserDialogPopViewTask(C0LNW.LIZ(enterHomeTrigger));
    }
}
