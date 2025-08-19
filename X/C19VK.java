package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.impl.DetailPagePanelFragmentV2;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.fragment.DetailPagePausePanelFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.visual_speech.config.VisualSpeechConfig;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechContainerFragment;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19VK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19VK {
    @JvmStatic
    public static final boolean LIZJ(FragmentActivity activity) {
        VisualSpeechContainerFragment visualSpeechContainerFragment;
        if (!VisualSpeechConfig.LIZIZ() || !(activity instanceof FragmentActivity)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Fragment fragmentFindFragmentByTag = activity.getSupportFragmentManager().findFragmentByTag("VisualSpeechContainerFragment");
        if (!(fragmentFindFragmentByTag instanceof VisualSpeechContainerFragment) || (visualSpeechContainerFragment = (VisualSpeechContainerFragment) fragmentFindFragmentByTag) == null) {
            return false;
        }
        return visualSpeechContainerFragment.isShowing();
    }

    @JvmStatic
    public static final boolean LIZIZ(Activity activity) {
        DetailPagePausePanelFragment detailPagePausePanelFragment;
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Unit> qArchLiveData3;
        DetailPagePanelFragmentV2 detailPagePanelFragmentV2;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData4;
        QArchLiveData<Boolean> qArchLiveData5;
        QArchLiveData<Boolean> qArchLiveData6;
        QArchLiveData<Unit> qArchLiveData7;
        VisualSpeechContainerFragment visualSpeechContainerFragment;
        if (!(activity instanceof FragmentActivity)) {
            return false;
        }
        if (VisualSpeechConfig.LIZIZ()) {
            FragmentActivity activity2 = (FragmentActivity) activity;
            Intrinsics.checkNotNullParameter(activity2, "activity");
            Fragment fragmentFindFragmentByTag = activity2.getSupportFragmentManager().findFragmentByTag("VisualSpeechContainerFragment");
            if ((fragmentFindFragmentByTag instanceof VisualSpeechContainerFragment) && (visualSpeechContainerFragment = (VisualSpeechContainerFragment) fragmentFindFragmentByTag) != null && visualSpeechContainerFragment.isShowing()) {
                visualSpeechContainerFragment.vV("return_button", true);
                C19VL.LIZIZ("VisualSpeechContainerFragment", "interceptActivityBackPress", true);
                return true;
            }
        }
        if (DetailPagePanelConfig.LIZIZ()) {
            FragmentActivity activity3 = (FragmentActivity) activity;
            Intrinsics.checkNotNullParameter(activity3, "activity");
            Fragment fragmentFindFragmentByTag2 = activity3.getSupportFragmentManager().findFragmentByTag("DetailPagePanelFragment");
            if ((fragmentFindFragmentByTag2 instanceof DetailPagePanelFragmentV2) && (detailPagePanelFragmentV2 = (DetailPagePanelFragmentV2) fragmentFindFragmentByTag2) != null && detailPagePanelFragmentV2.isShowing()) {
                DetailPagePanelViewModel detailPagePanelViewModelAV = detailPagePanelFragmentV2.AV();
                if (detailPagePanelViewModelAV != null && (qArchLiveData7 = detailPagePanelViewModelAV.s) != null) {
                    qArchLiveData7.setValue(Unit.INSTANCE);
                }
                DetailPagePanelViewModel detailPagePanelViewModelAV2 = detailPagePanelFragmentV2.AV();
                if (detailPagePanelViewModelAV2 != null && (qArchLiveData5 = detailPagePanelViewModelAV2.f9848t) != null && Intrinsics.areEqual(qArchLiveData5.getValue(), Boolean.TRUE)) {
                    DetailPagePanelViewModel detailPagePanelViewModelAV3 = detailPagePanelFragmentV2.AV();
                    if (detailPagePanelViewModelAV3 != null && (qArchLiveData6 = detailPagePanelViewModelAV3.f9848t) != null) {
                        qArchLiveData6.setValue(Boolean.FALSE);
                    }
                } else {
                    DetailPagePanelViewModel detailPagePanelViewModelAV4 = detailPagePanelFragmentV2.AV();
                    if (detailPagePanelViewModelAV4 != null && (qArchLiveData4 = detailPagePanelViewModelAV4.a) != null) {
                        qArchLiveData4.setValue(TuplesKt.to("click_return", Boolean.TRUE));
                        return true;
                    }
                }
            } else if (DetailPagePanelProxy.LJI()) {
                Fragment fragmentFindFragmentByTag3 = activity3.getSupportFragmentManager().findFragmentByTag("DetailPagePausePanelFragment");
                if ((fragmentFindFragmentByTag3 instanceof DetailPagePausePanelFragment) && (detailPagePausePanelFragment = (DetailPagePausePanelFragment) fragmentFindFragmentByTag3) != null && detailPagePausePanelFragment.isExpanded()) {
                    DetailPagePanelViewModel detailPagePanelViewModelUV = detailPagePausePanelFragment.uV();
                    if (detailPagePanelViewModelUV != null && (qArchLiveData3 = detailPagePanelViewModelUV.s) != null) {
                        qArchLiveData3.setValue(Unit.INSTANCE);
                    }
                    DetailPagePanelViewModel detailPagePanelViewModelUV2 = detailPagePausePanelFragment.uV();
                    if (detailPagePanelViewModelUV2 != null && (qArchLiveData = detailPagePanelViewModelUV2.f9848t) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                        DetailPagePanelViewModel detailPagePanelViewModelUV3 = detailPagePausePanelFragment.uV();
                        if (detailPagePanelViewModelUV3 != null && (qArchLiveData2 = detailPagePanelViewModelUV3.f9848t) != null) {
                            qArchLiveData2.setValue(Boolean.FALSE);
                            return true;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, String str) {
        MainArchCommon mainArchCommon;
        if (aweme == null) {
            return false;
        }
        C1IWX c1iwx = VisualSpeechConfig.LIZ;
        if (!((Boolean) VisualSpeechConfig.LJ.getValue()).booleanValue()) {
            return false;
        }
        if ((Intrinsics.areEqual(str, "general_search") || (mainArchCommon = aweme.mainArchCommon) == null || !mainArchCommon.hasTranscribe) && (!Intrinsics.areEqual(str, "general_search") || !C863280Xn1.LIZ || aweme.videoFullText == null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(int i, Context context, Aweme aweme, Integer num, String str, String clickMethod, String str2) {
        FragmentActivity fragmentActivity;
        IFeedViewHolder curViewHolder;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        if (aweme == null) {
            return false;
        }
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
                return false;
            }
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(fragmentActivity);
            return false;
        }
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C1090930eO0.LIZJ(fragmentActivity);
        if ((baseListFragmentPanelLIZJ instanceof BaseListFragmentPanel) && baseListFragmentPanelLIZJ != null && (curViewHolder = baseListFragmentPanelLIZJ.getCurViewHolder()) != null && (videoItemParams = curViewHolder.getVideoItemParams()) != null) {
            C19VI c19vi = new C19VI(videoItemParams);
            c19vi.LJJLIIIJJI(videoItemParams.getAweme());
            c19vi.LJLIIIL(videoItemParams.getEventType());
            c19vi.LJLL(videoItemParams.getPageType());
            c19vi.LJLLL(videoItemParams.LJJIJIIJIL());
            c19vi.LJJZZIII(videoItemParams.LJIJI());
            c19vi.LJJLIIIJJIZ(videoItemParams.LJI());
            c19vi.mFeedContext = videoItemParams.mFeedContext;
            c19vi.LJLILLLLZI(videoItemParams.LJJ());
            c19vi.mOnInternalEventListener = videoItemParams.mOnInternalEventListener;
            c19vi.feedItemFragment = videoItemParams.feedItemFragment;
            c19vi.fragment = videoItemParams.fragment;
            c19vi.mDataCenter = videoItemParams.mDataCenter;
            c19vi.f4514m = c19vi.getAweme().videoFullText;
            c19vi.n = c19vi.getAweme().videoAbstract;
            c19vi.f = clickMethod;
            c19vi.d = System.currentTimeMillis();
            c19vi.l = i;
            c19vi.o = num;
            c19vi.p = str2;
            if (!Intrinsics.areEqual(c19vi.b.getEventType(), "general_search")) {
                VisualSpeechRepository visualSpeechRepository = VisualSpeechRepository.LIZ;
                VisualSpeechRepository.LIZ(c19vi, null);
            }
            VisualSpeechContainerFragment visualSpeechContainerFragment = new VisualSpeechContainerFragment();
            visualSpeechContainerFragment.c = c19vi;
            c19vi.a = visualSpeechContainerFragment;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            ViewGroup viewGroup = (ViewGroup) fragmentActivity.findViewById(R.id.content);
            Pair<Integer, Integer> pairLJL = CommentServiceImpl.LLLL().LJL();
            int childCount = viewGroup.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() == pairLJL.getFirst().intValue() || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() == pairLJL.getSecond().intValue())) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.er6) == null) {
                FrameLayout frameLayout = new FrameLayout(fragmentActivity);
                frameLayout.setId(com.ss.android.ugc.aweme.R.id.er6);
                SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechContainerFragment$Companion.start()");
                frameLayout.setEnabled(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.MarginLayoutParams(-1, -1));
                viewGroup.addView(frameLayout, i2);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(com.ss.android.ugc.aweme.R.id.er6, visualSpeechContainerFragment, "VisualSpeechContainerFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            if (!Intrinsics.areEqual(clickMethod, "auto_open_detail_page")) {
                VisualSpeechTracker.LIZLLL(aweme, str, clickMethod);
            }
            VisualSpeechTracker.LIZ(aweme, str, clickMethod);
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vh or vip are null, activity: ");
        sb.append(fragmentActivity);
        sb.append(", enterFrom: ");
        sb.append(str);
        String e = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(e, "e");
        ALog.e("VisualSpeechLogger", e);
        return false;
    }
}
