package X;

import Y.AObjectS177S0100000_40;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20295414Mr extends C14MT {
    public C1AFW<Aweme, ?, ?> g;

    public abstract void LLJZ(C1AFW<Aweme, ?, ?> c1afw);

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public void LLJJL() {
        C20295714Mu c20295714Mu = (C20295714Mu) LLJLLL(C20295714Mu.class);
        Fragment owner = getFragment();
        AObjectS177S0100000_40 aObjectS177S0100000_40 = new AObjectS177S0100000_40(this, 22);
        c20295714Mu.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        c20295714Mu.b.observe(owner, aObjectS177S0100000_40);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20295414Mr(PageContext pageContext) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
    }
}
