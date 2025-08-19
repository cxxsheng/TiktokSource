package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayExperiment;
import com.ss.android.ugc.aweme.payment.experiment.LongVideoPlusAdsBtnStyleExp;
import com.ss.android.ugc.aweme.payment.experiment.SeriesAutoUnlockExperiment;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.ugc.aweme.AdChargePassiveUnlockConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u1C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691830u1C {
    public static final /* synthetic */ C1691830u1C LIZ = new C1691830u1C();

    public static IBottomActionDelegate.IBottomActionDelegateType LIZ(VideoItemParams videoItemParams) {
        AdChargePassiveUnlockConfig adChargePassiveUnlockConfig;
        BaseListFragmentPanel baseListFragmentPanel;
        String str;
        InterfaceC202373140i adapter;
        InterfaceC202373140i adapter2;
        List<Aweme> items;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (C1692470u2E.LJII(videoItemParams.getAweme())) {
            if (PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme())) {
                return IBottomActionDelegate.IBottomActionDelegateType.NONE;
            }
            if (C1692470u2E.LIZIZ(videoItemParams.getAweme())) {
                return IBottomActionDelegate.IBottomActionDelegateType.NONE;
            }
            if (LongVideoPlusAdsBtnStyleExp.LIZ() > 0) {
                return IBottomActionDelegate.IBottomActionDelegateType.LVIDEO;
            }
            return IBottomActionDelegate.IBottomActionDelegateType.NONE;
        }
        Aweme aweme2 = videoItemParams.getAweme();
        int iIndexOf = 0;
        if (aweme2 != null && C1693080u3D.LJIIJJI(aweme2) && (aweme = videoItemParams.getAweme()) != null && C1693080u3D.LJIILIIL(aweme)) {
            if (PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme())) {
                return IBottomActionDelegate.IBottomActionDelegateType.NONE;
            }
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 != null && C1693080u3D.LJII(aweme3)) {
                return IBottomActionDelegate.IBottomActionDelegateType.NONE;
            }
            return IBottomActionDelegate.IBottomActionDelegateType.LVIDEO_VIP;
        }
        if (IAAWithStandByPaidWayExperiment.LIZ() && C1692470u2E.LIZJ(videoItemParams.getAweme()) && !C1693080u3D.LJIILL(videoItemParams.getAweme())) {
            return IBottomActionDelegate.IBottomActionDelegateType.IAA_WITH_STANDBY_MODE;
        }
        Aweme aweme4 = videoItemParams.getAweme();
        if (C1693080u3D.LJIILJJIL(aweme4) && !C1693090u3E.LJIJJLI(aweme4)) {
            return IBottomActionDelegate.IBottomActionDelegateType.PLAY_AHEAD;
        }
        if (C1692470u2E.LJFF(videoItemParams.getAweme()) && C1690800tzX.LIZIZ(videoItemParams.getAweme())) {
            return IBottomActionDelegate.IBottomActionDelegateType.SERIES_VIP_WITH_IAA;
        }
        if (!C1692470u2E.LJ(videoItemParams.getAweme()) && C1690800tzX.LIZIZ(videoItemParams.getAweme())) {
            return IBottomActionDelegate.IBottomActionDelegateType.SERIES_VIP;
        }
        if (C1692470u2E.LJFF(videoItemParams.getAweme()) && !C1693080u3D.LJIILL(videoItemParams.getAweme())) {
            return IBottomActionDelegate.IBottomActionDelegateType.IAA;
        }
        if (SeriesAutoUnlockExperiment.LIZ() && (adChargePassiveUnlockConfig = videoItemParams.getAweme().adChargePassiveUnlockConfig) != null && adChargePassiveUnlockConfig.broadcastBtnConfig != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 instanceof BaseListFragmentPanel) {
                baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6;
                if (baseListFragmentPanel != null && (adapter2 = baseListFragmentPanel.getAdapter()) != null && (items = adapter2.getItems()) != null) {
                    iIndexOf = items.indexOf(videoItemParams.getAweme());
                }
            } else {
                baseListFragmentPanel = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (baseListFragmentPanel != null && (adapter = baseListFragmentPanel.getAdapter()) != null && adapter.getItem(iIndexOf + 1) != null) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("has_next_aweme", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_auto_unlock_next", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate", "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate$Companion", "checkInstanceType", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)Lcom/ss/android/ugc/aweme/payment/adcharge/bottomaction/IBottomActionDelegate$IBottomActionDelegateType;", "0");
            return IBottomActionDelegate.IBottomActionDelegateType.AUTO_UNLOCK_NEXT;
        }
        return IBottomActionDelegate.IBottomActionDelegateType.NONE;
    }
}
