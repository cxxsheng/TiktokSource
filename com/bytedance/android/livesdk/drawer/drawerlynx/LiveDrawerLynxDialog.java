package com.bytedance.android.livesdk.drawer.drawerlynx;

import X.AbstractC212611182c;
import X.C071K;
import X.C0B3B;
import X.C0E5W;
import X.C1503405np;
import X.C1621630sBy;
import X.C1EL4;
import X.C2283881EKx;
import X.C676202dh;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.commonui.LivePadAdaptMultiWin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.BaseDialogFragment;
import com.bytedance.android.livesdk.drawer.LiveDrawerLayout;
import com.bytedance.android.livesdk.drawer.drawerlynx.LiveDrawerLynxCard;
import com.bytedance.android.livesdk.drawer.drawerlynx.LiveDrawerLynxDialog;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.LiveWindowController;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class LiveDrawerLynxDialog extends BaseDialogFragment {
    public static final C1EL4 Companion = new Object() { // from class: X.1EL4
    };
    public boolean isInMultiWin;
    public View mBackBarView;
    public View mCloseDrawerArea;
    public DataCenter mDataCenter;
    public LiveDrawerLayout mDrawerLayout;
    public View mDrawerShadow;
    public LiveDrawerLynxCard mHybridCard;
    public FrameLayout mLynxContainer;
    public ViewGroup mPanelContainer;
    public View mRootView;
    public Room room;
    public C2283881EKx mDrawerListener = new DrawerLayout.DrawerListener() { // from class: X.1EKx
        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void onDrawerOpened(View drawerView) {
            Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            C07F3.LIZLLL().LIZ();
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void onDrawerClosed(View drawerView) {
            Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            C07F3.LIZLLL().LJFF();
            if (this.LIZ.isAdded()) {
                try {
                    FragmentTransaction fragmentTransactionBeginTransaction = this.LIZ.getParentFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.setMaxLifecycle(this.LIZ, Lifecycle.State.CREATED);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.drawerlynx.LiveDrawerLynxDialog$mDrawerListener$1", "odra5clo3", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("LiveDrawerLynxDialog-onDrawerClosed", e + " activity=" + this.LIZ.getActivity() + " parentFragmentManager" + this.LIZ.getParentFragmentManager());
                }
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void onDrawerStateChanged(int i) {
            LiveDrawerLayout liveDrawerLayout = this.LIZ.mDrawerLayout;
            if (liveDrawerLayout != null && !liveDrawerLayout.isDrawerOpen(8388613) && i == 0) {
                Fragment fragment = this.LIZ;
                liveDrawerLayout.closeDrawer(8388613);
                if (fragment.isAdded()) {
                    try {
                        FragmentTransaction fragmentTransactionBeginTransaction = fragment.getParentFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.setMaxLifecycle(fragment, Lifecycle.State.CREATED);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.dra6.drawerlynx.LiveDrawerLynxDialog$mDrawerListener$1", "onDrawerStateChanged", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("LiveDrawerLynxDialog-onDrawerStateChanged", e + " activity=" + fragment.getActivity() + " parentFragmentManager" + fragment.getParentFragmentManager());
                    }
                }
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void onDrawerSlide(View drawerView, float f) {
            Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            View view = this.LIZ.mDrawerShadow;
            if (view != null) {
                view.setAlpha(f);
            }
        }
    };
    public int foldScreenType = -1;

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    public final void closeDrawer() {
        LiveDrawerLayout liveDrawerLayout = this.mDrawerLayout;
        if (liveDrawerLayout != null && ViewCompat.isAttachedToWindow(liveDrawerLayout) && liveDrawerLayout.isDrawerOpen(8388613)) {
            liveDrawerLayout.closeDrawer(8388613);
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment
    public boolean onBackPressed() {
        LiveDrawerLayout liveDrawerLayout = this.mDrawerLayout;
        if (liveDrawerLayout != null && ViewCompat.isAttachedToWindow(liveDrawerLayout) && liveDrawerLayout.isDrawerOpen(8388613)) {
            liveDrawerLayout.closeDrawer(8388613);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        HybridCard mHybridCard;
        LiveDrawerLynxCard liveDrawerLynxCard = this.mHybridCard;
        if (liveDrawerLynxCard != null && (mHybridCard = liveDrawerLynxCard.getMHybridCard()) != null) {
            mHybridCard.release();
        }
        super.onDestroy();
    }

    private final boolean matchFoldScreenMode() {
        if (!FoldScreenUtils.LJFF()) {
            return false;
        }
        Iterator<? extends String> it = C676202dh.LIZ.getValue().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), FoldScreenUtils.LIZLLL())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        LiveDrawerLynxCard liveDrawerLynxCard = this.mHybridCard;
        if (liveDrawerLynxCard != null) {
            liveDrawerLynxCard.setVisibility(8);
            HybridCard mHybridCard = liveDrawerLynxCard.getMHybridCard();
            if (mHybridCard != null) {
                mHybridCard.hide();
            }
            if (liveDrawerLynxCard.l && !liveDrawerLynxCard.f6428m) {
                liveDrawerLynxCard.LIZ(false);
            }
        }
        FrameLayout frameLayout = this.mLynxContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        super.onDestroyView();
    }

    private final void adaptPanelContainerUI() {
        float fLJJIJ;
        float screenWidth;
        ViewGroup.LayoutParams layoutParams;
        if (LivePadAdaptMultiWin.shouldAdapt() && LiveWindowController.isInMultiWindowMode(getActivity())) {
            fLJJIJ = 24.0f;
        } else if (PadConfigUtils.LIZJ()) {
            fLJJIJ = C1621630sBy.LJJIJ(ScreenUtils.getScreenWidth()) - 378.0f;
        } else {
            fLJJIJ = 12.0f;
        }
        if (matchFoldScreenMode() && this.foldScreenType == 0) {
            screenWidth = (UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), fLJJIJ)) / 2;
        } else {
            screenWidth = UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), fLJJIJ);
        }
        ViewGroup viewGroup = this.mPanelContainer;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) screenWidth;
            }
        } else {
            layoutParams = null;
        }
        ViewGroup viewGroup2 = this.mPanelContainer;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        }
    }

    private final void adaptUI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveDrawerLayout liveDrawerLayout = this.mDrawerLayout;
        if (liveDrawerLayout != null) {
            liveDrawerLayout.setScrimColor(0);
        }
        View view = this.mRootView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s1p);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#f3000000"));
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (PadConfigUtils.LIZJ()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f086301);
            }
            ViewGroup viewGroup = this.mPanelContainer;
            if (viewGroup != null) {
                viewGroup.setPadding(0, C1621630sBy.LIZJ(20.0f), C1621630sBy.LIZJ(20.0f), C1621630sBy.LIZJ(20.0f));
            }
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, ((int) UIUtils.dip2Px(getContext(), 52.0f)) + C1503405np.LIZ(getContext()), 0, 0);
            View view2 = this.mBackBarView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        adaptPanelContainerUI();
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                    C071K.LIZJ.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
                }
                C071K.LIZJ.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
                window.setLayout(-1, -1);
                return;
            }
            return;
        }
        if (window == null) {
            return;
        }
        C071K.LIZJ.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        window.setLayout(-1, -1);
        if (getActivity() == null || !DigHoleScreenUtil.LIZIZ(getActivity(), true, false)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        View view;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (LivePadAdaptMultiWin.shouldAdapt() && this.isInMultiWin != LiveWindowController.isInMultiWindowMode(getContext()) && (view = this.mRootView) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1EL1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.closeDrawer();
                }
            });
        }
        if (FoldScreenUtils.LJFF()) {
            int iLIZJ = FoldScreenUtils.LIZJ(newConfig);
            if (iLIZJ != this.foldScreenType) {
                LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConfigurationChanged: oldFoldScreenType: ");
                sb.append(this.foldScreenType);
                sb.append(" newFoldScreenType: ");
                sb.append(iLIZJ);
                String strRelease = StringBuilderCache.release(sb);
                liveTraceLoggerInst.getClass();
                AbstractC212611182c.LJIIJ("LiveDrawerLynxDialog", strRelease);
                this.foldScreenType = iLIZJ;
                if (matchFoldScreenMode()) {
                    adaptPanelContainerUI();
                }
            } else {
                ViewGroup viewGroup = this.mPanelContainer;
                if (viewGroup != null && ViewCompat.isAttachedToWindow(viewGroup) && viewGroup.getWidth() > UIUtils.getScreenWidth(getContext()) && matchFoldScreenMode()) {
                    LiveTraceLogger.inst().getClass();
                    AbstractC212611182c.LJIIJ("LiveDrawerLynxDialog", "onConfigurationChanged: enter workaround");
                    adaptPanelContainerUI();
                }
            }
        }
        if (PadConfigUtils.LIZ()) {
            adaptPanelContainerUI();
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Room room;
        boolean z;
        JsonObject jsonObject;
        super.onCreate(bundle);
        boolean z2 = false;
        setStyle(0, R.style.__res_0x7f12093f);
        if (PadConfigUtils.LIZJ()) {
            this.isInMultiWin = LiveWindowController.isInMultiWindowMode(getContext());
        }
        DataCenter dataCenter = this.mDataCenter;
        GsonMap gsonMapLIZLLL = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        } else {
            room = null;
        }
        this.room = room;
        Context context = getContext();
        if (context != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                z = arguments.getBoolean("switch_follow");
            } else {
                z = false;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                z2 = arguments2.getBoolean("smart_client_preload");
            }
            LiveDrawerLynxCard liveDrawerLynxCard = this.mHybridCard;
            if (liveDrawerLynxCard == null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(getActivity());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("a1128.b3295.c96469.d85730", pageFinderVia, null);
                Room room2 = this.room;
                if (strCreateJumpSourceBtmToken == null) {
                    strCreateJumpSourceBtmToken = "";
                }
                this.mHybridCard = new LiveDrawerLynxCard(context, room2, z, strCreateJumpSourceBtmToken, getArguments(), z2);
                return;
            }
            liveDrawerLynxCard.a = this.room;
            liveDrawerLynxCard.b = z;
            HybridCard mHybridCard = liveDrawerLynxCard.getMHybridCard();
            if (mHybridCard == null) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, liveDrawerLynxCard.getPayLoad());
            if ((jsonTree instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree) != null) {
                gsonMapLIZLLL = UtilsKt.LIZLLL(jsonObject);
            }
            linkedHashMap.put("container_payload", gsonMapLIZLLL);
            mHybridCard.updateData(linkedHashMap);
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LiveDrawerLayout liveDrawerLayout;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (FoldScreenUtils.LJFF()) {
            this.foldScreenType = FoldScreenUtils.LIZ();
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current foldType is ");
            sb.append(this.foldScreenType);
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIIJ("LiveDrawerDialog", strRelease);
        }
        View view2 = this.mRootView;
        FrameLayout frameLayout = null;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gj2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mCloseDrawerArea = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.mRootView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.iec);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.mBackBarView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view4 = this.mRootView;
        if (view4 != null) {
            liveDrawerLayout = (LiveDrawerLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fy8);
        } else {
            liveDrawerLayout = null;
        }
        this.mDrawerLayout = liveDrawerLayout;
        if (liveDrawerLayout != null) {
            liveDrawerLayout.addDrawerListener(this.mDrawerListener);
        }
        List<DrawerLayout.DrawerListener> list = C0B3B.LIZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                DrawerLayout.DrawerListener drawerListener = (DrawerLayout.DrawerListener) it.next();
                LiveDrawerLayout liveDrawerLayout2 = this.mDrawerLayout;
                if (liveDrawerLayout2 != null) {
                    liveDrawerLayout2.addDrawerListener(drawerListener);
                }
            }
        }
        View view5 = this.mRootView;
        if (view5 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.o2i);
        } else {
            viewGroup = null;
        }
        this.mPanelContainer = viewGroup;
        View view6 = this.mRootView;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.gj__res_0x7f0a2e9a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.mDrawerShadow = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view7 = this.mRootView;
        if (view7 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.qar);
        }
        this.mLynxContainer = frameLayout;
        adaptUI();
        View view8 = this.mCloseDrawerArea;
        if (view8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS40S0100000_2(this, 676));
        }
        View view9 = this.mBackBarView;
        if (view9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view9, new ACListenerS40S0100000_2(this, 677));
        }
        LiveDrawerLayout liveDrawerLayout3 = this.mDrawerLayout;
        if (liveDrawerLayout3 != null) {
            TimonTransmit.android_view_View_post(liveDrawerLayout3, new Runnable() { // from class: X.1EL0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveDrawerLayout liveDrawerLayout4 = this.a.mDrawerLayout;
                    if (liveDrawerLayout4 != null) {
                        liveDrawerLayout4.openDrawer(8388613);
                    }
                    if (this.a.getContext() != null) {
                        final LiveDrawerLynxDialog liveDrawerLynxDialog = this.a;
                        LiveDrawerLynxCard liveDrawerLynxCard = liveDrawerLynxDialog.mHybridCard;
                        if (liveDrawerLynxCard != null) {
                            liveDrawerLynxCard.setInterceptor(new C1EL3() { // from class: X.1EL2
                                @Override // X.C1EL3, X.InterfaceC2283991ELi
                                public final void LJII(InterfaceC1214290hay interfaceC1214290hay) {
                                    LiveDrawerLayout liveDrawerLayout5 = liveDrawerLynxDialog.mDrawerLayout;
                                    if (liveDrawerLayout5 != null) {
                                        liveDrawerLayout5.setDrawerLayoutInterceptor(interfaceC1214290hay);
                                    }
                                }
                            });
                        }
                        FrameLayout frameLayout2 = liveDrawerLynxDialog.mLynxContainer;
                        if (frameLayout2 != null) {
                            frameLayout2.addView(liveDrawerLynxDialog.mHybridCard, 0);
                        }
                        LiveDrawerLynxCard liveDrawerLynxCard2 = liveDrawerLynxDialog.mHybridCard;
                        if (liveDrawerLynxCard2 != null) {
                            liveDrawerLynxCard2.setVisibility(0);
                            HybridCard mHybridCard = liveDrawerLynxCard2.getMHybridCard();
                            if (mHybridCard != null) {
                                mHybridCard.show();
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fb9, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
