package com.bytedance.android.livesdk.drawer;

import X.AbstractC212611182c;
import X.C071K;
import X.C071L;
import X.C07FE;
import X.C0B3B;
import X.C0B3I;
import X.C0BIY;
import X.C1127904Mo;
import X.C1438100nPx;
import X.C1503405np;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1956807el;
import X.C1ELD;
import X.C1ELM;
import X.C212604181v;
import X.C2359291HGy;
import X.C286060B2z;
import X.C286110B3e;
import X.C676202dh;
import X.InterfaceC285760B1v;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS136S0100000_49;
import Y.AObjectS184S0100000_49;
import Y.ARunnableS385S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LivePadAdaptMultiWin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.BaseDialogFragment;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.drawer.LiveDrawerLayout;
import com.bytedance.android.livesdk.drawer.history.LiveHistoryFragment;
import com.bytedance.android.livesdk.drawer.history.LiveHistoryLynxFragment;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveWindowController;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LiveDrawerDialog extends BaseDialogFragment implements IVideoFloatManager.AutoFloatEnable, C07FE {
    public static boolean statusBarAdaptForDouyin;
    public RelativeLayout chosenTabBackground;
    public DouyinLoadingLayout dmtLoadingLayout;
    public ViewGroup feedContainer;
    public Boolean hasShowPopGuide;
    public boolean isInMultiWin;
    public View mBackView;
    public ImageView mBarImageVIew;
    public View mBarView;
    public ViewGroup mCloseDrawerArea;
    public Fragment mCurrentFragment;
    public DataCenter mDataCenter;
    public View mDrawerBottomShadow;
    public HSImageView mDrawerCustomBackground;
    public Bundle mDrawerFeedArgs;
    public LiveDrawerLayout mDrawerLayout;
    public DrawerLayout.DrawerListener mDrawerListener;
    public View mDrawerShadow;
    public View mDrawerTopShadow;
    public ViewGroup mHistoryContainer;
    public Fragment mHistoryFragment;
    public View mHistoryYellowPoint;
    public View mIndicatorView;
    public List<DrawerLayout.DrawerListener> mListeners;
    public Boolean mOpenHistory;
    public Boolean mOpenSearch;
    public Observer<KVData> mOrientationObserver;
    public ViewGroup mPanelContainer;
    public Fragment mPanelFragment;
    public TextView mPanelTopTitle;
    public View mRootView;
    public Fragment mSearchFragment;
    public RelativeLayout mSearchInputContainer;
    public C286060B2z mSingleDrawViewModel;
    public ViewGroup mTopBarContainer;
    public TextView mTopBarTitle;
    public View mTopBarView;
    public C1438100nPx popGuide;
    public Keva keva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("draw_history", 0);
    public boolean clickClose = false;
    public boolean drawerClosed = false;
    public int foldScreenType = -1;
    public float mPanelContainerPadding = 50.0f;

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public String getRequestPage() {
        return "toplive";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public void finish() {
        onBackPressed();
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return C1621630sBy.LIZJ(375.0f);
    }

    public void feedEnd() {
        DouyinLoadingLayout douyinLoadingLayout = this.dmtLoadingLayout;
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissWhenEnterMultiWinMode$1() {
        try {
            dismissAllowingStateLoss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.liv593", "lam114whenmulwin1mod12", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ALogger.e("LiveDrawerDialog", e);
        }
    }

    public void dismissPopGuide() {
        ActivityResultCaller activityResultCaller = this.mPanelFragment;
        if (activityResultCaller instanceof C1ELM) {
            ((C1ELM) activityResultCaller).dismissPopView();
            return;
        }
        C1438100nPx c1438100nPx = this.popGuide;
        if (c1438100nPx != null && c1438100nPx.LJII()) {
            this.popGuide.LIZLLL();
        }
    }

    public boolean isLandscapeScreen() {
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.LLFZ()) {
            return OrientationUtils.LJIIL();
        }
        if (!C286110B3e.LIZIZ()) {
            return false;
        }
        return OrientationUtils.LJIIL();
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment
    public boolean onBackPressed() {
        LiveDrawerLayout liveDrawerLayout = this.mDrawerLayout;
        if (liveDrawerLayout != null && ViewCompat.isAttachedToWindow(liveDrawerLayout) && this.mDrawerLayout.isDrawerOpen(8388613)) {
            this.clickClose = true;
            this.mDrawerLayout.closeDrawer(8388613);
            return true;
        }
        return false;
    }

    public LiveDrawerDialog() {
        Boolean bool = Boolean.FALSE;
        this.mOpenSearch = bool;
        this.mOpenHistory = bool;
        this.chosenTabBackground = null;
        this.mDrawerListener = new DrawerLayout.DrawerListener() { // from class: X.1EKy
            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerOpened(View view) {
                C07F3.LIZLLL().LIZ();
                IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
                this.LIZ.showHistoryPopGuide();
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerClosed(View view) {
                C07F3.LIZLLL().LJFF();
                try {
                    this.LIZ.dismissAllowingStateLoss();
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.LiveDrawerDialog$7", "odra5clo3", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    ALogger.e("LiveDrawerDialog", e);
                }
                IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
                this.LIZ.dismissPopGuide();
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerStateChanged(int i) {
                LiveDrawerLayout liveDrawerLayout;
                if (i == 0 && (liveDrawerLayout = this.LIZ.mDrawerLayout) != null && !liveDrawerLayout.isDrawerOpen(8388613)) {
                    this.LIZ.mDrawerLayout.closeDrawer(8388613);
                    try {
                        this.LIZ.dismissAllowingStateLoss();
                    } catch (IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.LiveDrawerDialog$7", "onDrawerStateChanged", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        ALogger.e("LiveDrawerDialog", e);
                    }
                }
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public final void onDrawerSlide(View view, float f) {
                this.LIZ.mDrawerShadow.setAlpha(f);
            }
        };
    }

    private void dismissWhenEnterMultiWinMode() {
        if (LivePadAdaptMultiWin.shouldAdapt() && this.isInMultiWin != LiveWindowController.isInMultiWindowMode(getContext())) {
            this.isInMultiWin = LiveWindowController.isInMultiWindowMode(getContext());
            View view = this.mRootView;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new ARunnableS385S0100000_49(this, 10));
            }
        }
    }

    private boolean isFullScreenDevice() {
        float fMax = Math.max(ScreenUtils.getScreenHeight() * 1.0f, ScreenUtils.getScreenWidth() * 1.0f);
        if (fMax / Math.min(r2, fMax) > 1.7777777777777777d) {
            return true;
        }
        return false;
    }

    private boolean matchFoldScreenMode() {
        if (!FoldScreenUtils.LJFF()) {
            return false;
        }
        Iterator<? extends String> it = C676202dh.LIZ.getValue().iterator();
        while (it.hasNext()) {
            if (it.next().equals(FoldScreenUtils.LIZLLL())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        Observer<KVData> observer;
        String str;
        if (isLandscapeScaleEnable()) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("LiveDrawerDialog");
        }
        super.dismissAllowingStateLoss();
        if (!this.drawerClosed) {
            if (this.clickClose) {
                str = "click";
            } else {
                str = "pull";
            }
            C1956807el.LIZ(str);
            this.drawerClosed = true;
            this.clickClose = false;
        }
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && (observer = this.mOrientationObserver) != null) {
            dataCenter.removeObserver("data_is_portrait", observer);
        }
    }

    public void enterHistory() {
        InterfaceC285760B1v interfaceC285760B1v;
        Fragment fragment = this.mHistoryFragment;
        if (fragment instanceof LiveHistoryFragment) {
            mobHistoryShow(true, 0, false);
            LiveHistoryFragment liveHistoryFragment = (LiveHistoryFragment) this.mHistoryFragment;
            if (!liveHistoryFragment.h && (interfaceC285760B1v = liveHistoryFragment.k) != null) {
                interfaceC285760B1v.LIZ(true);
                return;
            }
            return;
        }
        if (!(fragment instanceof LiveHistoryLynxFragment)) {
            return;
        }
        mobHistoryShow(true, 0, false);
        ((LiveHistoryLynxFragment) this.mHistoryFragment).enterHistory();
        dismissPopGuide();
    }

    public boolean isLandscapeScaleEnable() {
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (isLandscapeScreen() && roomContextVo1 != null && roomContextVo1.LLFZ() && VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnableLandscapeScale()) {
            return true;
        }
        return false;
    }

    private void hideDrawerShadow() {
        ObjectAnimator.ofFloat(this.mDrawerTopShadow, "translationY", 0.0f, r3.getLayoutParams().height * (-1.0f)).setDuration(200L).start();
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.mDrawerBottomShadow, "translationY", 0.0f, r3.getLayoutParams().height * 1.0f).setDuration(500L);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1ELL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.mDrawerTopShadow.setVisibility(8);
                this.a.mDrawerBottomShadow.setVisibility(8);
            }
        });
        duration.start();
    }

    public void showDrawerShadow() {
        this.mDrawerTopShadow.setVisibility(0);
        this.mDrawerBottomShadow.setVisibility(0);
        ObjectAnimator.ofFloat(this.mDrawerTopShadow, "translationY", r3.getLayoutParams().height * (-1.0f), 0.0f).setDuration(200L).start();
        ObjectAnimator.ofFloat(this.mDrawerBottomShadow, "translationY", r5.getLayoutParams().height * 1.0f, 0.0f).setDuration(200L).start();
    }

    private int updatePanelContainerWidth() {
        int screenWidth = (int) (UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), this.mPanelContainerPadding));
        if (matchFoldScreenMode()) {
            if (this.foldScreenType == 0) {
                screenWidth /= 2;
            }
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePanelContainerWidth: ");
            sb.append(screenWidth);
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIIJ("LiveDrawerDialog", strRelease);
        }
        ViewGroup viewGroup = this.mPanelContainer;
        if (viewGroup != null && screenWidth >= 0) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            RoomContext roomContextVo1 = RoomContext.vo1();
            if (roomContextVo1 != null && roomContextVo1.LLFZ() && roomContextVo1.Tn1()) {
                if (PadConfigUtils.LIZJ()) {
                    this.mBarView.setVisibility(8);
                    screenWidth = Math.min(C1621630sBy.LIZJ(366.0f), screenWidth);
                } else if (isLandscapeScreen()) {
                    this.mBarView.setVisibility(8);
                    screenWidth = C1621630sBy.LIZJ(375.0f);
                } else {
                    View view = this.mBarView;
                    if (view != null) {
                        view.setVisibility(4);
                    }
                }
            }
            layoutParams.width = screenWidth;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mPanelContainer, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.mCloseDrawerArea.getLayoutParams();
            layoutParams2.width = UIUtils.getScreenWidth(getContext()) - screenWidth;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mCloseDrawerArea, layoutParams2);
        }
        return screenWidth;
    }

    public void showHistoryPopGuide() {
        if (C0BIY.LIZ.getValue().LIZJ()) {
            return;
        }
        C0B3I c0b3i = C0B3I.LIZ;
        if (c0b3i.getValue() != null && c0b3i.getValue().LIZ()) {
            ActivityResultCaller activityResultCaller = this.mPanelFragment;
            if (activityResultCaller instanceof C1ELM) {
                ((C1ELM) activityResultCaller).rl();
                return;
            }
            Keva keva = this.keva;
            if (keva != null && keva.getBoolean("pop_guide", false)) {
                return;
            }
            this.keva.storeBoolean("pop_guide", true);
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3f1a, (ViewGroup) null);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
            if (textView != null && c0b3i.getValue() != null && !TextUtils.isEmpty(c0b3i.getValue().LIZIZ())) {
                textView.setText(c0b3i.getValue().LIZIZ());
            }
            C1438100nPx c1438100nPx = new C1438100nPx(getContext());
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 141.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 49.0f);
            c1438100nPx.d = viewInflate;
            c1438100nPx.e = 0;
            c1438100nPx.h = iDip2Px;
            c1438100nPx.i = iDip2Px2;
            c1438100nPx.f6901m = 50L;
            c1438100nPx.l = true;
            c1438100nPx.g = false;
            c1438100nPx.LIZ();
            this.popGuide = c1438100nPx;
            c1438100nPx.LJIIIIZZ(this.mHistoryContainer, 2, 4, 0, 0);
        }
    }

    public void disableDrawerSlide(boolean z) {
        LiveDrawerLayout liveDrawerLayout = this.mDrawerLayout;
        if (liveDrawerLayout != null && ViewCompat.isAttachedToWindow(liveDrawerLayout)) {
            this.mDrawerLayout.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$0(KVData kVData) {
        if (kVData != null && (kVData.getData() instanceof Boolean) && ((Boolean) kVData.getData()).booleanValue()) {
            openDrawer(false);
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f12093f);
        if (PadConfigUtils.LIZJ()) {
            this.isInMultiWin = LiveWindowController.isInMultiWindowMode(getContext());
        }
    }

    private float padDrawerPadding(float f) {
        float fLJJIJ;
        if (PadConfigUtils.LIZJ()) {
            fLJJIJ = (C1621630sBy.LJJIJ(ScreenUtils.getScreenWidth()) - 378.0f) - f;
            if (fLJJIJ <= 0.0f) {
            }
            return fLJJIJ;
        }
        fLJJIJ = 0.0f;
        if (LivePadAdaptMultiWin.shouldAdapt() && LiveWindowController.isInMultiWindowMode(getActivity())) {
            return f;
        }
        return fLJJIJ;
    }

    public void openDrawer(boolean z) {
        LiveDrawerLayout liveDrawerLayout = this.mDrawerLayout;
        if (liveDrawerLayout != null && ViewCompat.isAttachedToWindow(liveDrawerLayout)) {
            if (z) {
                this.mDrawerLayout.openDrawer(8388613);
            } else {
                if (isLandscapeScreen() && isLandscapeScaleEnable()) {
                    MatchRoomLandScapeAnimUtil.LIZ.LJI("LiveDrawerDialog");
                }
                this.mDrawerLayout.closeDrawer(8388613);
            }
        }
        if (isLandscapeScreen() && !isLandscapeScaleEnable()) {
            if (z) {
                showDrawerShadow();
            } else {
                hideDrawerShadow();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            C071L c071l = C071K.LIZJ;
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
            window.setLayout(-1, -1);
        } else if (window != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
            window.setLayout(-1, -1);
            if (getActivity() != null && DigHoleScreenUtil.LIZIZ(getActivity(), true, false)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            }
        }
        if (isLandscapeScreen()) {
            C1505605oB.LIZJ(window);
            adapterParams(this.mDrawerShadow, C1621630sBy.LIZJ(400.0f), this.mDrawerShadow.getLayoutParams().height, 8388613);
            adapterParams(this.mDrawerLayout, C1621630sBy.LIZJ(400.0f), this.mDrawerLayout.getLayoutParams().height, 8388613);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRootView, new ACListenerS40S0100000_2(this, 675));
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1127904Mo.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS136S0100000_49(this, 49));
            if (this.mOrientationObserver == null) {
                AObjectS184S0100000_49 aObjectS184S0100000_49 = new AObjectS184S0100000_49(this, 16);
                this.mOrientationObserver = aObjectS184S0100000_49;
                DataCenter dataCenter = this.mDataCenter;
                if (dataCenter != null) {
                    dataCenter.observe("data_is_portrait", aObjectS184S0100000_49);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dismissWhenEnterMultiWinMode();
        if (LivePadAdaptMultiWin.shouldAdapt()) {
            this.mPanelContainerPadding = padDrawerPadding(12.0f) + 12.0f;
            updatePanelContainerWidth();
        } else if (PadConfigUtils.LIZ()) {
            updatePanelContainerWidth();
        }
        if (FoldScreenUtils.LJFF()) {
            int iLIZJ = FoldScreenUtils.LIZJ(configuration);
            if (this.foldScreenType != iLIZJ) {
                LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConfigurationChanged: oldFoldScreenType: ");
                sb.append(this.foldScreenType);
                sb.append(" newFoldScreenType: ");
                sb.append(iLIZJ);
                String strRelease = StringBuilderCache.release(sb);
                liveTraceLoggerInst.getClass();
                AbstractC212611182c.LJIIJ("LiveDrawerDialog", strRelease);
                this.foldScreenType = iLIZJ;
                if (matchFoldScreenMode()) {
                    updatePanelContainerWidth();
                    return;
                }
                return;
            }
            ViewGroup viewGroup = this.mPanelContainer;
            if (viewGroup == null || !ViewCompat.isAttachedToWindow(viewGroup) || this.mPanelContainer.getWidth() <= UIUtils.getScreenWidth(getContext()) || !matchFoldScreenMode()) {
                return;
            }
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LJIIJ("LiveDrawerDialog", "onConfigurationChanged: enter workaround");
            updatePanelContainerWidth();
        }
    }

    public void switchToFragment(Fragment fragment) {
        boolean z;
        boolean z2;
        boolean z3;
        if (fragment == null) {
            return;
        }
        if (fragment != this.mPanelFragment) {
            feedEnd();
        }
        if (fragment == this.mSearchFragment && this.mHistoryContainer != null && !C0B3B.LJFF()) {
            this.mHistoryContainer.setVisibility(8);
        }
        boolean z4 = true;
        if (RoomContext.vo1() != null && RoomContext.vo1().LLFZ() && RoomContext.vo1().Tn1()) {
            z = true;
        } else {
            z = false;
        }
        if (fragment == this.mPanelFragment && C212604181v.LIZ.getValue().booleanValue() && !C0BIY.LIZ.getValue().LIZJ() && this.mHistoryContainer != null && !C0B3B.LJFF() && !z) {
            this.mHistoryContainer.setVisibility(0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mCurrentFragment=");
        sb.append(this.mCurrentFragment);
        sb.append("   target=");
        sb.append(fragment);
        ALogger.i("LiveDrawerDialog", StringBuilderCache.release(sb));
        if (this.mCurrentFragment != fragment) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            if (!fragment.isAdded()) {
                ALogger.i("LiveDrawerDialog", "!target.isAdded()");
                Fragment fragment2 = this.mCurrentFragment;
                if (fragment2 != null && fragment2.isAdded()) {
                    fragmentTransactionBeginTransaction.hide(this.mCurrentFragment);
                    ALogger.i("LiveDrawerDialog", "ft.hide( mCurrentFragment)");
                }
                fragmentTransactionBeginTransaction.add(R.id.s2i, fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                ALogger.i("LiveDrawerDialog", "target.isAdded()");
                Fragment fragment3 = this.mCurrentFragment;
                if (fragment3 != null && fragment3.isAdded()) {
                    fragmentTransactionBeginTransaction.hide(this.mCurrentFragment);
                    ALogger.i("LiveDrawerDialog", "ft.hide( mCurrentFragment);");
                }
                fragmentTransactionBeginTransaction.show(fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            this.mCurrentFragment = fragment;
        }
        ActivityResultCaller activityResultCaller = this.mSearchFragment;
        if (activityResultCaller instanceof C1ELD) {
            C1ELD c1eld = (C1ELD) activityResultCaller;
            if (this.mCurrentFragment == activityResultCaller) {
                z3 = true;
            } else {
                z3 = false;
            }
            c1eld.Ga(z3);
        }
        Fragment fragment4 = this.mHistoryFragment;
        if (fragment4 instanceof LiveHistoryFragment) {
            LiveHistoryFragment liveHistoryFragment = (LiveHistoryFragment) fragment4;
            if (this.mCurrentFragment == fragment4) {
                z2 = true;
            } else {
                z2 = false;
            }
            liveHistoryFragment.h = z2;
            LiveHistoryFragment.x = z2;
        }
        if (fragment4 instanceof LiveHistoryLynxFragment) {
            LiveHistoryLynxFragment liveHistoryLynxFragment = (LiveHistoryLynxFragment) fragment4;
            if (this.mCurrentFragment != fragment4) {
                z4 = false;
            }
            liveHistoryLynxFragment.d = z4;
            LiveHistoryLynxFragment.j = z4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x045d  */
    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r20, android.os.Bundle r21) {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.drawer.LiveDrawerDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    private void adapterParams(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static LiveDrawerDialog newInstance(List<DrawerLayout.DrawerListener> list, Bundle bundle, DataCenter dataCenter) {
        LiveDrawerDialog liveDrawerDialog = new LiveDrawerDialog();
        liveDrawerDialog.mListeners = list;
        liveDrawerDialog.mDrawerFeedArgs = bundle;
        liveDrawerDialog.mDataCenter = dataCenter;
        return liveDrawerDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d396b, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public void mobHistoryShow(boolean z, int i, boolean z2) {
        Room room;
        String str;
        String str2;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null) {
            HashMap map = new HashMap();
            if (room.getOwner() != null) {
                map.put("anchor_id", room.getOwner().getIdString());
            }
            map.put("room_id", room.getIdStr());
            map.put("enter_from_merge", "drawer_hot");
            map.put("enter_method", "drawer_cover");
            map.put("action_type", "click");
            map.put("request_id", room.getRequestId());
            map.put("log_pb", room.getLog_pb());
            if (z2) {
                map.put("is_leading_show", String.valueOf(i));
            } else {
                if (this.keva.getBoolean("yellow_keva", false)) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                map.put("is_leading_show", str);
            }
            if (isLandscapeScreen()) {
                str2 = "landscape";
            } else {
                str2 = "portrait";
            }
            map.put("screen_direction", str2);
            if (!this.hasShowPopGuide.booleanValue()) {
                map.put("is_bubble_leading_show", ProfileManager.VERSION);
            }
            if (z) {
                C2359291HGy.LIZLLL().sendLog("livesdk_history_button_click", map, new Object[0]);
            } else {
                C2359291HGy.LIZLLL().sendLog("livesdk_history_button_show", map, new Object[0]);
            }
        }
    }

    private void adapterParams(View view, int i, int i2, int i3) {
        if (!(view.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        layoutParams.gravity = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
