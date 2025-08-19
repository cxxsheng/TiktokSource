package X;

import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.comment.trigger.CommentListHiddenTrigger;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowTask;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "社交")
@PopViewOwner(owner = "wanggaofei.joey")
@PopViewDescription(description = "视频评论后触发「引导编辑资料 Flow」")
/* renamed from: X.10td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19432610td implements InterfaceC19821612aB {
    public static final C19432610td LIZ = new C19432610td();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "FeedGuideFillProfileFlowCommentRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 10000;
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
        return CommentListHiddenTrigger.LIZ;
    }

    public static C780360UcZ LIZ() {
        CommentListHiddenTrigger commentListHiddenTrigger = CommentListHiddenTrigger.LIZ;
        commentListHiddenTrigger.getClass();
        return (C780360UcZ) PopViewManager.LIZLLL(C0LNW.LIZ(commentListHiddenTrigger));
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new ProfileGuideFillFlowTask(new AbstractC1327430kXS() { // from class: X.0Ud8
            @Override // X.InterfaceC1327330kXI
            public final String getEnterMethod() {
                return "comment_guide";
            }

            @Override // X.InterfaceC1327330kXI
            public final String getTag() {
                return UGCMonitor.EVENT_COMMENT;
            }

            @Override // X.AbstractC1327430kXS
            public final Aweme LIZLLL() {
                C780360UcZ c780360UcZLIZ = C19432610td.LIZ();
                if (c780360UcZLIZ != null) {
                    return c780360UcZLIZ.LIZ;
                }
                return null;
            }

            @Override // X.AbstractC1327430kXS
            public final String LJ() {
                C780360UcZ c780360UcZLIZ = C19432610td.LIZ();
                if (c780360UcZLIZ != null) {
                    return c780360UcZLIZ.LIZJ;
                }
                return null;
            }

            @Override // X.InterfaceC1327330kXI
            public final String getEnterFrom() {
                String str;
                C780360UcZ c780360UcZLIZ = C19432610td.LIZ();
                if (c780360UcZLIZ == null || (str = c780360UcZLIZ.LIZJ) == null) {
                    return "";
                }
                return str;
            }

            @Override // X.AbstractC1327430kXS, X.InterfaceC1327330kXI
            public final boolean canShowBySync(C112J context) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(context, "context");
                C780360UcZ c780360UcZLIZ = C19432610td.LIZ();
                if (c780360UcZLIZ != null) {
                    boolValueOf = Boolean.valueOf(c780360UcZLIZ.LIZIZ);
                } else {
                    boolValueOf = null;
                }
                if (C0G0D.LIZLLL(boolValueOf) && super.canShowBySync(context)) {
                    return true;
                }
                return false;
            }
        });
    }
}
