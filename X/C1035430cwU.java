package X;

import Y.ACListenerS61S0100000_24;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedTopDeleteUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035430cwU extends AbstractC1035410cwS {
    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedTopDeleteUIModule.class;
    }

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        C1035830cx8 c1035830cx8 = this.d;
        if (c1035830cx8 != null) {
            return c1035830cx8.LJIILIIL;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1035430cwU(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        getQuery().find(R.id.ebx).clickListener(new ACListenerS61S0100000_24(this, 72));
    }

    public final void e0(String str) {
        String str2;
        String groupId;
        String authorUid;
        String authorUid2;
        C1035830cx8 c1035830cx8 = this.d;
        String str3 = "";
        if (c1035830cx8 == null || (str2 = c1035830cx8.LJFF) == null) {
            str2 = "";
        }
        Aweme awemeT = T();
        if (awemeT == null || (groupId = awemeT.getGroupId()) == null) {
            groupId = "";
        }
        Aweme awemeT2 = T();
        if (awemeT2 != null && (authorUid2 = awemeT2.getAuthorUid()) != null) {
            str3 = authorUid2;
        }
        Aweme awemeT3 = T();
        if (awemeT3 != null) {
            authorUid = awemeT3.getAuthorUid();
        } else {
            authorUid = null;
        }
        C1061260dc9.LIZIZ(new C1061280dcB(str2, groupId, str3, C10W6.LJJ(authorUid), str));
    }
}
