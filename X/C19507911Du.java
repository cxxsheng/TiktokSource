package X;

import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.homepage.bubble.popview.HomePageTabBubblePopViewTask;
import com.ss.android.ugc.aweme.homepage.bubble.popview.HomePageTabTrigger;

@PopViewBusiness(business = "首页-主架构")
@PopViewOwner(owner = "tucheng@bytedance.com")
@PopViewDescription(description = "首页一级Tab气泡弹窗")
/* renamed from: X.11Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19507911Du implements InterfaceC19821612aB {
    public static C11EK LIZ = Avoid.INSTANCE;

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "HomePageTabBubble";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 100;
    }

    @Override // X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return HomePageTabTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new HomePageTabBubblePopViewTask();
    }
}
