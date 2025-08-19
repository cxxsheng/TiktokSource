package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2204171B8i {
    public volatile Aweme _aweme;
    public C2CardContext _cardContext;
    public C2Section section;

    public void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public void onCardClick() {
    }

    public void onCardDisplay(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public boolean onCardLongClick() {
        return false;
    }

    public void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public void onViewAttached() {
    }

    public void onViewDetached() {
    }

    public void onViewRecycled() {
    }

    public final Aweme getAweme() {
        return this._aweme;
    }

    public final Aweme get_aweme$c2feed_page_common_release() {
        return this._aweme;
    }

    public final CardConfig getCardConfig() {
        return getCardContext().LJ();
    }

    public final C2CardContext getCardContext() {
        C2Section c2Section = this.section;
        if (c2Section == null) {
            Intrinsics.throwUninitializedPropertyAccessException("section");
            c2Section = null;
        }
        return c2Section.LJIJ();
    }

    public final C0ME3 getPageContext() {
        C2Section c2Section = this.section;
        if (c2Section == null) {
            Intrinsics.throwUninitializedPropertyAccessException("section");
            c2Section = null;
        }
        return c2Section.LJIL();
    }

    public final View getRootView() {
        C2Section c2Section = this.section;
        if (c2Section == null) {
            Intrinsics.throwUninitializedPropertyAccessException("section");
            c2Section = null;
        }
        return c2Section.a;
    }

    public final C2CardContext get_cardContext$c2feed_page_common_release() {
        C2CardContext c2CardContext = this._cardContext;
        if (c2CardContext != null) {
            return c2CardContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_cardContext");
        return null;
    }

    public final void set_aweme$c2feed_page_common_release(Aweme aweme) {
        this._aweme = aweme;
    }

    public final void onAttach$c2feed_page_common_release(C2Section section) {
        Intrinsics.checkNotNullParameter(section, "section");
        this.section = section;
    }

    public final void set_cardContext$c2feed_page_common_release(C2CardContext c2CardContext) {
        Intrinsics.checkNotNullParameter(c2CardContext, "<set-?>");
        this._cardContext = c2CardContext;
    }

    public final <T extends View> T findViewById(int i) {
        C2Section c2Section = this.section;
        if (c2Section == null) {
            Intrinsics.throwUninitializedPropertyAccessException("section");
            c2Section = null;
        }
        T t2 = (T) c2Section.e.get(i);
        if (t2 == null) {
            View view = c2Section.a;
            if (view != null) {
                t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
                if (t2 != null) {
                    c2Section.e.put(i, t2);
                }
            } else {
                t2 = null;
            }
        }
        if (t2 instanceof View) {
            return t2;
        }
        return null;
    }
}
