package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterReplaceExp;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.LiveRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.1BB8, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BB8 extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        String aid;
        if (C2204521B9r.LJI(getCardContext()) || C2204521B9r.LJFF(getCardContext())) {
            return;
        }
        if (getCardContext().c.getScene() == C2Scene.HOMEPAGE_SQUARE && !C2RouterReplaceExp.LIZ()) {
            Context context = getPageContext().getContext();
            if (context == null) {
                return;
            }
            Aweme aweme = getAweme();
            Bundle bundle = new Bundle();
            bundle.putString("client_rank", String.valueOf(getCardContext().LJI() + 1));
            Aweme aweme2 = getAweme();
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            bundle.putString("entrance_video_id", aid);
            RouterUtils.LIZ(context, bundle, aweme);
            return;
        }
        LiveRouter.LIZ(getCardContext());
    }
}
