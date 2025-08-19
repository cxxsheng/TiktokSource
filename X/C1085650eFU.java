package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085650eFU extends OptionAction implements InterfaceC1341470ku6 {
    public final ActionsManager h;

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1085650eFU(ActionsManager mActionsManager) {
        super(mActionsManager);
        Intrinsics.checkNotNullParameter(mActionsManager, "mActionsManager");
        this.h = mActionsManager;
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        Aweme aweme = this.b;
        if (aweme != null) {
            AwemeService.LJIJI().LJIIJ(!aweme.isCollected() ? 1 : 0, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        ShareExtService shareExtServiceExtService;
        C1085570eFM c1085570eFMLJIL;
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme = this.b;
        if (aweme != null && (shareExtServiceExtService = ShareProxyService.extService()) != null && (c1085570eFMLJIL = shareExtServiceExtService.LJIL(aweme, this.c)) != null) {
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1085570eFMLJIL.execute(context, this.h.n);
        }
    }
}
