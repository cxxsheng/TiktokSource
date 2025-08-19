package X;

import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;

@PopViewBusiness(business = "工具线")
@PopViewOwner(owner = "daiyiming.unique")
@PopViewDescription(description = "长按加号开启相册引导")
/* renamed from: X.118d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194932118d implements InterfaceC19821612aB {
    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "OpenAlbumGuideRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 1040;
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
        return new C1341900kun();
    }
}
