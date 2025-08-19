package Y;

import X.C1031240cpj;
import X.C1042640d87;
import X.C1052020dNF;
import X.C21588319Ty;
import X.C21629419e5;
import X.InterfaceC2238708j8;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.CommentDeleteData;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.ml_video_creation_impl.scheduledpublish.ScheduledPublishBottomView;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACListenerS550S0100000_24 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS550S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$5(ACListenerS550S0100000_24 aCListenerS550S0100000_24, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS550S0100000_24.l0).invoke();
    }

    public static final void onClick$0(ACListenerS550S0100000_24 aCListenerS550S0100000_24, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C1031240cpj.LIZ((CommentDeleteData) aCListenerS550S0100000_24.l0, "click_iknow");
    }

    public static final void onClick$2(ACListenerS550S0100000_24 aCListenerS550S0100000_24, DialogInterface dialogInterface, int i) {
        MobClick mobClick = new MobClick();
        mobClick.setEventName("private_permission");
        mobClick.setLabelName("cancel");
        mobClick.setValue(((Aweme) aCListenerS550S0100000_24.l0).getAid());
        MobClickHelper.onEvent(mobClick);
    }

    public static final void onClick$3(ACListenerS550S0100000_24 aCListenerS550S0100000_24, DialogInterface dialogInterface, int i) {
        C1042640d87 c1042640d87 = new C1042640d87();
        c1042640d87.LJ = "cancel";
        c1042640d87.LJI();
        ((Function2) aCListenerS550S0100000_24.l0).invoke(Boolean.FALSE, Boolean.TRUE);
    }

    public static final void onClick$4(ACListenerS550S0100000_24 aCListenerS550S0100000_24, DialogInterface dialogInterface, int i) {
        C1042640d87 c1042640d87 = new C1042640d87();
        c1042640d87.LJ = "cancel";
        c1042640d87.LJI();
        ((Function2) aCListenerS550S0100000_24.l0).invoke(Boolean.FALSE, Boolean.TRUE);
    }

    public static final void onClick$1(ACListenerS550S0100000_24 aCListenerS550S0100000_24, DialogInterface dialogInterface, int i) {
        String str;
        String strLIZ;
        Activity activity;
        if (i == 0) {
            CommentRoot<?> commentRootLJIIJJI = ((NormalCommentEditManager) aCListenerS550S0100000_24.l0).LIZ.LJIIJJI();
            Context context = null;
            if (commentRootLJIIJJI != null) {
                str = commentRootLJIIJJI.LIZ;
            } else {
                str = null;
            }
            CommentRoot<?> commentRootLJIIJJI2 = ((NormalCommentEditManager) aCListenerS550S0100000_24.l0).LIZ.LJIIJJI();
            if (commentRootLJIIJJI2 != null) {
                strLIZ = C1052020dNF.LIZ(commentRootLJIIJJI2);
            } else {
                strLIZ = null;
            }
            FadeImageView fadeImageView = ((NormalCommentEditManager) aCListenerS550S0100000_24.l0).LJII;
            if (fadeImageView != null) {
                context = fadeImageView.getContext();
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                NormalCommentEditManager normalCommentEditManager = (NormalCommentEditManager) aCListenerS550S0100000_24.l0;
                CommentDependService.Companion.getClass();
                CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).report(activity, C1052020dNF.LIZIZ(normalCommentEditManager.LIZ.LJIIJJI()), str, strLIZ);
                DmtToast.makeNeutralToast(activity, "举报了").show();
            }
        }
    }

    public static final void onClick$6(ACListenerS550S0100000_24 aCListenerS550S0100000_24, DialogInterface dialogInterface, int i) {
        String aid;
        Aweme aweme = ((ScheduledPublishBottomView) aCListenerS550S0100000_24.l0).a;
        if (aweme == null) {
            return;
        }
        C21588319Ty.LIZIZ.LIZLLL(aweme);
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8NL = ((ScheduledPublishBottomView) aCListenerS550S0100000_24.l0).i.nL();
        if (interfaceC2238708j8NL != null) {
            Aweme aweme2 = ((ScheduledPublishBottomView) aCListenerS550S0100000_24.l0).a;
            Intrinsics.checkNotNullExpressionValue(aweme2, "access$getAweme(...)");
            interfaceC2238708j8NL.onInternalEvent(new C21629419e5(2, new DeleteItemParam(aweme2, null)));
        }
        dialogInterface.dismiss();
        Aweme aweme3 = ((ScheduledPublishBottomView) aCListenerS550S0100000_24.l0).a;
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_cancel_scheduled_publish_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.DetailFeedStatistics", "com.ss.android.ugc.aweme.DetailFeedStatistics", "mobConfirmCancelScheduledPublishClick", "(Ljava/lang/String;)V", "0");
    }
}
