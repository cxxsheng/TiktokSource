package Y;

import X.AbstractC2396691IlE;
import X.AbstractC2396701IlF;
import X.AnonymousClass1454;
import X.C1318760kJT;
import X.C19MZ;
import X.C19VW;
import X.C21588619Ub;
import X.C21588719Uc;
import X.C21589719Um;
import X.C21590519Uu;
import X.C21629519e6;
import X.C2387591IRu;
import X.C2396711IlG;
import X.C2396761IlL;
import X.C2396821IlR;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.CommentFoldScreenVideoSizeFixOpt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IBlockVideoScaleService;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.ViewScalingProxyPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes50.dex */
public class AObjectS100S0200000_53 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS100S0200000_53 aObjectS100S0200000_53, Object obj) {
        String eventType;
        C21589719Um c21589719Um = (C21589719Um) obj;
        String aid = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).videoItemParams.getAweme().getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panelTransYParams observer called，panelTransYParams fromHeight = ");
        sb.append(c21589719Um.LIZ);
        sb.append(",totoHeight = ");
        sb.append(c21589719Um.LIZIZ);
        sb.append(", headerHeight = ");
        sb.append(c21589719Um.LIZJ);
        sb.append(", panelType = ");
        sb.append(c21589719Um.LIZLLL);
        sb.append(", isScaleForPhoto = ");
        sb.append(c21589719Um.LJ);
        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
        ViewScalingProxyPresenter viewScalingProxyPresenter = (ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
        viewScalingProxyPresenter.u = c21589719Um;
        View viewA0 = viewScalingProxyPresenter.a0(c21589719Um.LJ, c21589719Um.LIZLLL);
        if (viewA0 != null) {
            ViewScalingProxyPresenter viewScalingProxyPresenter2 = (ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS100S0200000_53.l1;
            if (viewScalingProxyPresenter2.e == null || viewScalingProxyPresenter2.f == null) {
                viewScalingProxyPresenter2.e = C2387591IRu.LIZIZ(viewScalingProxyPresenter2.d, viewA0, (View) objectRef.element, viewScalingProxyPresenter2.X());
                viewScalingProxyPresenter2.f = C2387591IRu.LIZIZ(viewScalingProxyPresenter2.d, viewA0, (View) objectRef.element, viewScalingProxyPresenter2.X());
                AbstractC2396701IlF abstractC2396701IlF = viewScalingProxyPresenter2.e;
                if (abstractC2396701IlF != null) {
                    abstractC2396701IlF.LJIIIIZZ(viewScalingProxyPresenter2.videoItemParams);
                }
                AbstractC2396701IlF abstractC2396701IlF2 = viewScalingProxyPresenter2.f;
                if (abstractC2396701IlF2 != null) {
                    abstractC2396701IlF2.LJIIIIZZ(viewScalingProxyPresenter2.videoItemParams);
                }
            }
            if (viewScalingProxyPresenter2.g == null) {
                AbstractC2396701IlF abstractC2396701IlFLIZIZ = C2387591IRu.LIZIZ(viewScalingProxyPresenter2.d, viewA0, (View) objectRef.element, viewScalingProxyPresenter2.X());
                viewScalingProxyPresenter2.g = abstractC2396701IlFLIZIZ;
                abstractC2396701IlFLIZIZ.LJIIIIZZ(viewScalingProxyPresenter2.videoItemParams);
            }
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (anonymousClass1454.LJIIJJI(((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).h, eventType)) {
            ViewScalingProxyPresenter viewScalingProxyPresenter3 = (ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
            if (viewScalingProxyPresenter3.e != null) {
                viewScalingProxyPresenter3.H = c21589719Um;
                viewScalingProxyPresenter3.Z();
            }
        }
        AbstractC2396701IlF abstractC2396701IlF3 = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).e;
        if (abstractC2396701IlF3 != null) {
            Intrinsics.checkNotNull(c21589719Um);
            abstractC2396701IlF3.LIZJ(c21589719Um);
        }
        AbstractC2396701IlF abstractC2396701IlF4 = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).f;
        if (abstractC2396701IlF4 != null) {
            Intrinsics.checkNotNull(c21589719Um);
            abstractC2396701IlF4.LIZJ(c21589719Um);
        }
        AbstractC2396701IlF abstractC2396701IlF5 = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).g;
        if (abstractC2396701IlF5 != null) {
            Intrinsics.checkNotNull(c21589719Um);
            abstractC2396701IlF5.LIZJ(c21589719Um);
        }
        C2396711IlG c2396711IlG = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).w;
        Intrinsics.checkNotNull(c21589719Um);
        c2396711IlG.LIZJ(c21589719Um);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObjectS100S0200000_53 aObjectS100S0200000_53, Object obj) {
        FragmentActivity fragmentActivity;
        String aid;
        String eventType;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter;
        C2396761IlL c2396761IlL;
        C1318760kJT c1318760kJT;
        VideoScalingParams videoScalingParams = (VideoScalingParams) obj;
        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter2 = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
        viewScalingProxyPresenter2.u = videoScalingParams;
        Intrinsics.checkNotNull(videoScalingParams);
        if (DetailPagePanelConfig.LIZIZ() && !videoScalingParams.LJIIJJI) {
            VideoItemParams videoItemParams = viewScalingProxyPresenter2.videoItemParams;
            if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null && Intrinsics.areEqual(c1318760kJT.get("dpp_show", Boolean.FALSE), Boolean.TRUE)) {
                return;
            }
        } else {
            if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                Context context = QPresenterKt.getContext(viewScalingProxyPresenter2);
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity)) {
                    C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
                    if (!c2396821IlR.LJIJI() && c2396821IlR.LJIILJJIL()) {
                        return;
                    }
                }
            }
            if (!com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter.c0(videoScalingParams.LJII) && ((!videoScalingParams.LJII || !C2396821IlR.LIZIZ.LJJ()) && ((!videoScalingParams.LJIIJJI || !C2396821IlR.LIZIZ.LJIJI()) && IPadCommonServiceDelegate.INSTANCE.isPad()))) {
                return;
            }
        }
        ICastService companion = ICastService.LIZ.getInstance();
        Aweme aweme = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).d, R.id.ifn)) != null && (c2396761IlL = (viewScalingProxyPresenter = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).v) != null) {
            c2396761IlL.f5041t = videoScalingParams;
            float showHeight = videoScalingParams.getShowHeight();
            float f = videoScalingParams.LIZIZ;
            int width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
            int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop();
            c2396761IlL.LIZJ(showHeight, f, width, height, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight(), viewScalingProxyPresenter.o, viewScalingProxyPresenter.p, viewScalingProxyPresenter.q, videoScalingParams.LIZJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, viewScalingProxyPresenter.h, true, true, videoScalingParams.LJII, 0.0f);
        }
        View viewB0 = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).b0(videoScalingParams.LJIILJJIL);
        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter3 = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
        viewScalingProxyPresenter3.getClass();
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        if (photosScaleService.LJIIJ(videoScalingParams.LJIILJJIL)) {
            if (videoScalingParams.getShowHeight() != videoScalingParams.LIZIZ && videoScalingParams.getShowHeight() > 0.0f) {
                photosScaleService.LJFF(true);
                QmiHandler.removeCallbacks2((Handler) viewScalingProxyPresenter3.z.getValue(), viewScalingProxyPresenter3.C);
                ((Handler) viewScalingProxyPresenter3.z.getValue()).postDelayed(viewScalingProxyPresenter3.C, 100L);
            } else {
                photosScaleService.LJFF(false);
            }
        }
        if (viewB0 == null) {
            return;
        }
        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter4 = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS100S0200000_53.l1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewScalingProxyPresenter4.d, R.id.ifd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        if (Intrinsics.areEqual(viewScalingProxyPresenter4.w, viewB0) && viewScalingProxyPresenter4.i != 0 && viewScalingProxyPresenter4.j != 0) {
            if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && CommentFoldScreenVideoSizeFixOpt.LIZ()) {
                viewScalingProxyPresenter4.Y(viewB0, videoScalingParams.LJIILJJIL);
            }
        } else {
            viewScalingProxyPresenter4.Y(viewB0, videoScalingParams.LJIILJJIL);
            viewB0.getTop();
            viewScalingProxyPresenter4.getClass();
            viewScalingProxyPresenter4.f9978m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth();
            viewScalingProxyPresenter4.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight();
            if (((View) CollectionsKt___CollectionsKt.firstOrNull((List) DitoUIUtils.INSTANCE.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2))) != null) {
                viewScalingProxyPresenter4.o = (r2.getHeight() * 1.0d) / r2.getWidth();
            }
            viewScalingProxyPresenter4.p = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight() * 1.0d) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth();
        }
        viewScalingProxyPresenter4.w = viewB0;
        if (viewScalingProxyPresenter4.r == null) {
            viewScalingProxyPresenter4.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewScalingProxyPresenter4.d, R.id.cover);
        }
        if (viewScalingProxyPresenter4.s == null) {
            viewScalingProxyPresenter4.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewScalingProxyPresenter4.d, R.id.ii5);
        }
        if (viewScalingProxyPresenter4.e == null || viewScalingProxyPresenter4.f == null) {
            viewScalingProxyPresenter4.e = C2387591IRu.LIZJ(viewScalingProxyPresenter4.d, viewB0, (View) objectRef.element, viewScalingProxyPresenter4.X());
            viewScalingProxyPresenter4.f = C2387591IRu.LIZJ(viewScalingProxyPresenter4.d, viewB0, (View) objectRef.element, viewScalingProxyPresenter4.X());
            AbstractC2396691IlE abstractC2396691IlE = viewScalingProxyPresenter4.e;
            if (abstractC2396691IlE != null) {
                abstractC2396691IlE.LJII(viewScalingProxyPresenter4.videoItemParams);
            }
            AbstractC2396691IlE abstractC2396691IlE2 = viewScalingProxyPresenter4.f;
            if (abstractC2396691IlE2 != null) {
                abstractC2396691IlE2.LJII(viewScalingProxyPresenter4.videoItemParams);
            }
        }
        if (viewScalingProxyPresenter4.g == null) {
            AbstractC2396691IlE abstractC2396691IlELIZJ = C2387591IRu.LIZJ(viewScalingProxyPresenter4.d, viewB0, (View) objectRef.element, viewScalingProxyPresenter4.X());
            viewScalingProxyPresenter4.g = abstractC2396691IlELIZJ;
            abstractC2396691IlELIZJ.LJII(viewScalingProxyPresenter4.videoItemParams);
        }
        AbstractC2396691IlE abstractC2396691IlE3 = viewScalingProxyPresenter4.e;
        if (abstractC2396691IlE3 != null) {
            abstractC2396691IlE3.f5041t = videoScalingParams;
        }
        AbstractC2396691IlE abstractC2396691IlE4 = viewScalingProxyPresenter4.f;
        if (abstractC2396691IlE4 != null) {
            abstractC2396691IlE4.f5041t = videoScalingParams;
        }
        AbstractC2396691IlE abstractC2396691IlE5 = viewScalingProxyPresenter4.g;
        if (abstractC2396691IlE5 != null) {
            abstractC2396691IlE5.f5041t = videoScalingParams;
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams2 = viewScalingProxyPresenter4.videoItemParams;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        if (anonymousClass1454.LJIIJJI(viewScalingProxyPresenter4.h, eventType)) {
            viewScalingProxyPresenter4.H = videoScalingParams;
            viewScalingProxyPresenter4.Z();
        }
        AbstractC2396691IlE abstractC2396691IlE6 = viewScalingProxyPresenter4.e;
        if (abstractC2396691IlE6 != null) {
            abstractC2396691IlE6.LIZJ(videoScalingParams.getShowHeight(), videoScalingParams.LIZIZ, viewScalingProxyPresenter4.i, viewScalingProxyPresenter4.j, viewScalingProxyPresenter4.f9978m, viewScalingProxyPresenter4.n, viewScalingProxyPresenter4.o, viewScalingProxyPresenter4.p, viewScalingProxyPresenter4.q, videoScalingParams.LIZJ, viewB0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewScalingProxyPresenter4.h, videoScalingParams.LJFF, videoScalingParams.LJI, videoScalingParams.LJII, videoScalingParams.LJIJ);
        }
        AbstractC2396691IlE abstractC2396691IlE7 = viewScalingProxyPresenter4.f;
        if (abstractC2396691IlE7 != null) {
            abstractC2396691IlE7.LIZJ(videoScalingParams.getShowHeight(), videoScalingParams.LIZIZ, viewScalingProxyPresenter4.i, viewScalingProxyPresenter4.j, viewScalingProxyPresenter4.f9978m, viewScalingProxyPresenter4.n, viewScalingProxyPresenter4.o, viewScalingProxyPresenter4.p, viewScalingProxyPresenter4.q, videoScalingParams.LIZJ, viewScalingProxyPresenter4.r, null, viewScalingProxyPresenter4.h, videoScalingParams.LJFF, videoScalingParams.LJI, videoScalingParams.LJII, videoScalingParams.LJIJ);
        }
        AbstractC2396691IlE abstractC2396691IlE8 = viewScalingProxyPresenter4.g;
        if (abstractC2396691IlE8 == null) {
            return;
        }
        abstractC2396691IlE8.LIZJ(videoScalingParams.getShowHeight(), videoScalingParams.LIZIZ, viewScalingProxyPresenter4.i, viewScalingProxyPresenter4.j, viewScalingProxyPresenter4.f9978m, viewScalingProxyPresenter4.n, viewScalingProxyPresenter4.o, viewScalingProxyPresenter4.p, viewScalingProxyPresenter4.q, videoScalingParams.LIZJ, viewScalingProxyPresenter4.s, null, viewScalingProxyPresenter4.h, videoScalingParams.LJFF, videoScalingParams.LJI, videoScalingParams.LJII, videoScalingParams.LJIJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS100S0200000_53 aObjectS100S0200000_53, Object obj) {
        String aid;
        Video video;
        String aid2;
        String aid3;
        int i;
        int i2;
        C21588719Uc c21588719Uc;
        C21588719Uc c21588719Uc2;
        String aid4;
        String eventType;
        C21588719Uc c21588719Uc3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C21588719Uc c21588719Uc4 = (C21588719Uc) obj;
        String aid5 = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).videoItemParams.getAweme().getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoScaling observer called : presenter hashcode:");
        sb.append((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0);
        sb.append(", videoScalingPresenter:");
        sb.append(((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).e);
        sb.append("videoScaleConfig byPanelType = ");
        sb.append(c21588719Uc4.LIZJ);
        C19MZ.LIZ(aid5, StringBuilderCache.release(sb));
        ViewScalingProxyPresenter viewScalingProxyPresenter = (ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
        viewScalingProxyPresenter.v = c21588719Uc4;
        c21588719Uc4.LJIIZILJ = viewScalingProxyPresenter.h;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_contentconsumption_generalvideoscaling_IBlockVideoScaleService = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_generalvideoscaling_IBlockVideoScaleService(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_contentconsumption_generalvideoscaling_IBlockVideoScaleService, "getServices(...)");
        ViewScalingProxyPresenter viewScalingProxyPresenter2 = (ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setCom_ss_android_ugc_aweme_feed_plato_business_contentconsumption_generalvideoscaling_IBlockVideoScaleService) {
            VideoItemParams videoItemParams = viewScalingProxyPresenter2.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-459734660(...)");
            Intrinsics.checkNotNull(c21588719Uc4);
            if (((IBlockVideoScaleService) obj2).LIZ(videoItemParams, c21588719Uc4)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IBlockVideoScaleService iBlockVideoScaleService = (IBlockVideoScaleService) it.next();
            VideoItemParams videoItemParams2 = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams2, "access$getVideoItemParams$p$s-459734660(...)");
            Intrinsics.checkNotNull(c21588719Uc4);
            if (iBlockVideoScaleService.LIZIZ(videoItemParams2, c21588719Uc4)) {
                C19MZ.LIZ(((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).videoItemParams.getAweme().getAid(), "blockVideoScaleBehavior is true: current video scale is block");
                return;
            }
        }
        ICastService companion = ICastService.LIZ.getInstance();
        Aweme aweme = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).h;
        C21588719Uc c21588719Uc5 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (companion.LJIIL(aid) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).d, R.id.ifn)) != null) {
            ViewScalingProxyPresenter viewScalingProxyPresenter3 = (ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
            C2396711IlG c2396711IlG = viewScalingProxyPresenter3.w;
            Intrinsics.checkNotNull(c21588719Uc4);
            c2396711IlG.LJIJJ = C21588619Ub.LIZ(c21588719Uc4);
            C21588719Uc c21588719Uc6 = viewScalingProxyPresenter3.w.LJIJJ;
            Intrinsics.checkNotNull(c21588719Uc6);
            C19VW c19vw = new C19VW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTop(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            c21588719Uc6.getClass();
            c21588719Uc6.LJIJ = c19vw;
            viewScalingProxyPresenter3.w.LIZIZ(c21588719Uc4);
        }
        View viewA0 = ((ViewScalingProxyPresenter) aObjectS100S0200000_53.l0).a0(c21588719Uc4.LJ, c21588719Uc4.LIZJ);
        ViewScalingProxyPresenter viewScalingProxyPresenter4 = (ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
        Intrinsics.checkNotNull(c21588719Uc4);
        viewScalingProxyPresenter4.getClass();
        if (c21588719Uc4.LJ) {
            float f = c21588719Uc4.LIZ;
            if (f != c21588719Uc4.LIZIZ && f > 0.0f) {
                PhotosScaleService.INSTANCE.LJFF(true);
                QmiHandler.removeCallbacks2((Handler) viewScalingProxyPresenter4.A.getValue(), viewScalingProxyPresenter4.D);
                ((Handler) viewScalingProxyPresenter4.A.getValue()).postDelayed(viewScalingProxyPresenter4.D, 100L);
            } else {
                PhotosScaleService.INSTANCE.LJFF(false);
            }
        }
        if (viewA0 == null) {
            return;
        }
        ViewScalingProxyPresenter viewScalingProxyPresenter5 = (ViewScalingProxyPresenter) aObjectS100S0200000_53.l0;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS100S0200000_53.l1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewScalingProxyPresenter5.d, R.id.ifd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        if (!Intrinsics.areEqual(viewScalingProxyPresenter5.x, viewA0) || viewScalingProxyPresenter5.i == 0 || viewScalingProxyPresenter5.j == 0) {
            Aweme aweme2 = viewScalingProxyPresenter5.h;
            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                boolean zLJJJIL = C21629519e6.LJJJIL(viewScalingProxyPresenter5.h);
                boolean z = c21588719Uc4.LJ;
                int width = viewA0.getWidth();
                int height = viewA0.getHeight();
                Aweme aweme3 = viewScalingProxyPresenter5.h;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                } else {
                    aid2 = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isPhoto = ");
                sb2.append(zLJJJIL);
                sb2.append(" ,supportScale = ");
                sb2.append(z);
                sb2.append(", viewWidth = ");
                sb2.append(width);
                sb2.append(", viewHeight = ");
                sb2.append(height);
                C19MZ.LIZ(aid2, StringBuilderCache.release(sb2));
                if (zLJJJIL && z && width > 0 && height > 0) {
                    int i3 = viewScalingProxyPresenter5.k;
                    if (i3 != 0) {
                        width = i3;
                    } else {
                        viewScalingProxyPresenter5.k = width;
                    }
                    viewScalingProxyPresenter5.i = width;
                    int i4 = viewScalingProxyPresenter5.l;
                    if (i4 != 0) {
                        height = i4;
                    } else {
                        viewScalingProxyPresenter5.l = height;
                    }
                    viewScalingProxyPresenter5.j = height;
                } else {
                    ViewGroup.LayoutParams layoutParams = viewA0.getLayoutParams();
                    if (layoutParams != null && (i = layoutParams.width) > 0 && (i2 = layoutParams.height) > 0) {
                        viewScalingProxyPresenter5.i = i;
                        viewScalingProxyPresenter5.j = i2;
                    } else if (video.getWidth() > 0 && video.getHeight() > 0) {
                        viewScalingProxyPresenter5.i = video.getWidth();
                        viewScalingProxyPresenter5.j = video.getHeight();
                    } else if (viewA0.getMeasuredWidth() > 0 && viewA0.getMeasuredHeight() > 0) {
                        viewScalingProxyPresenter5.i = viewA0.getMeasuredWidth();
                        viewScalingProxyPresenter5.j = viewA0.getMeasuredHeight();
                    }
                    viewScalingProxyPresenter5.r = viewA0.getTop();
                    if (zLJJJIL) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("set photo scale error: mOriginVideoWidth = ");
                        sb3.append(viewScalingProxyPresenter5.i);
                        sb3.append(", mOriginVideoHeight = ");
                        sb3.append(viewScalingProxyPresenter5.j);
                        String strRelease = StringBuilderCache.release(sb3);
                        EnsureManager.ensureNotReachHere(strRelease);
                        Aweme aweme4 = viewScalingProxyPresenter5.h;
                        if (aweme4 != null) {
                            aid3 = aweme4.getAid();
                        } else {
                            aid3 = null;
                        }
                        C19MZ.LIZ(aid3, strRelease);
                    }
                }
            }
            viewScalingProxyPresenter5.f9954m = viewA0.getTop();
            viewScalingProxyPresenter5.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth();
            viewScalingProxyPresenter5.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight();
            if (((View) CollectionsKt___CollectionsKt.firstOrNull((List) DitoUIUtils.INSTANCE.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2))) != null) {
                viewScalingProxyPresenter5.p = (r1.getHeight() * 1.0d) / r1.getWidth();
            }
            viewScalingProxyPresenter5.q = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight() * 1.0d) / viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth();
        }
        viewScalingProxyPresenter5.x = viewA0;
        if (viewScalingProxyPresenter5.s == null) {
            viewScalingProxyPresenter5.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewScalingProxyPresenter5.d, R.id.cover);
        }
        if (viewScalingProxyPresenter5.f9955t == null) {
            viewScalingProxyPresenter5.f9955t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewScalingProxyPresenter5.d, R.id.ii5);
        }
        if (viewScalingProxyPresenter5.e == null || viewScalingProxyPresenter5.f == null) {
            viewScalingProxyPresenter5.e = C2387591IRu.LIZIZ(viewScalingProxyPresenter5.d, viewA0, (View) objectRef.element, viewScalingProxyPresenter5.X());
            viewScalingProxyPresenter5.f = C2387591IRu.LIZIZ(viewScalingProxyPresenter5.d, viewA0, (View) objectRef.element, viewScalingProxyPresenter5.X());
            AbstractC2396701IlF abstractC2396701IlF = viewScalingProxyPresenter5.e;
            if (abstractC2396701IlF != null) {
                abstractC2396701IlF.LJIIIIZZ(viewScalingProxyPresenter5.videoItemParams);
            }
            AbstractC2396701IlF abstractC2396701IlF2 = viewScalingProxyPresenter5.f;
            if (abstractC2396701IlF2 != null) {
                abstractC2396701IlF2.LJIIIIZZ(viewScalingProxyPresenter5.videoItemParams);
            }
        }
        if (viewScalingProxyPresenter5.g == null) {
            AbstractC2396701IlF abstractC2396701IlFLIZIZ = C2387591IRu.LIZIZ(viewScalingProxyPresenter5.d, viewA0, (View) objectRef.element, viewScalingProxyPresenter5.X());
            viewScalingProxyPresenter5.g = abstractC2396701IlFLIZIZ;
            abstractC2396701IlFLIZIZ.LJIIIIZZ(viewScalingProxyPresenter5.videoItemParams);
        }
        AbstractC2396701IlF abstractC2396701IlF3 = viewScalingProxyPresenter5.e;
        if (abstractC2396701IlF3 != null) {
            abstractC2396701IlF3.LJIJJ = C21588619Ub.LIZ(c21588719Uc4);
        }
        AbstractC2396701IlF abstractC2396701IlF4 = viewScalingProxyPresenter5.f;
        if (abstractC2396701IlF4 != null) {
            abstractC2396701IlF4.LJIJJ = C21588619Ub.LIZ(c21588719Uc4);
        }
        AbstractC2396701IlF abstractC2396701IlF5 = viewScalingProxyPresenter5.g;
        if (abstractC2396701IlF5 != null) {
            abstractC2396701IlF5.LJIJJ = C21588619Ub.LIZ(c21588719Uc4);
        }
        AbstractC2396701IlF abstractC2396701IlF6 = viewScalingProxyPresenter5.e;
        if (abstractC2396701IlF6 != null) {
            c21588719Uc = abstractC2396701IlF6.LJIJJ;
        } else {
            c21588719Uc = null;
        }
        Intrinsics.checkNotNull(c21588719Uc);
        C19VW c19vw2 = new C19VW(viewScalingProxyPresenter5.i, viewScalingProxyPresenter5.j, viewScalingProxyPresenter5.f9954m, viewA0);
        c21588719Uc.getClass();
        c21588719Uc.LJIJ = c19vw2;
        AbstractC2396701IlF abstractC2396701IlF7 = viewScalingProxyPresenter5.e;
        if (abstractC2396701IlF7 != null) {
            c21588719Uc2 = abstractC2396701IlF7.LJIJJ;
        } else {
            c21588719Uc2 = null;
        }
        Intrinsics.checkNotNull(c21588719Uc2);
        C21590519Uu c21590519Uu = new C21590519Uu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewScalingProxyPresenter5.n, viewScalingProxyPresenter5.o, viewScalingProxyPresenter5.p, viewScalingProxyPresenter5.q, viewScalingProxyPresenter5.r);
        c21588719Uc2.getClass();
        c21588719Uc2.LJIJI = c21590519Uu;
        Aweme aweme5 = viewScalingProxyPresenter5.h;
        if (aweme5 != null) {
            aid4 = aweme5.getAid();
        } else {
            aid4 = null;
        }
        C19MZ.LIZ(aid4, "scaleView = " + viewA0 + ", originVideoWidth = " + viewScalingProxyPresenter5.i + ", originVideoHeight = " + viewScalingProxyPresenter5.j + ", originTopMargin = " + viewScalingProxyPresenter5.f9954m);
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams3 = viewScalingProxyPresenter5.videoItemParams;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        if (anonymousClass1454.LJIIJJI(viewScalingProxyPresenter5.h, eventType)) {
            C21588719Uc c21588719UcLIZ = C21588619Ub.LIZ(c21588719Uc4);
            C19VW c19vw3 = new C19VW(viewScalingProxyPresenter5.i, viewScalingProxyPresenter5.j, viewScalingProxyPresenter5.f9954m, viewA0);
            c21588719UcLIZ.getClass();
            c21588719UcLIZ.LJIJ = c19vw3;
            c21588719UcLIZ.LJIJI = new C21590519Uu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewScalingProxyPresenter5.n, viewScalingProxyPresenter5.o, viewScalingProxyPresenter5.p, viewScalingProxyPresenter5.q, viewScalingProxyPresenter5.r);
            viewScalingProxyPresenter5.I = c21588719UcLIZ;
            viewScalingProxyPresenter5.Y();
        }
        AbstractC2396701IlF abstractC2396701IlF8 = viewScalingProxyPresenter5.e;
        if (abstractC2396701IlF8 != null) {
            C21588719Uc c21588719Uc7 = abstractC2396701IlF8.LJIJJ;
            Intrinsics.checkNotNull(c21588719Uc7);
            abstractC2396701IlF8.LIZIZ(c21588719Uc7);
        }
        AbstractC2396701IlF abstractC2396701IlF9 = viewScalingProxyPresenter5.f;
        if (abstractC2396701IlF9 != null) {
            c21588719Uc3 = abstractC2396701IlF9.LJIJJ;
        } else {
            c21588719Uc3 = null;
        }
        Intrinsics.checkNotNull(c21588719Uc3);
        C19VW c19vw4 = new C19VW(viewScalingProxyPresenter5.i, viewScalingProxyPresenter5.j, viewScalingProxyPresenter5.f9954m, viewScalingProxyPresenter5.s);
        c21588719Uc3.getClass();
        c21588719Uc3.LJIJ = c19vw4;
        AbstractC2396701IlF abstractC2396701IlF10 = viewScalingProxyPresenter5.f;
        if (abstractC2396701IlF10 != null) {
            C21588719Uc c21588719Uc8 = abstractC2396701IlF10.LJIJJ;
            Intrinsics.checkNotNull(c21588719Uc8);
            abstractC2396701IlF10.LIZIZ(c21588719Uc8);
        }
        AbstractC2396701IlF abstractC2396701IlF11 = viewScalingProxyPresenter5.g;
        if (abstractC2396701IlF11 != null) {
            c21588719Uc5 = abstractC2396701IlF11.LJIJJ;
        }
        Intrinsics.checkNotNull(c21588719Uc5);
        C19VW c19vw5 = new C19VW(viewScalingProxyPresenter5.i, viewScalingProxyPresenter5.j, viewScalingProxyPresenter5.f9954m, viewScalingProxyPresenter5.f9955t);
        c21588719Uc5.getClass();
        c21588719Uc5.LJIJ = c19vw5;
        AbstractC2396701IlF abstractC2396701IlF12 = viewScalingProxyPresenter5.g;
        if (abstractC2396701IlF12 == null) {
            return;
        }
        C21588719Uc c21588719Uc9 = abstractC2396701IlF12.LJIJJ;
        Intrinsics.checkNotNull(c21588719Uc9);
        abstractC2396701IlF12.LIZIZ(c21588719Uc9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS100S0200000_53(Object obj, ViewScalingProxyPresenter viewScalingProxyPresenter, Ref.ObjectRef<View> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = viewScalingProxyPresenter;
    }
}
