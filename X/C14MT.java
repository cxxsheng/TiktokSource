package X;

import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14MT, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C14MT extends BaseFragmentPresenter {
    public final PageContext c;
    public final FeedScene d;
    public final boolean e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14MT(PageContext pageContext) {
        super(pageContext.LIZIZ);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.c = pageContext;
        FeedScene feedScene = pageContext.LIZ;
        this.d = feedScene;
        this.e = pageContext.LIZJ;
        this.f = feedScene.LIZIZ;
    }
}
