package Y;

import X.AbstractC21647719h2;
import X.C2209211BRs;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.questionnaire.C2RecQuestionnaire;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTabStripScrollView;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AObserverS214S0300000_46 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS214S0300000_46 aObserverS214S0300000_46, Object awemeId) {
        C2ItemViewHolder c2ItemViewHolder;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (Intrinsics.areEqual(((Aweme) aObserverS214S0300000_46.l0).getAid(), awemeId) && ((Aweme) aObserverS214S0300000_46.l0).questionnaire != null && (c2ItemViewHolder = (C2ItemViewHolder) aObserverS214S0300000_46.l1) != null && (viewGroup = (ViewGroup) c2ItemViewHolder.getView(R.id.cv9)) != null) {
            C2RecBaseCard c2RecBaseCard = (C2RecBaseCard) aObserverS214S0300000_46.l2;
            Aweme aweme = (Aweme) aObserverS214S0300000_46.l0;
            c2RecBaseCard.q = new C2RecQuestionnaire(viewGroup, c2RecBaseCard.l);
            C2RecQuestionnaire c2RecQuestionnaire = c2RecBaseCard.q;
            if (c2RecQuestionnaire != null) {
                c2RecQuestionnaire.LIZ(aweme);
            }
        }
    }

    public static final void onChanged$1(AObserverS214S0300000_46 aObserverS214S0300000_46, Object obj) {
        ((Number) obj).intValue();
        if (!Intrinsics.areEqual(((MainTabStripScrollView) aObserverS214S0300000_46.l0).f10403m, "HOME") && Intrinsics.areEqual(((AbstractC21647719h2) aObserverS214S0300000_46.l1).getCurrentPagerName(), "page_feed") && Intrinsics.areEqual(C2209211BRs.LIZ((FragmentActivity) aObserverS214S0300000_46.l2).d.LIZJ("page_feed"), "HOME")) {
            final MainTabStripScrollView mainTabStripScrollView = (MainTabStripScrollView) aObserverS214S0300000_46.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BWi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MainTabStripScrollView mainTabStripScrollView2 = mainTabStripScrollView;
                    mainTabStripScrollView2.LJIIL(mainTabStripScrollView2.e, false);
                }
            });
        }
        MainTabStripScrollView mainTabStripScrollView2 = (MainTabStripScrollView) aObserverS214S0300000_46.l0;
        AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) aObserverS214S0300000_46.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aObserverS214S0300000_46.l2;
        mainTabStripScrollView2.getClass();
        mainTabStripScrollView2.f10403m = MainTabStripScrollView.LJFF(fragmentActivity, abstractC21647719h2);
    }

    public static final void onChanged$2(AObserverS214S0300000_46 aObserverS214S0300000_46, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(((MainTabStripScrollView) aObserverS214S0300000_46.l0).f10403m, "HOME") && Intrinsics.areEqual("HOME", ((AbstractC21647719h2) aObserverS214S0300000_46.l1).j)) {
            final MainTabStripScrollView mainTabStripScrollView = (MainTabStripScrollView) aObserverS214S0300000_46.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BWj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MainTabStripScrollView mainTabStripScrollView2 = mainTabStripScrollView;
                    mainTabStripScrollView2.LJIIL(mainTabStripScrollView2.e, false);
                }
            });
        }
        MainTabStripScrollView mainTabStripScrollView2 = (MainTabStripScrollView) aObserverS214S0300000_46.l0;
        AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) aObserverS214S0300000_46.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aObserverS214S0300000_46.l2;
        mainTabStripScrollView2.getClass();
        mainTabStripScrollView2.f10403m = MainTabStripScrollView.LJFF(fragmentActivity, abstractC21647719h2);
    }

    public AObserverS214S0300000_46(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
