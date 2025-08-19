package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ci6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241871Ci6 extends BaseNoticePresenter<C159M> implements QIMust, InterfaceC1364890lVs {
    public final List<QIManagerBindListener> c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public C2241871Ci6() {
        super(C159M.class);
        this.c = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter, com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        NoticeEmojiImageController.LJIIJ.getClass();
        C1066820dl7.LIZ();
    }

    @Override // X.InterfaceC1364890lVs
    public final void T90(C1364880lVr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.c).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        C1365020lW5.LIZ(this, InterfaceC1364890lVs.class, this);
        if (IMProxy.get().getExperimentService().LLIIII()) {
            int iLLFZ = IMProxy.get().getExperimentService().LLFZ();
            View viewViewNullable = getQuery().find(R.id.sc3).viewNullable();
            if (viewViewNullable != null) {
                viewViewNullable.setBackgroundColor(iLLFZ);
            }
        }
        if (!C2241431ChO.LJI(this.b)) {
            C2242281Cil.LIZLLL(C2241731Chs.LJFF(C2241431ChO.LIZ(this.b)), C2241431ChO.LIZJ(this.b).getEnterMethod());
        }
        NoticeEmojiImageController.LJIIJ.getClass();
        AccountProxyService.userService().addUserChangeListener(NoticeEmojiImageController.LJIILIIL);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        if ((qModel instanceof C2241141Cgv) && qUIManager != null) {
            qUIManager.setBindListener(new QIManagerBindListener() { // from class: X.1Ci7
                @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
                public final void onBindInnerFinish() {
                    C20277214Fr.LIZJ("NoticePageRootPresenter#onBindInnerFinish");
                    Iterator<QIManagerBindListener> it = this.LIZ.c.iterator();
                    while (it.hasNext()) {
                        it.next().onBindInnerFinish();
                    }
                }
            });
        }
    }
}
