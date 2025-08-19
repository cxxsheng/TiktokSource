package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedBottomImageEditUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035390cwQ extends AbstractC1035410cwS {
    public View f;
    public String g;
    public String h;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return false;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedBottomImageEditUIModule.class;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1035390cwQ(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        View viewFindViewByIdFromParent = getQuery().findViewByIdFromParent(R.id.uh2);
        this.f = viewFindViewByIdFromParent;
        if (viewFindViewByIdFromParent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewByIdFromParent, new ACListenerS61S0100000_24(this, 71));
        }
    }
}
