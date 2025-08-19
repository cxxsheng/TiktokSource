package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.ui.SkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelCacheAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightForceShowAB;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelCacheDisposeAB;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightStateController;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009330cGO extends C1231970i3U {
    public final FullFeedExtensionsFactory b2;
    public ViewGroup g2;
    public SkyLightTouchEventFrameLayout p2;
    public ViewGroup u2;
    public boolean v2;
    public boolean x2;
    public Pair<? extends List<? extends Aweme>, Boolean> y2;

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.C1231970i3U
    public final void LLLLIL() {
        InterfaceC1009300cGL interfaceC1009300cGLLJJ = this.b2.LJJ();
        if (interfaceC1009300cGLLJJ != null) {
            interfaceC1009300cGLLJJ.LIZ();
        }
    }

    @Override // X.C1231970i3U
    public final void LLLLILI() {
        InterfaceC1009300cGL interfaceC1009300cGLLJJ = this.b2.LJJ();
        if (interfaceC1009300cGLLJJ != null) {
            interfaceC1009300cGLLJJ.LIZIZ();
        }
    }

    public final View LLLZZ() {
        ViewGroup viewGroup = this.u2;
        if (viewGroup != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isSkylightShowing() {
        return SkyLightStateController.LJ().LIZ();
    }

    @Override // X.C1231970i3U
    public final boolean LLLFF() {
        InterfaceC1009290cGK interfaceC1009290cGKLJIJJ = this.b2.LJIJJ();
        if (interfaceC1009290cGKLJIJJ != null) {
            getActivity();
            interfaceC1009290cGKLJIJJ.LIZ();
            return true;
        }
        return super.LLLFF();
    }

    public final boolean LLZ() {
        if (HotSpotChannelCacheAB.LIZ() && ((Boolean) HotSpotSkyLightForceShowAB.LIZ.getValue()).booleanValue() && this.v2) {
            return true;
        }
        return false;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        InterfaceC1009290cGK interfaceC1009290cGKLJIJJ = this.b2.LJIJJ();
        if (interfaceC1009290cGKLJIJJ != null) {
            return interfaceC1009290cGKLJIJJ.isUnderMainTab(getActivity());
        }
        return super.isUnderMainTab();
    }

    public final void LLZL() {
        if (LLZ()) {
            if (this.x2) {
                C1013240cMh.LIZLLL(5);
            } else {
                Pair<? extends List<? extends Aweme>, Boolean> pair = this.y2;
                if (pair != null) {
                    super.onRefreshResult((List) pair.getFirst(), pair.getSecond().booleanValue());
                    C1013240cMh.LIZLLL(2);
                }
            }
            this.y2 = null;
        }
        this.v2 = false;
    }

    public final View LLLZLZ(int i) {
        ViewGroup viewGroup = this.g2;
        if (viewGroup != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1009330cGO(FullFeedExtensionsFactory extensions) {
        super(extensions.LJIJI().getEventType(), extensions.LJIJI().getPageType());
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.b2 = extensions;
        this.v2 = true;
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        super.showLoadMoreError(exc);
        if (!isViewValid()) {
            return;
        }
        DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f11853d).show();
    }

    public final boolean LLLZZIL(List<? extends Aweme> list) {
        String aid;
        if (list.size() != 1) {
            return false;
        }
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        String str = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactoryLIZ = C1009350cGQ.LIZ(this.b2);
        if (hotSpotXTabExtensionsFactoryLIZ != null) {
            str = hotSpotXTabExtensionsFactoryLIZ.b;
        }
        return TextUtils.equals(aid, str);
    }

    public final void LLZILL(int i) {
        ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
        showVideoMetricsEvent.LIZJ = this.param.getEventType();
        showVideoMetricsEvent.LJIJJLI(getPageType(), this.mAdapter.getItem(i));
        this.param.getTabName();
        showVideoMetricsEvent.LJJIJLIJ = String.valueOf(i + 1);
        showVideoMetricsEvent.LJJIIJ = "full";
        showVideoMetricsEvent.post();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onViewCreated(view, bundle);
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2n);
        } else {
            viewGroup = null;
        }
        this.u2 = viewGroup;
        if (view instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) view;
        } else {
            viewGroup2 = null;
        }
        this.g2 = viewGroup2;
        if (view != null && getContext() != null) {
            this.p2 = (SkyLightTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0k);
            ISkyLightController iSkyLightControllerLJ = SkyLightStateController.LJ();
            if (iSkyLightControllerLJ != null) {
                iSkyLightControllerLJ.LIZIZ(this);
            }
            SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.p2;
            if (skyLightTouchEventFrameLayout != null) {
                skyLightTouchEventFrameLayout.setScrollPredicate(new ALambdaS941S0100000_4(this, 56));
            }
        }
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZJ() && C1275350jBS.LIZ("remove_nearby_viewpager_bg")) {
            this.mViewPager.setBackground(null);
        } else {
            this.mViewPager.setBackgroundResource(R.color.ConstBGInverse);
        }
        this.mViewPager.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0cGP
            public boolean a;
            public int b;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.c.LLZILL(i);
                this.b = i;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                if (this.b == 0) {
                    this.b = i;
                }
                if (this.a) {
                    return;
                }
                this.a = true;
                this.c.LLZILL(i);
                if (this.c.mViewPager.getChildCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c.mViewPager, 0).getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cGR
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            OnPreDrawLancet.cancelCount = 0;
                            return true;
                        }
                    });
                }
            }
        });
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onRefreshResult(List<? extends Aweme> list, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(list, "list");
        C19353610gt.LIZJ(this.b2.LJIJI().getEventType()).LJII(list.size());
        if (LLZ() && LLLZZIL(list)) {
            this.y2 = new Pair<>(list, Boolean.valueOf(z));
        } else {
            if (LLLZZIL(list)) {
                C1013240cMh.LIZLLL(0);
            }
            this.x2 = true;
            Lazy lazy = HotSpotChannelCacheDisposeAB.LIZ;
            if (!HotSpotChannelOptReverse.LIZ() && ((HotSpotChannelCacheDisposeAB.LIZ() == 2 || HotSpotChannelCacheDisposeAB.LIZ() == 3) && this.y2 != null)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String aid = ((Aweme) obj).getAid();
                    HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactoryLIZ = C1009350cGQ.LIZ(this.b2);
                    if (hotSpotXTabExtensionsFactoryLIZ != null) {
                        str = hotSpotXTabExtensionsFactoryLIZ.b;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(aid, str)) {
                        arrayList.add(obj);
                    }
                }
                super.onRefreshResult(arrayList, z);
            } else {
                super.onRefreshResult(list, z);
            }
        }
        View viewLLLZZ = LLLZZ();
        if (viewLLLZZ != null) {
            this.b2.LJIJ().Ot(viewLLLZZ, list);
        }
    }
}
