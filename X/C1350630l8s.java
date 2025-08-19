package X;

import Y.AObserverS258S0100000_28;
import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.model.ShareRightButtonData;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.spi.ShareFissionFeedDefaultServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350630l8s extends C1348700l5l {
    public final C1350620l8r u = new InterfaceC1350650l8u() { // from class: X.0l8r
        @Override // X.InterfaceC1350650l8u
        public boolean interceptClick(View view) {
            return false;
        }

        @Override // X.InterfaceC1350650l8u
        public boolean interceptLongClick(View view) {
            return false;
        }

        @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC1350650l8u
        public void onClick() {
            try {
                if (this.LIZ.isQContextInitialized()) {
                    IShareFissionFeedService iShareFissionFeedServiceLIZ = ShareFissionFeedDefaultServiceImpl.LIZ();
                    FragmentActivity fragmentActivityActivity = this.LIZ.getQContext().activity();
                    String eventType = this.LIZ.g.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    if (iShareFissionFeedServiceLIZ.isInShareFissionFeedPage(fragmentActivityActivity, eventType) && iShareFissionFeedServiceLIZ.isMatchShareFissionRule()) {
                        iShareFissionFeedServiceLIZ.shareVideo(this.LIZ.getQContext().activity(), "button");
                        iShareFissionFeedServiceLIZ.mobRightShareButtonClick();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha7.dec12.FeedShareFissionBizPresenter$shareExtendEvent$1", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("ShareFission", "shareExtendEvent onClick error");
            }
        }
    };

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null) {
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1350650l8u.class, this.u);
        }
    }

    public final void LJJJJ() {
        C1350640l8t c1350640l8tLLJI;
        ViewGroup viewGroupShareFissionAwardTextContainer;
        C1350640l8t c1350640l8tLLJI2;
        DuxImageView duxImageViewShareFissionRightShareButtonShareIcon;
        C1350640l8t c1350640l8tLLJI3;
        DuxImageView duxImageViewShareFissionRightShareButtonRedPacketIcon;
        C1350640l8t c1350640l8tLLJI4;
        RemoteImageView remoteImageViewImage;
        C1350640l8t c1350640l8tLLJI5;
        C1350640l8t c1350640l8tLLJI6;
        ViewStub viewStubShareFissionStub;
        C19ZV c19zvLJJJIL = LJJJIL(this.g);
        ViewGroup viewGroupShareFissionRightShareButtonContainer = null;
        if (c19zvLJJJIL != null && (c1350640l8tLLJI6 = c19zvLJJJIL.LLJI()) != null && (viewStubShareFissionStub = c1350640l8tLLJI6.shareFissionStub()) != null) {
            viewStubShareFissionStub.inflate();
        }
        C19ZV c19zvLJJJIL2 = LJJJIL(this.g);
        if (c19zvLJJJIL2 != null && (c1350640l8tLLJI5 = c19zvLJJJIL2.LLJI()) != null) {
            viewGroupShareFissionRightShareButtonContainer = c1350640l8tLLJI5.shareFissionRightShareButtonContainer();
        }
        if (viewGroupShareFissionRightShareButtonContainer != null) {
            viewGroupShareFissionRightShareButtonContainer.setVisibility(8);
        }
        C19ZV c19zvLJJJIL3 = LJJJIL(this.g);
        if (c19zvLJJJIL3 != null && (c1350640l8tLLJI4 = c19zvLJJJIL3.LLJI()) != null && (remoteImageViewImage = c1350640l8tLLJI4.image()) != null) {
            remoteImageViewImage.setVisibility(0);
        }
        C19ZV c19zvLJJJIL4 = LJJJIL(this.g);
        if (c19zvLJJJIL4 != null && (c1350640l8tLLJI3 = c19zvLJJJIL4.LLJI()) != null && (duxImageViewShareFissionRightShareButtonRedPacketIcon = c1350640l8tLLJI3.shareFissionRightShareButtonRedPacketIcon()) != null) {
            duxImageViewShareFissionRightShareButtonRedPacketIcon.setVisibility(8);
        }
        C19ZV c19zvLJJJIL5 = LJJJIL(this.g);
        if (c19zvLJJJIL5 != null && (c1350640l8tLLJI2 = c19zvLJJJIL5.LLJI()) != null && (duxImageViewShareFissionRightShareButtonShareIcon = c1350640l8tLLJI2.shareFissionRightShareButtonShareIcon()) != null) {
            duxImageViewShareFissionRightShareButtonShareIcon.setScaleX(1.0f);
            duxImageViewShareFissionRightShareButtonShareIcon.setScaleY(1.0f);
            duxImageViewShareFissionRightShareButtonShareIcon.setVisibility(8);
        }
        C19ZV c19zvLJJJIL6 = LJJJIL(this.g);
        if (c19zvLJJJIL6 != null && (c1350640l8tLLJI = c19zvLJJJIL6.LLJI()) != null && (viewGroupShareFissionAwardTextContainer = c1350640l8tLLJI.shareFissionAwardTextContainer()) != null) {
            viewGroupShareFissionAwardTextContainer.setVisibility(8);
        }
    }

    public final C19ZV LJJJIL(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) == null) {
            return null;
        }
        return (C19ZV) interfaceC1669210tQiLIZ.getAbility(C19ZV.class);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QLiveData<ShareRightButtonData> qLiveDataProvideShareRightButtonLiveData;
        IShareFissionFeedService iShareFissionFeedServiceLIZ = ShareFissionFeedDefaultServiceImpl.LIZ();
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        String eventType = this.g.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (iShareFissionFeedServiceLIZ.isInShareFissionFeedPage(fragmentActivityActivity, eventType) && (qLiveDataProvideShareRightButtonLiveData = iShareFissionFeedServiceLIZ.provideShareRightButtonLiveData(getQContext().activity())) != null) {
            qLiveDataProvideShareRightButtonLiveData.observe(getQContext().lifecycleOwner(), new AObserverS258S0100000_28(this, 31), false);
        }
    }

    public final void LJJJJIZL(ShareRightButtonData shareRightButtonData) {
        IShareFissionFeedService iShareFissionFeedServiceLIZ = ShareFissionFeedDefaultServiceImpl.LIZ();
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        String eventType = this.g.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (iShareFissionFeedServiceLIZ.isInShareFissionFeedPage(fragmentActivityActivity, eventType)) {
            if (shareRightButtonData != null) {
                try {
                    if (shareRightButtonData.LIZIZ) {
                        Intrinsics.checkNotNull(iShareFissionFeedServiceLIZ);
                        LJJJJI(iShareFissionFeedServiceLIZ, shareRightButtonData);
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha7.dec12.fee270", "trsshfissty", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("view stub inflate fail, t=");
                    sb.append(th);
                    ALog.i("ShareFission", StringBuilderCache.release(sb));
                    return;
                }
            }
            LJJJJ();
        }
    }

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        super.mustBind(qModel, qUIManager);
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null) {
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1350650l8u.class, this.u);
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        ShareRightButtonData value;
        IShareFissionFeedService iShareFissionFeedServiceLIZ = ShareFissionFeedDefaultServiceImpl.LIZ();
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        String eventType = this.g.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (iShareFissionFeedServiceLIZ.isInShareFissionFeedPage(fragmentActivityActivity, eventType)) {
            QLiveData<ShareRightButtonData> qLiveDataProvideShareRightButtonLiveData = iShareFissionFeedServiceLIZ.provideShareRightButtonLiveData(getQContext().activity());
            if (qLiveDataProvideShareRightButtonLiveData != null) {
                value = qLiveDataProvideShareRightButtonLiveData.getValue();
            } else {
                value = null;
            }
            LJJJJIZL(value);
            iShareFissionFeedServiceLIZ.mobSharePanelShow(getQContext().activity());
        }
    }

    public final void LJJJJI(IShareFissionFeedService iShareFissionFeedService, ShareRightButtonData shareRightButtonData) {
        RemoteImageView remoteImageViewImage;
        ViewGroup viewGroupShareFissionRightShareButtonContainer;
        DuxImageView duxImageViewShareFissionRightShareButtonRedPacketIcon;
        C1350640l8t c1350640l8tLLJI;
        DuxTextView duxTextViewShareFissionAwardText;
        C1350640l8t c1350640l8tLLJI2;
        ViewGroup viewGroupShareFissionAwardTextContainer;
        C1350640l8t c1350640l8tLLJI3;
        C1350640l8t c1350640l8tLLJI4;
        C1350640l8t c1350640l8tLLJI5;
        C1350640l8t c1350640l8tLLJI6;
        C1350640l8t c1350640l8tLLJI7;
        ViewStub viewStubShareFissionStub;
        if (iShareFissionFeedService.isFeedShareDecoupleOptEnable()) {
            CrashlyticsWrapper.log(3, "FeedSharePresenter_Fission", "showShareFissionIcon is rejected");
            return;
        }
        C19ZV c19zvLJJJIL = LJJJIL(this.g);
        DuxImageView duxImageViewShareFissionRightShareButtonShareIcon = null;
        if (c19zvLJJJIL != null && (c1350640l8tLLJI7 = c19zvLJJJIL.LLJI()) != null && (viewStubShareFissionStub = c1350640l8tLLJI7.shareFissionStub()) != null) {
            viewStubShareFissionStub.inflate();
        }
        C19ZV c19zvLJJJIL2 = LJJJIL(this.g);
        if (c19zvLJJJIL2 != null && (c1350640l8tLLJI6 = c19zvLJJJIL2.LLJI()) != null) {
            remoteImageViewImage = c1350640l8tLLJI6.image();
        } else {
            remoteImageViewImage = null;
        }
        if (remoteImageViewImage != null) {
            remoteImageViewImage.setVisibility(8);
        }
        C19ZV c19zvLJJJIL3 = LJJJIL(this.g);
        if (c19zvLJJJIL3 != null && (c1350640l8tLLJI5 = c19zvLJJJIL3.LLJI()) != null) {
            viewGroupShareFissionRightShareButtonContainer = c1350640l8tLLJI5.shareFissionRightShareButtonContainer();
        } else {
            viewGroupShareFissionRightShareButtonContainer = null;
        }
        if (viewGroupShareFissionRightShareButtonContainer != null) {
            viewGroupShareFissionRightShareButtonContainer.setVisibility(0);
        }
        C19ZV c19zvLJJJIL4 = LJJJIL(this.g);
        if (c19zvLJJJIL4 != null && (c1350640l8tLLJI4 = c19zvLJJJIL4.LLJI()) != null) {
            duxImageViewShareFissionRightShareButtonRedPacketIcon = c1350640l8tLLJI4.shareFissionRightShareButtonRedPacketIcon();
        } else {
            duxImageViewShareFissionRightShareButtonRedPacketIcon = null;
        }
        C19ZV c19zvLJJJIL5 = LJJJIL(this.g);
        if (c19zvLJJJIL5 != null && (c1350640l8tLLJI3 = c19zvLJJJIL5.LLJI()) != null) {
            duxImageViewShareFissionRightShareButtonShareIcon = c1350640l8tLLJI3.shareFissionRightShareButtonShareIcon();
        }
        if (duxImageViewShareFissionRightShareButtonRedPacketIcon != null && duxImageViewShareFissionRightShareButtonShareIcon != null) {
            if (shareRightButtonData.LIZJ == ShareRightButtonData.IconType.RED_PACKET_ICON) {
                DuxImageView duxImageView = duxImageViewShareFissionRightShareButtonShareIcon;
                duxImageViewShareFissionRightShareButtonShareIcon = duxImageViewShareFissionRightShareButtonRedPacketIcon;
                duxImageViewShareFissionRightShareButtonRedPacketIcon = duxImageView;
            }
            Animator animatorProvideShareRightIconSwitchAnimator = iShareFissionFeedService.provideShareRightIconSwitchAnimator(duxImageViewShareFissionRightShareButtonRedPacketIcon, duxImageViewShareFissionRightShareButtonShareIcon);
            if (duxImageViewShareFissionRightShareButtonShareIcon.getVisibility() != 0 && ((duxImageViewShareFissionRightShareButtonShareIcon.getVisibility() != 8 || duxImageViewShareFissionRightShareButtonRedPacketIcon.getVisibility() != 8) && animatorProvideShareRightIconSwitchAnimator != null)) {
                animatorProvideShareRightIconSwitchAnimator.start();
            } else {
                duxImageViewShareFissionRightShareButtonShareIcon.setVisibility(0);
                duxImageViewShareFissionRightShareButtonRedPacketIcon.setVisibility(8);
                duxImageViewShareFissionRightShareButtonShareIcon.setScaleX(1.0f);
                duxImageViewShareFissionRightShareButtonShareIcon.setScaleY(1.0f);
            }
        }
        C19ZV c19zvLJJJIL6 = LJJJIL(this.g);
        if (c19zvLJJJIL6 != null && (c1350640l8tLLJI2 = c19zvLJJJIL6.LLJI()) != null && (viewGroupShareFissionAwardTextContainer = c1350640l8tLLJI2.shareFissionAwardTextContainer()) != null) {
            viewGroupShareFissionAwardTextContainer.setVisibility(0);
        }
        C19ZV c19zvLJJJIL7 = LJJJIL(this.g);
        if (c19zvLJJJIL7 != null && (c1350640l8tLLJI = c19zvLJJJIL7.LLJI()) != null && (duxTextViewShareFissionAwardText = c1350640l8tLLJI.shareFissionAwardText()) != null) {
            duxTextViewShareFissionAwardText.setText(shareRightButtonData.LIZ);
        }
    }
}
