package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090560eNP extends C1090550eNO {
    public final /* synthetic */ C1090570eNQ j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1090560eNP(final ActionsManager actionsManager, C1090570eNQ c1090570eNQ) {
        new OptionAction(actionsManager) { // from class: X.0eNO
            public final ActionsManager h;
            public final SharePackage i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(actionsManager);
                Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
                this.h = actionsManager;
                this.i = actionsManager.n;
            }

            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                String uid;
                String requestId;
                User author;
                Intrinsics.checkNotNullParameter(v, "v");
                ShareExtService shareExtServiceExtService = ShareProxyService.extService();
                Aweme aweme = this.b;
                Intrinsics.checkNotNull(aweme);
                C1090560eNP c1090560eNP = (C1090560eNP) this;
                DislikeAction dislikeActionLJIIZILJ = shareExtServiceExtService.LJIIZILJ(this.c, c1090560eNP.j.LIZJ, aweme, this.d);
                if (dislikeActionLJIIZILJ != null) {
                    Context applicationContext = this.h.f;
                    if (applicationContext == null) {
                        applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    dislikeActionLJIIZILJ.execute(applicationContext, this.i);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
                eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(this.b));
                Aweme aweme2 = this.b;
                String str = "";
                if (aweme2 == null || (author = aweme2.getAuthor()) == null || (uid = author.getUid()) == null) {
                    uid = "";
                }
                eventMapBuilderNewBuilder.appendParam("rec_uid", uid);
                Aweme aweme3 = this.b;
                if (aweme3 == null || (requestId = aweme3.getRequestId()) == null) {
                    requestId = "";
                }
                eventMapBuilderNewBuilder.appendParam("req_id", requestId);
                eventMapBuilderNewBuilder.appendParam("enter_method", this.d);
                int i = c1090560eNP.j.LIZJ;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2 || i == 3) {
                            str = "close_rec";
                        }
                    } else {
                        str = "dislike_author";
                    }
                } else {
                    str = "dislike_content";
                }
                eventMapBuilderNewBuilder.appendParam("content_type", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_sort_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DislikeFollowAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DislikeFollowAction", "doClick", "(Landroid/view/View;)V", "0");
            }
        };
        this.j = c1090570eNQ;
    }
}
