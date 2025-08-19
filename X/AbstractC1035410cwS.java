package X;

import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1035410cwS extends AbstractC1035870cxC {
    public C1035830cx8 d;
    public C1036850cym e;

    @Override // X.AbstractC1035870cxC
    public final Aweme T() {
        C1036850cym c1036850cym = this.e;
        if (c1036850cym != null) {
            return c1036850cym.a;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1035410cwS(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        C1036850cym c1036850cym;
        C1035830cx8 c1035830cx8 = null;
        if (qModel instanceof C1036850cym) {
            c1036850cym = (C1036850cym) qModel;
        } else {
            c1036850cym = null;
        }
        this.e = c1036850cym;
        if (c1036850cym != null) {
            c1035830cx8 = c1036850cym.c;
        }
        this.d = c1035830cx8;
        super.onBind(qModel);
    }
}
