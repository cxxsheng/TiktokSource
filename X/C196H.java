package X;

import Y.ACListenerS56S0200000_44;
import Y.AObjectS181S0100000_44;
import Y.AObjectS95S0200000_44;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.auto_tracker.config.TrackShowMode;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonHideDescAB;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.196H, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C196H extends BaseAdFeedComponent implements InterfaceC215217194i {
    public C1673220tXB A;
    public FeedItemFragmentVM B;
    public C196I C;
    public C1567830qnC D;
    public C1572910qvO E;
    public boolean F;
    public final AObjectS181S0100000_44 G;
    public final AObjectS181S0100000_44 H;
    public final AObjectS181S0100000_44 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS181S0100000_44 f4492J;
    public final AObjectS181S0100000_44 K;
    public final AObjectS95S0200000_44 L;
    public final ACListenerS56S0200000_44 M;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.MANNOR_NATIVE_BUTTON;
    }

    public final Aweme LJJLIIIJJIZ() {
        return this.a.getAweme();
    }

    @Override // X.InterfaceC215217194i
    public final boolean LJJI() {
        C196I c196i = this.C;
        if (c196i != null) {
            return c196i.LJIIL();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        View view;
        C196I c196i = this.C;
        if (c196i != null) {
            view = c196i.LJJIIJ;
        } else {
            view = null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(view);
    }

    public final boolean LJJLIIIJL() {
        String eventType = this.a.getEventType();
        if (!TextUtils.equals(eventType, "general_search") && !TextUtils.equals(eventType, "search_result") && !TextUtils.equals(eventType, "search_ecommerce") && !TextUtils.equals(eventType, "search_order_center")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        View view;
        C1673830tYA<C1673230tXC> c1673830tYA;
        QArchLiveData<C959550ay6> qArchLiveData;
        C1673830tYA<Long> c1673830tYA2;
        C1673830tYA<Pair<Boolean, Boolean>> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        QLiveData<FollowStatus> qLiveData;
        super.LJJJJL();
        FeedItemFragmentVM feedItemFragmentVM = this.B;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f10067t) != null) {
            qLiveData.removeObserver(this.L);
        }
        C1673220tXB c1673220tXB = this.A;
        if (c1673220tXB != null && (c1673830tYA4 = c1673220tXB.a) != null) {
            c1673830tYA4.removeObserver(this.G);
        }
        C1673220tXB c1673220tXB2 = this.A;
        if (c1673220tXB2 != null && (c1673830tYA3 = c1673220tXB2.b) != null) {
            c1673830tYA3.removeObserver(this.H);
        }
        C1567830qnC c1567830qnC = this.D;
        if (c1567830qnC != null && (c1673830tYA2 = c1567830qnC.b) != null) {
            c1673830tYA2.removeObserver(this.f4492J);
        }
        C1572910qvO c1572910qvO = this.E;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.f3439m) != null) {
            qArchLiveData.removeObserver(this.K);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.h) != null) {
            c1673830tYA.removeObserver(this.I);
        }
        C196I c196i = this.C;
        if (c196i != null) {
            c196i.LJI();
        }
        C196I c196i2 = this.C;
        if (c196i2 != null && (view = c196i2.LJJIIJ) != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C196I c196i;
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJJJJLI();
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ != null && AwemeRawAdExtensions.LJII(awemeLJJLIIIJJIZ) && awemeLJJLIIIJJIZ.isAd()) {
            String downloadUrl = null;
            if (1 != 0 && (c196i = this.C) != null) {
                int iHashCode = c196i.hashCode();
                ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
                Aweme awemeLJJLIIIJJIZ2 = LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ2)) != null) {
                    downloadUrl = awemeRawAdLIZIZ.getDownloadUrl();
                }
                iTTDownloaderLJIIJ.unbind(downloadUrl, iHashCode);
            }
        }
        C196I c196i2 = this.C;
        if (c196i2 != null) {
            c196i2.LJI();
        }
    }

    public final void LJJLIIIJLJLI() {
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        String logExtra;
        UrlModel clickTrackUrlList;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        Aweme aweme = this.a.getAweme();
        String logExtra2 = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        iCommercialFlowFeedServiceLIZ.LJJIIJ(awemeRawAdLIZIZ, Boolean.valueOf(this.F), Boolean.TRUE, new InterfaceC1565800qjv() { // from class: X.196M
            @Override // X.InterfaceC1565800qjv
            public final void LIZ() throws NumberFormatException {
                long j;
                AwemeRawAd awemeRawAdLIZIZ5;
                String liveGroupId;
                AwemeRawAd awemeRawAdLIZIZ6;
                C196H c196h = this.LIZ;
                Aweme awemeLJJLIIIJJIZ = c196h.LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
                    C196I c196i = c196h.C;
                    if (c196i != null) {
                        String clickedButtonColor = awemeRawAdLIZIZ6.getClickedButtonColor();
                        if (!TextUtils.isEmpty(clickedButtonColor)) {
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(clickedButtonColor);
                            View view = c196i.LJJIIJ;
                            if (view != null) {
                                view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                        }
                        c196i.LJIILL(awemeRawAdLIZIZ6.getClickedBtnText());
                    }
                    c196h.F = true;
                    awemeRawAdLIZIZ6.setAppointmentStatus(true);
                }
                C196H c196h2 = this.LIZ;
                boolean z = c196h2.F;
                Aweme awemeLJJLIIIJJIZ2 = c196h2.LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ2 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ2)) != null && (liveGroupId = awemeRawAdLIZIZ5.getLiveGroupId()) != null) {
                    j = Long.parseLong(liveGroupId);
                } else {
                    j = 0;
                }
                EventBusWrapper.post(new C0YUX(z, j));
            }

            @Override // X.InterfaceC1565800qjv
            public final void onCancelClick() throws NumberFormatException {
                long j;
                AwemeRawAd awemeRawAdLIZIZ5;
                String liveGroupId;
                AwemeRawAd awemeRawAdLIZIZ6;
                C196H c196h = this.LIZ;
                Aweme awemeLJJLIIIJJIZ = c196h.LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
                    C196I c196i = c196h.C;
                    if (c196i != null) {
                        String learnMoreBgColor = awemeRawAdLIZIZ6.getLearnMoreBgColor();
                        if (!TextUtils.isEmpty(learnMoreBgColor)) {
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor);
                            View view = c196i.LJJIIJ;
                            if (view != null) {
                                view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                        }
                        c196i.LJIILL(awemeRawAdLIZIZ6.getButtonText());
                    }
                    c196h.F = false;
                    awemeRawAdLIZIZ6.setAppointmentStatus(false);
                }
                C196H c196h2 = this.LIZ;
                boolean z = c196h2.F;
                Aweme aweme2 = c196h2.a.getAweme();
                if (aweme2 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (liveGroupId = awemeRawAdLIZIZ5.getLiveGroupId()) != null) {
                    j = Long.parseLong(liveGroupId);
                } else {
                    j = 0;
                }
                EventBusWrapper.post(new C0YUX(z, j));
            }
        });
        IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
        Context context = this.a.getContext();
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            creativeIdStr = awemeRawAdLIZIZ4.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        Aweme aweme3 = this.a.getAweme();
        if (aweme3 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            logExtra = awemeRawAdLIZIZ3.getLogExtra();
        } else {
            logExtra = null;
        }
        iFeedRawAdLogServiceLJLLI.LJIIL(context, creativeIdStr, logExtra);
        C1570310qrC c1570310qrC = C1570310qrC.LIZIZ;
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
            clickTrackUrlList = awemeRawAdLIZIZ2.getClickTrackUrlList();
        } else {
            clickTrackUrlList = null;
        }
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(LJJLIIIJJIZ());
        if (awemeRawAdLIZIZ5 != null) {
            creativeId = awemeRawAdLIZIZ5.getCreativeId();
        } else {
            creativeId = null;
        }
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(LJJLIIIJJIZ());
        if (awemeRawAdLIZIZ6 != null) {
            logExtra2 = awemeRawAdLIZIZ6.getLogExtra();
        }
        c1570310qrC.LIZ("click", clickTrackUrlList, creativeId, logExtra2);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.1975] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C196H.LJJJJJL():void");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws JSONException {
        C1673220tXB c1673220tXB;
        FeedItemFragmentVM feedItemFragmentVM;
        C1567830qnC c1567830qnC;
        C1572910qvO c1572910qvO;
        boolean appointmentStatus;
        MannorVideoComponent mannorVideoComponent;
        AwemeRawAd awemeRawAdLIZIZ;
        Context context;
        InterfaceC877700YOn interfaceC877700YOnLJIIJ;
        View viewRealView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        long jLongValue;
        String logExtra;
        long jLongValue2;
        long jLongValue3;
        String logExtra2;
        long jLongValue4;
        AwemeRawAd awemeRawAd;
        String clickedBtnText;
        int adxCoinCoolSec;
        String uid;
        String uid2;
        long id;
        Long groupId;
        Long creativeId;
        Long groupId2;
        Long creativeId2;
        boolean z;
        C1673830tYA<Pair<Boolean, Boolean>> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Long> c1673830tYA3;
        QArchLiveData<C959550ay6> qArchLiveData;
        C1673830tYA<C1673230tXC> c1673830tYA4;
        QLiveData<FollowStatus> qLiveData;
        C191N c191n;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup2;
        InterfaceC215114190j interfaceC215114190j;
        InterfaceC21506818zP interfaceC21506818zPLIZLLL;
        super.LJJIJLIJ();
        C21426618mT.LIZ("NativeButton", "执行bind 判断具备显示条件");
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        AdFeedComponentEnum adFeedComponentEnum = AdFeedComponentEnum.MANNOR_NATIVE_BUTTON;
        ComponentTraceHelper.LJFF(awemeLJJLIIIJJIZ, adFeedComponentEnum, 1, null);
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1673220tXB = (C1673220tXB) viewModelProviderLIZ.get(C1673220tXB.class);
        } else {
            c1673220tXB = null;
        }
        this.A = c1673220tXB;
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ2 != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ2.get(FeedItemFragmentVM.class);
        } else {
            feedItemFragmentVM = null;
        }
        this.B = feedItemFragmentVM;
        ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ3 != null) {
            c1567830qnC = (C1567830qnC) viewModelProviderLIZ3.get(C1567830qnC.class);
        } else {
            c1567830qnC = null;
        }
        this.D = c1567830qnC;
        ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ4 != null) {
            c1572910qvO = (C1572910qvO) viewModelProviderLIZ4.get(C1572910qvO.class);
        } else {
            c1572910qvO = null;
        }
        this.E = c1572910qvO;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LJJLIIIJJIZ());
        if (awemeRawAdLIZIZ2 != null) {
            appointmentStatus = awemeRawAdLIZIZ2.getAppointmentStatus();
        } else {
            appointmentStatus = false;
        }
        this.F = appointmentStatus;
        BaseAdFeedComponent baseAdFeedComponentLJI = this.a.LJI(AdFeedComponentEnum.MannorVideoComponent);
        if (baseAdFeedComponentLJI instanceof MannorVideoComponent) {
            mannorVideoComponent = (MannorVideoComponent) baseAdFeedComponentLJI;
        } else {
            mannorVideoComponent = null;
        }
        final C196I c196i = new C196I(mannorVideoComponent, this.a);
        this.C = c196i;
        Aweme aweme = c196i.LIZ.getAweme();
        c196i.LJIILLIIL = aweme;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        c196i.LJIIZILJ = awemeRawAdLIZIZ;
        View rootView = c196i.LIZ.getRootView();
        if (rootView != null) {
            context = rootView.getContext();
        } else {
            context = null;
        }
        c196i.LJIJJ = context;
        c196i.LJIJ = c196i.LIZ.LIZLLL();
        c196i.LJIILIIL(true);
        MannorVideoComponent mannorVideoComponent2 = c196i.LIZIZ;
        if (mannorVideoComponent2 != null && (interfaceC215114190j = mannorVideoComponent2.B) != null && (interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL("1275")) != null) {
            interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ();
        } else {
            interfaceC877700YOnLJIIJ = null;
        }
        c196i.LJJIII = interfaceC877700YOnLJIIJ;
        if (interfaceC877700YOnLJIIJ != null) {
            viewRealView = interfaceC877700YOnLJIIJ.realView();
        } else {
            viewRealView = null;
        }
        c196i.LJJIIJ = viewRealView;
        if (NativeButtonHideDescAB.LIZ(c196i.LIZ.getAweme())) {
            View rootView2 = c196i.LIZ.getRootView();
            if (rootView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.fwq)) != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.qhc)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                View view = c196i.LJJIIJ;
                if (view != null) {
                    viewGroup2.addView(view);
                }
            }
        } else {
            View rootView3 = c196i.LIZ.getRootView();
            if (rootView3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.b99)) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.qhc)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                View view2 = c196i.LJJIIJ;
                if (view2 != null) {
                    viewGroup.addView(view2);
                }
            }
        }
        View view3 = c196i.LJJIIJ;
        if (view3 != null) {
            layoutParams = view3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.bottomMargin = (int) UIUtils.dip2Px(c196i.LJIJJ, -50.0f);
            layoutParams2.topMargin = (int) UIUtils.dip2Px(c196i.LJIJJ, 10.0f);
        } else {
            layoutParams2 = null;
        }
        View view4 = c196i.LJJIIJ;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
        }
        View view5 = c196i.LJJIIJ;
        if (view5 != null) {
            view5.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.196Q
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view6) {
                    Intrinsics.checkNotNullParameter(view6, "view");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view6) {
                    Intrinsics.checkNotNullParameter(view6, "view");
                    View view7 = c196i.LJJIIJ;
                    if (view7 != null) {
                        view7.removeOnAttachStateChangeListener(this);
                    }
                    if (!TextUtils.isEmpty(c196i.LJIIJJI)) {
                        AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader().unbind(c196i.LJIIJJI, hashCode());
                        c196i.LJIIJJI = null;
                    }
                    c196i.LIZJ();
                }
            });
        }
        Context context2 = c196i.LJIJJ;
        if (context2 != null) {
            c196i.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0601cd);
        }
        c196i.LJIIIZ = true;
        c196i.LJIJI = c196i.LIZ.getEventType();
        if (!c196i.LJIJJ()) {
            View view6 = c196i.LJJIIJ;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        } else {
            C21426618mT.LIZ("NativeButton", "执行bind 判断具备显示条件");
            ComponentTraceHelper.LJFF(c196i.LJIILLIIL, adFeedComponentEnum, 1, null);
            AwemeRawAd awemeRawAd2 = c196i.LJIIZILJ;
            if (awemeRawAd2 != null) {
                c196i.LJII = awemeRawAd2.getAppointmentStatus();
                c196i.LJIIIIZZ = TextUtils.equals(awemeRawAd2.getType(), "live_appoint");
            }
            Aweme aweme2 = c196i.LJIILLIIL;
            if (aweme2 != null && aweme2.isAd()) {
                HashMap map = new HashMap();
                map.put("tag", "draw_ad");
                map.put("label", "auto_othershow");
                map.put("refer", "button");
                AwemeRawAd awemeRawAd3 = c196i.LJIIZILJ;
                if (awemeRawAd3 != null && (creativeId2 = awemeRawAd3.getCreativeId()) != null) {
                    jLongValue = creativeId2.longValue();
                } else {
                    jLongValue = 0;
                }
                map.put("creative_id", Long.valueOf(jLongValue));
                AwemeRawAd awemeRawAd4 = c196i.LJIIZILJ;
                String str = "";
                if (awemeRawAd4 == null || (logExtra = awemeRawAd4.getLogExtra()) == null) {
                    logExtra = "";
                }
                map.put("log_extra", logExtra);
                AwemeRawAd awemeRawAd5 = c196i.LJIIZILJ;
                if (awemeRawAd5 != null && (groupId2 = awemeRawAd5.getGroupId()) != null) {
                    jLongValue2 = groupId2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                map.put("group_id", Long.valueOf(jLongValue2));
                HashMap map2 = new HashMap();
                map2.put("sub_refer", "button_native");
                map.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map2));
                HashMap map3 = new HashMap();
                map3.put("tag", "draw_ad");
                map3.put("label", "auto_realtimeclick");
                map3.put("refer", "button");
                AwemeRawAd awemeRawAd6 = c196i.LJIIZILJ;
                if (awemeRawAd6 != null && (creativeId = awemeRawAd6.getCreativeId()) != null) {
                    jLongValue3 = creativeId.longValue();
                } else {
                    jLongValue3 = 0;
                }
                map3.put("creative_id", Long.valueOf(jLongValue3));
                AwemeRawAd awemeRawAd7 = c196i.LJIIZILJ;
                if (awemeRawAd7 == null || (logExtra2 = awemeRawAd7.getLogExtra()) == null) {
                    logExtra2 = "";
                }
                map3.put("log_extra", logExtra2);
                AwemeRawAd awemeRawAd8 = c196i.LJIIZILJ;
                if (awemeRawAd8 != null && (groupId = awemeRawAd8.getGroupId()) != null) {
                    jLongValue4 = groupId.longValue();
                } else {
                    jLongValue4 = 0;
                }
                map3.put("group_id", Long.valueOf(jLongValue4));
                Aweme aweme3 = c196i.LJIILLIIL;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (aweme3 != null && aweme3.getAuthor() != null) {
                    User author = aweme3.getAuthor();
                    if (author == null || (uid = author.getUid()) == null) {
                        uid = "";
                    }
                    linkedHashMap.put("author_id", uid);
                    User author2 = aweme3.getAuthor();
                    if (author2 == null || (uid2 = author2.getUid()) == null) {
                        uid2 = "";
                    }
                    linkedHashMap.put("anchor_id", uid2);
                    User author3 = aweme3.getAuthor();
                    if (author3 != null) {
                        id = author3.roomId;
                        if (id == 0) {
                        }
                        linkedHashMap.put("room_id", String.valueOf(id));
                    } else {
                        id = 0;
                    }
                    if (aweme3.getLiveRoom() != null) {
                        IRoom liveRoom = aweme3.getLiveRoom();
                        if (liveRoom != null) {
                            id = liveRoom.getId();
                        } else {
                            id = 0;
                        }
                    }
                    linkedHashMap.put("room_id", String.valueOf(id));
                }
                linkedHashMap.put("sub_refer", "button_native");
                map3.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), linkedHashMap));
                View view7 = c196i.LJJIIJ;
                if (view7 != null) {
                    C1060680dbD c1060680dbD = new C1060680dbD();
                    c1060680dbD.LJ = map;
                    c1060680dbD.LJFF = map3;
                    TrackShowMode mode = TrackShowMode.ONCE;
                    Intrinsics.checkNotNullParameter(mode, "mode");
                    c1060680dbD.LIZJ = mode;
                    C12KN.LIZIZ(view7, c1060680dbD.LIZ());
                }
                c196i.LIZ();
                View view8 = c196i.LJJIIJ;
                if (view8 != null) {
                    view8.setVisibility(0);
                }
                String strLIZIZ = AdShowUtilsServiceImpl.LJI().LIZIZ(c196i.LJIJJ, c196i.LJIILLIIL);
                Aweme aweme4 = c196i.LJIILLIIL;
                if (aweme4 != null && AwemeRawAdExtensions.LJII(aweme4)) {
                    c196i.LIZJ();
                    c196i.LJ = 0;
                    if (strLIZIZ != null) {
                        str = strLIZIZ;
                    }
                    c196i.LJIILIIL = str;
                    C190F.LIZ(c196i.LJJIII, "onIdle", strLIZIZ, null, null, 24);
                } else {
                    boolean zLJIJ = c196i.LJIJ();
                    if (c196i.LJIIIIZZ && c196i.LJII && (awemeRawAd = c196i.LJIIZILJ) != null && (clickedBtnText = awemeRawAd.getClickedBtnText()) != null) {
                        strLIZIZ = clickedBtnText;
                    }
                    if (zLJIJ) {
                        Context context3 = c196i.LJIJJ;
                        if (context3 != null) {
                            strLIZIZ = context3.getString(R.string.__res_0x7f110e49, strLIZIZ);
                        } else {
                            strLIZIZ = null;
                        }
                    }
                    c196i.LJIILL(strLIZIZ);
                }
                if (AwemeRawAdExtensions.LJI(c196i.LJIILLIIL)) {
                    AwemeRawAd awemeRawAd9 = c196i.LJIIZILJ;
                    if (awemeRawAd9 != null) {
                        adxCoinCoolSec = awemeRawAd9.getAdxCoinCoolSec();
                    } else {
                        adxCoinCoolSec = 0;
                    }
                    LiveAdOuterService.LJIIL().LJFF(adxCoinCoolSec * 1000);
                }
            } else {
                View view9 = c196i.LJJIIJ;
                if (view9 != null) {
                    view9.setVisibility(8);
                }
            }
        }
        if (mannorVideoComponent != null && (c191n = mannorVideoComponent.A) != null) {
            c191n.LIZJ = this.M;
        }
        if (AwemeRawAdExtensions.LJIIJ(LJJLIIIJJIZ()) || AwemeRawAdExtensions.LJIIJJI(LJJLIIIJJIZ()) || AwemeRawAdExtensions.LIZLLL(LJJLIIIJJIZ())) {
            C1673220tXB c1673220tXB2 = this.A;
            if (c1673220tXB2 != null && (c1673830tYA2 = c1673220tXB2.a) != null) {
                z = false;
                c1673830tYA2.observe(fragment, this.G, false);
            } else {
                z = false;
            }
            C1673220tXB c1673220tXB3 = this.A;
            if (c1673220tXB3 != null && (c1673830tYA = c1673220tXB3.b) != null) {
                c1673830tYA.observe(fragment, this.H, z);
            }
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.B;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.f10067t) != null) {
            qLiveData.observe(fragment, this.L);
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA4 = adFeedUIControlVM.h) != null) {
            c1673830tYA4.observe(fragment, this.I, false);
        }
        C1572910qvO c1572910qvO2 = this.E;
        if (c1572910qvO2 != null && (qArchLiveData = c1572910qvO2.f3439m) != null) {
            qArchLiveData.observe(fragment, this.K);
        }
        C1567830qnC c1567830qnC2 = this.D;
        if (c1567830qnC2 != null && (c1673830tYA3 = c1567830qnC2.b) != null) {
            c1673830tYA3.observe(fragment, this.f4492J, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        C196I c196i;
        Aweme awemeLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (awemeLJJLIIIJJIZ != null && AwemeRawAdExtensions.LJII(awemeLJJLIIIJJIZ) && (c196i = this.C) != null) {
            c196i.LJII();
        }
        C196I c196i2 = this.C;
        if (c196i2 != null) {
            c196i2.LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        C196I c196i;
        super.LJJJJI(str);
        if (!AdFeedComponentEnum.NATIVE_NEW_BUTTON.shouldLoad(this.a) && !AdFeedComponentEnum.LYNX_BUTTON.shouldLoad(this.a) && !AdLynxServiceImpl.LJIIJJI().LIZLLL(this.a) && !AdFeedComponentEnum.MixCard.shouldLoad(this.a) && (c196i = this.C) != null) {
            c196i.LJIL(0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        C196I c196i;
        super.LJJJJJ(str);
        if (LJJLIIIJL() && !AdFeedComponentEnum.NATIVE_NEW_BUTTON.shouldLoad(this.a) && !AdFeedComponentEnum.LYNX_BUTTON.shouldLoad(this.a) && !AdLynxServiceImpl.LJIIJJI().LIZLLL(this.a) && !AdFeedComponentEnum.MixCard.shouldLoad(this.a) && (c196i = this.C) != null) {
            c196i.LJIL(0L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C196H(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.G = new AObjectS181S0100000_44(this, 124);
        this.H = new AObjectS181S0100000_44(this, 125);
        this.I = new AObjectS181S0100000_44(this, BuildConfig.VERSION_CODE);
        this.f4492J = new AObjectS181S0100000_44(this, 122);
        this.K = new AObjectS181S0100000_44(this, 123);
        this.L = new AObjectS95S0200000_44(this, provider, 13);
        this.M = new ACListenerS56S0200000_44(this, provider, 2);
    }
}
