package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.trigger.FeedDiggTrigger;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowTask;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "社交")
@PopViewOwner(owner = "wanggaofei.joey")
@PopViewDescription(description = "视频点赞后触发「引导编辑资料 Flow」")
/* renamed from: X.10te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19432710te implements InterfaceC19821612aB {
    public static final C19432710te LIZ = new C19432710te();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "FeedGuideFillProfileFlowDiggRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 10100;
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
        return FeedDiggTrigger.LIZ;
    }

    public static C780170UcG LIZ() {
        FeedDiggTrigger feedDiggTrigger = FeedDiggTrigger.LIZ;
        feedDiggTrigger.getClass();
        return (C780170UcG) PopViewManager.LIZLLL(C0LNW.LIZ(feedDiggTrigger));
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new ProfileGuideFillFlowTask(new AbstractC1327430kXS() { // from class: X.0Ud7
            @Override // X.InterfaceC1327330kXI
            public final String getEnterMethod() {
                return "like_guide";
            }

            @Override // X.InterfaceC1327330kXI
            public final String getTag() {
                return "like";
            }

            @Override // X.AbstractC1327430kXS
            public final Aweme LIZLLL() {
                C780170UcG c780170UcGLIZ = C19432710te.LIZ();
                if (c780170UcGLIZ != null) {
                    return c780170UcGLIZ.LIZ;
                }
                return null;
            }

            @Override // X.AbstractC1327430kXS
            public final String LJ() {
                C780170UcG c780170UcGLIZ = C19432710te.LIZ();
                if (c780170UcGLIZ != null) {
                    return c780170UcGLIZ.LIZIZ;
                }
                return null;
            }

            @Override // X.InterfaceC1327330kXI
            public final String getEnterFrom() {
                String str;
                C780170UcG c780170UcGLIZ = C19432710te.LIZ();
                if (c780170UcGLIZ == null || (str = c780170UcGLIZ.LIZIZ) == null) {
                    return "";
                }
                return str;
            }

            @Override // X.AbstractC1327430kXS, X.InterfaceC1327330kXI
            public final boolean canShowBySync(C112J context) {
                C780170UcG c780170UcGLIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                if (!ABManager.getInstance().getBooleanValue(true, "is_feed_guide_fill_profile_flow_digg_dismiss", 31744, true) && (c780170UcGLIZ = C19432710te.LIZ()) != null && c780170UcGLIZ.LIZJ == 1 && super.canShowBySync(context)) {
                    return true;
                }
                return false;
            }
        });
    }
}
