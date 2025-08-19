package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745450T5w {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(BaseShortVideoContext model) {
        Integer numValueOf;
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            numValueOf = Integer.valueOf(curUser.getPublishLandingTab());
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("landingTab: --> ");
        sb.append(numValueOf);
        C03I7.LIZ(StringBuilderCache.release(sb));
        if (numValueOf != null && (numValueOf.intValue() == 3 || numValueOf.intValue() == 1)) {
            z = true;
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("landingTab: --> ");
            sb2.append(numValueOf);
            sb2.append(" do not support");
            C03I7.LIZ(StringBuilderCache.release(sb2));
            z = false;
        }
        if (!z || (model instanceof CreationData) || !(model instanceof VideoPublishEditModel)) {
            return;
        }
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) model;
        if (videoPublishEditModel.isPrivate() != 1 && videoPublishEditModel.commentVideoModel == null && videoPublishEditModel.getPublishModel().isFromShortCutPublish()) {
        }
    }

    public static void LIZ(PublishModel publishModel, String publishId, PublishTask publishTask) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(publishTask, "publishTask");
        LIZIZ(publishModel.getEditModel());
    }
}
