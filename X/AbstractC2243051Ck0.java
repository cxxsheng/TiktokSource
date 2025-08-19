package X;

import android.os.Bundle;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ck0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2243051Ck0 extends AbstractC2243001Cjv {
    @Override // X.InterfaceC2243071Ck2
    public final int LIZ() {
        return 1;
    }

    @Override // X.InterfaceC2243071Ck2
    public final String LIZIZ() {
        return UGCMonitor.EVENT_COMMENT;
    }

    @Override // X.AbstractC2243001Cjv
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // X.InterfaceC2243071Ck2
    public final String getEnterMethod() {
        return "click_comment_notice";
    }

    @Override // X.InterfaceC2243071Ck2
    public final int getSceneType() {
        return 8;
    }

    @Override // X.AbstractC2243001Cjv, X.InterfaceC2243071Ck2
    public final boolean LIZJ(BaseNotice notice, LightInteractiveReplyParams params) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZJ(notice, params);
        if (C2242311Cio.LJIIJ(notice)) {
            params.setFromType(1);
        } else {
            params.setFromType(0);
        }
        params.setComment(C2242311Cio.LIZJ(notice));
        return true;
    }

    @Override // X.AbstractC2243001Cjv, X.InterfaceC2243071Ck2
    public final void LJI(BaseNotice notice, Aweme aweme, Bundle bundle) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C2242981Cjt.LIZJ(notice, aweme, bundle);
        Comment commentLIZJ = C2242311Cio.LIZJ(notice);
        if (commentLIZJ == null) {
            return;
        }
        bundle.putSerializable("comment_data", commentLIZJ);
    }
}
