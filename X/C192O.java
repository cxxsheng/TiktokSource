package X;

import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.feed.setting.DownloadFeedToAdAppExp;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentShouldLoadService;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.192O, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C192O extends BaseAdFeedComponent {
    public ViewGroup A;
    public ViewGroup B;
    public long C;
    public String D;
    public C1573050qvc E;
    public final AObjectS181S0100000_44 F;
    public AnonymousClass1911 G;
    public final AObjectS181S0100000_44 H;

    public abstract void LJJLIIIJJIZ();

    public abstract int LJJLIIJ();

    public final Aweme LJJLIIIJLJLI() {
        return this.a.getAweme();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJLI() {
        ViewGroup viewGroup;
        super.LJJJJLI();
        if (LJJLIIIJL() && (viewGroup = this.B) != null) {
            viewGroup.setVisibility(4);
        }
    }

    public final PkgInfos LJJLIIIJLLLLLLLZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI)) != null) {
            return awemeRawAdLIZIZ.getPkgInfos();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        MutableLiveData<Boolean> mutableLiveData;
        C1673830tYA<C20288214Jx> c1673830tYA;
        ViewGroup viewGroup;
        super.LJJJJL();
        ViewGroup viewGroup2 = this.B;
        if (viewGroup2 != null && (viewGroup = this.A) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup2);
        }
        C1573050qvc c1573050qvc = this.E;
        if (c1573050qvc != null && (c1673830tYA = c1573050qvc.a) != null) {
            c1673830tYA.removeObserver(this.F);
        }
        this.E = null;
        AnonymousClass1911 anonymousClass1911 = this.G;
        if (anonymousClass1911 != null && (mutableLiveData = anonymousClass1911.c) != null) {
            mutableLiveData.removeObserver(this.H);
        }
        this.G = null;
    }

    public final void LJJLJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
        c19818112ZcLJ.LIZLLL("download_compliance", "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        boolean z;
        super.LJJJJJL();
        this.C = System.currentTimeMillis();
        if (CommercializeFeedDependImpl.LJFF().getDesiredTopSpaceHeight() == 0) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup.LayoutParams layoutParams = null;
        if ((!CommonAdDataBaseUtils.LJJJ(LJJLIIIJLJLI()) || CommonAdDataBaseUtils.LJJJI(LJJLIIIJLJLI())) && !z) {
            ViewGroup viewGroup = this.B;
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.topMargin = 0;
                ViewGroup viewGroup2 = this.B;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams2);
                }
            }
        } else {
            ViewGroup viewGroup3 = this.B;
            if (viewGroup3 != null) {
                layoutParams = viewGroup3.getLayoutParams();
            }
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams3 != null) {
                layoutParams3.topMargin = UIUtils.getStatusBarHeight(this.a.getContext());
                ViewGroup viewGroup4 = this.B;
                if (viewGroup4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams3);
                }
            }
        }
        if (!LJJLIIIJL()) {
            LJJLJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1573050qvc c1573050qvc;
        MutableLiveData<Boolean> mutableLiveData;
        C1673830tYA<C20288214Jx> c1673830tYA;
        FragmentActivity activity;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        AnonymousClass1911 anonymousClass1911 = null;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            if (this.B == null) {
                View viewLIZLLL = AdViewPreloadServiceImpl.LJ().LIZLLL(activity, LJJLIIJ(), "FeedAd_FeedTopAdAppComplianceWidget", null, false, 0);
                if (viewLIZLLL instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) viewLIZLLL;
                } else {
                    viewGroup2 = null;
                }
                this.B = viewGroup2;
            }
            if (this.A == null) {
                this.A = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.ize);
            }
            ViewGroup viewGroup3 = this.B;
            if ((viewGroup3 == null || viewGroup3.getParent() == null) && (viewGroup = this.A) != null) {
                viewGroup.addView(this.B);
            }
        }
        LJJLIIIJJIZ();
        if (LJJLIIIJL()) {
            ViewGroup viewGroup4 = this.B;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(4);
            }
            Fragment fragment2 = this.a.getFragment();
            if (fragment2 == null) {
                return;
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment2, null, true);
            if (viewModelProviderLIZ != null) {
                c1573050qvc = (C1573050qvc) viewModelProviderLIZ.get(C1573050qvc.class);
            } else {
                c1573050qvc = null;
            }
            this.E = c1573050qvc;
            if (c1573050qvc != null && (c1673830tYA = c1573050qvc.a) != null) {
                c1673830tYA.observe(fragment2, this.F, false);
            }
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment2, null, true);
            if (viewModelProviderLIZ2 != null) {
                anonymousClass1911 = (AnonymousClass1911) viewModelProviderLIZ2.get(AnonymousClass1911.class);
            }
            this.G = anonymousClass1911;
            if (anonymousClass1911 != null && (mutableLiveData = anonymousClass1911.c) != null) {
                mutableLiveData.observe(fragment2, this.H);
                return;
            }
            return;
        }
        ViewGroup viewGroup5 = this.B;
        if (viewGroup5 != null) {
            viewGroup5.setVisibility(0);
        }
    }

    public final boolean LJJLIIIJL() {
        Aweme awemeLJJLIIIJLJLI;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLJJLIIIJLJLI2;
        AwemeRawAd awemeRawAdLIZIZ2;
        Map<String, ComponentData> componentDataMap;
        if (!((Boolean) DownloadFeedToAdAppExp.LIZ.getValue()).booleanValue() || (awemeLJJLIIIJLJLI = LJJLIIIJLJLI()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI)) == null || awemeRawAdLIZIZ.isRealAuthor() || (awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI2)) == null) {
            return false;
        }
        if (!C1567550qmk.LIZIZ(awemeRawAdLIZIZ2) && ((Intrinsics.areEqual(awemeRawAdLIZIZ2.getShouldMigrateNative(), Boolean.TRUE) || !AdComponentShouldLoadService.LJJJJZI().LJIIJJI(this.a) || AdFeedComponentEnum.NATIVE_NEW_BUTTON.shouldLoadFromDataProvider(this.a)) && !AdFeedComponentEnum.AD_V1_CARD.shouldLoadFromDataProvider(this.a) && !CommonFeedComponentEnum.LokiComponent.shouldLoadFromDataProvider(this.a))) {
            StyleTemplate styleTemplate = awemeRawAdLIZIZ2.styleTemplate;
            if (styleTemplate == null || (componentDataMap = styleTemplate.getComponentDataMap()) == null) {
                return false;
            }
            if (!componentDataMap.containsKey("2837") && !componentDataMap.containsKey("2838")) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192O(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.D = "";
        this.F = new AObjectS181S0100000_44(this, 241);
        this.H = new AObjectS181S0100000_44(this, ReportExperiment.MASK_REPORT);
    }

    public final void LJJLL(C20288214Jx c20288214Jx) {
        if (LJJLIIIJL()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.C;
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = 0;
            }
            ViewGroup viewGroup = this.B;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                LJJLIL(0, jCurrentTimeMillis, this.D, c20288214Jx.LIZ, c20288214Jx.LIZIZ);
                return;
            }
            this.D = c20288214Jx.LIZ;
            ViewGroup viewGroup2 = this.B;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            LJJLJ();
            LJJLIL(1, jCurrentTimeMillis, c20288214Jx.LIZ, "", c20288214Jx.LIZIZ);
        }
    }

    public final void LJJLJLI(String str, String clickType) {
        Context context;
        long jLongValue;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Long creativeId;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (str == null || (context = this.a.getContext()) == null) {
            return;
        }
        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL();
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJ(LJJLIIIJLJLI());
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        long jLongValue2 = 0;
        if (awemeLJJLIIIJLJLI != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI)) != null && (creativeId = awemeRawAdLIZIZ4.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        c1554270qRK.LJI(jLongValue);
        Aweme awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI2)) != null) {
            logExtra = awemeRawAdLIZIZ3.getLogExtra();
        } else {
            logExtra = null;
        }
        c1554270qRK.LJIILL(logExtra);
        Aweme awemeLJJLIIIJLJLI3 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI3)) != null && (groupId = awemeRawAdLIZIZ2.getGroupId()) != null) {
            jLongValue2 = groupId.longValue();
        }
        c1554270qRK.LJIILIIL(jLongValue2);
        c1554270qRK.LJJIFFI(str);
        iAdRouterTaskFactoryServiceLJIILIIL.LIZIZ(c1554270qRK.LIZ, context).execute();
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme awemeLJJLIIIJLJLI4 = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI4 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI4);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "otherclick", null);
        c19818112ZcLJ.LIZLLL("download_compliance", "refer");
        c19818112ZcLJ.LIZJ(clickType, "click_type");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LJJLIL(int i, long j, String str, String str2, String str3) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (awemeLJJLIIIJLJLI != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "ad_pkginfo_notify_show", null);
        c19818112ZcLJ.LIZJ(Integer.valueOf(i), "real_show_state");
        c19818112ZcLJ.LIZJ(str, "real_component");
        c19818112ZcLJ.LIZJ(str2, "now_component");
        c19818112ZcLJ.LIZJ(str3, "component_type");
        c19818112ZcLJ.LIZJ(Long.valueOf(j), "duration_time");
        c19818112ZcLJ.LJIIIZ();
    }
}
