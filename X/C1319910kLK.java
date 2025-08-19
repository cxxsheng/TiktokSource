package X;

import Y.AObjectS144S0100000_4;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment;
import com.ss.android.ugc.aweme.hotspot.anim.ViewPagerEffectTransformer;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0kLK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319910kLK extends AbstractC1319510kKg {
    public Aweme a;
    public int b = -1;
    public RunnableC1319530kKi c;
    public VerticalViewPager d;
    public C1319820kLB e;

    public final VerticalViewPager V() {
        VerticalViewPager verticalViewPager = this.d;
        if (verticalViewPager != null) {
            return verticalViewPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBus.getDefault().unregister(this);
    }

    @Override // X.AbstractC1319510kKg
    public final void U(final C1319820kLB hotSpotDetailPageContext) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        EventBus.getDefault().register(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        VerticalViewPager verticalViewPager = (VerticalViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(verticalViewPager, "<set-?>");
        this.d = verticalViewPager;
        VerticalViewPager verticalViewPagerV = V();
        final HotSpotMainViewModel hotSpotMainViewModel = hotSpotDetailPageContext.f;
        ViewPagerEffectTransformer viewPagerEffectTransformer = new ViewPagerEffectTransformer(V(), hotSpotDetailPageContext.f);
        VerticalViewPager verticalViewPagerV2 = V();
        verticalViewPagerV2.getClass();
        boolean z = false;
        if (verticalViewPagerV2.v2 == null) {
            z = true;
        }
        verticalViewPagerV2.v2 = viewPagerEffectTransformer;
        verticalViewPagerV2.setChildrenDrawingOrderEnabledCompat(true);
        verticalViewPagerV2.P2 = 1;
        if (z) {
            verticalViewPagerV2.LJJIIZI();
        }
        verticalViewPagerV.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0kLF
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C1320180kLl c1320180kLlLIZIZ = C1320190kLm.LIZIZ(this.getQContext().context());
                String str = HotSpotUtils.LIZ;
                List<Aweme> listLLLJL = hotSpotDetailPageContext.e.LLLJL();
                Intrinsics.checkNotNull(listLLLJL);
                c1320180kLlLIZIZ.d = HotSpotUtils.LIZJ(hotSpotDetailPageContext.j.getCurrentAweme(), listLLLJL);
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                hotSpotDetailPageContext.i.b.setValue(Integer.valueOf(i));
                if (i != 0) {
                    if (i == 1) {
                        this.a = hotSpotDetailPageContext.e.getCurrentAweme();
                        this.b = hotSpotDetailPageContext.e.getCurrentIndex();
                        HotSpotMainViewModel hotSpotMainViewModel2 = hotSpotDetailPageContext.f;
                        hotSpotMainViewModel2.r = null;
                        hotSpotMainViewModel2.p = false;
                        hotSpotMainViewModel2.a = true;
                        return;
                    }
                    return;
                }
                RunnableC1319530kKi runnableC1319530kKi = this.c;
                if (runnableC1319530kKi == null) {
                    return;
                }
                runnableC1319530kKi.run();
                this.c = null;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageScrolled(int r14, float r15, int r16) {
                /*
                    Method dump skipped, instructions count: 240
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1319860kLF.onPageScrolled(int, float, int):void");
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        FragmentActivity fragmentActivity = hotSpotDetailPageContext.b;
        C2002107m4.bl1(fragmentActivity).observe(hotSpotDetailPageContext.a, new AObjectS144S0100000_4(new InterfaceC2137908Ja() { // from class: com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailAwemeChangePresenter$initAweme$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:136:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
            @Override // X.InterfaceC2137908Ja
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void Uj(com.ss.android.ugc.aweme.feed.model.Aweme r19) {
                /*
                    Method dump skipped, instructions count: 501
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailAwemeChangePresenter$initAweme$1.Uj(com.ss.android.ugc.aweme.feed.model.Aweme):void");
            }
        }, 277), true);
        this.e = hotSpotDetailPageContext;
    }

    @Subscribe
    public final void onDislikeAwemeEvent(DeleteAwemeEvent event) {
        C1319820kLB c1319820kLB;
        HotSpotDetailPageFragment hotSpotDetailPageFragment;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(event.LIZIZ, "trending_page")) {
            if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn() && TextUtils.equals(event.LIZIZ, "general_search") && (c1319820kLB = this.e) != null && (hotSpotDetailPageFragment = c1319820kLB.a) != null) {
                hotSpotDetailPageFragment.deleteItem(event.LIZ.getAid());
                return;
            }
            return;
        }
        V().setCurrentItem((V().getCurrentItem() + 1) % V().getAdapter().getCount());
    }
}
