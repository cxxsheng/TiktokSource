package com.bytedance.android.livesdk.drawer;

import X.AbstractC212649183o;
import X.C04KO;
import X.C0B36;
import X.C1407310mcI;
import X.C1621630sBy;
import X.C1752906my;
import X.C1EL3;
import X.C2359291HGy;
import X.C280530AsK;
import X.InterfaceC212660183z;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.drawer.LiveBottomDrawerFragment;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveBottomDrawerFragment extends LiveDialogFragment {
    public static final C1407310mcI Companion = new Object() { // from class: X.0mcI
    };
    public View closeView;
    public Bundle drawerArgs;
    public boolean isFromPreview;
    public boolean isFullScreen;
    public Fragment panelFragment;
    public boolean recyclerViewReachTop;
    public long roomId;
    public View rootView;
    public long startTime;
    public View topContainer;
    public List<DrawerLayout.DrawerListener> drawerListener = new ArrayList();
    public String closeType = "draw";
    public String enterFromMerge = "";
    public String enterMethod = "";
    public String anchorId = "0";

    public final boolean canPullUp() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/drawer/LiveBottomDrawerFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveBottomDrawerFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        initPullUpProcessor();
        super.onStart();
    }

    private final void initPullUpProcessor() {
        setBottomSheetPullUpProcessor(new InterfaceC212660183z() { // from class: X.0nS2
            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final /* synthetic */ boolean LIZLLL() {
                return true;
            }

            @Override // X.InterfaceC212660183z
            public final boolean LIZ() {
                return this.LIZ.canPullUp();
            }

            @Override // X.InterfaceC212660183z
            public final boolean LJ() {
                return this.LIZ.recyclerViewReachTop;
            }
        });
    }

    private final void updateWindowSize() {
        Dialog dialog;
        Window window;
        int iLJIL;
        if (getDialog() != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            int iLIZJ = C1752906my.LIZJ(getContext());
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (isVertical()) {
                window.setGravity(80);
                window.setLayout(-1, C1752906my.LIZIZ(getContext()));
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = iLIZJ;
            if (canPullUp()) {
                iLJIL = C1621630sBy.LJIL();
            } else {
                iLJIL = (int) ((C1621630sBy.LJIL() * 0.7d) + 48);
            }
            attributes.height = iLJIL;
            window.setAttributes(attributes);
        }
    }

    public final Map<String, String> getLogExtra() {
        boolean z;
        HashMap map = new HashMap();
        String str = this.enterFromMerge;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("enter_from_merge", str);
            map.put("enter_from", str);
        }
        String str2 = this.enterMethod;
        if (str2.length() > 0) {
            map.put("enter_method", str2);
        }
        long j = this.roomId;
        if (j > 0) {
            map.put("room_id", String.valueOf(j));
        }
        if (C280530AsK.LIZIZ(this.anchorId)) {
            map.put("anchor_id", this.anchorId);
        }
        return map;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            setCloseAlpha(dialog);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.closeType = "click_blank";
        super.onCancel(dialog);
    }

    private final void setCloseAlpha(Dialog dialog) {
        if ((dialog instanceof LiveBottomSheetDialog) && canPullUp()) {
            ((LiveBottomSheetDialog) dialog).setStateCallback(new AbstractC212649183o() { // from class: X.0nS0
                @Override // X.AbstractC212649183o
                public final void LIZ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    View view = this.LIZ.topContainer;
                    if (view != null) {
                        view.setAlpha(f);
                    }
                }

                @Override // X.AbstractC212649183o
                public final void LIZIZ(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    LiveBottomDrawerFragment liveBottomDrawerFragment = this.LIZ;
                    if (liveBottomDrawerFragment.isFromPreview) {
                        if (i != 3) {
                            if (i == 4 && liveBottomDrawerFragment.isFullScreen) {
                                C1956807el.LIZJ(liveBottomDrawerFragment.getLogExtra(), false);
                                this.LIZ.isFullScreen = false;
                                return;
                            }
                            return;
                        }
                        if (liveBottomDrawerFragment.isFullScreen) {
                            return;
                        }
                        C1956807el.LIZJ(liveBottomDrawerFragment.getLogExtra(), true);
                        this.LIZ.isFullScreen = true;
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int iLJJIJ;
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (canPullUp()) {
            iLJJIJ = (int) C1621630sBy.LJJIJ(C1621630sBy.LJIL());
        } else {
            iLJJIJ = (int) ((C1621630sBy.LJJIJ(C1621630sBy.LJIL()) * 0.7d) + 48);
        }
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.bytedance.android.livesdk.widget.LiveBottomSheetDialog");
        LiveBottomSheetDialog liveBottomSheetDialog = (LiveBottomSheetDialog) dialogOnCreateDialog;
        liveBottomSheetDialog.setEnablePullUp(canPullUp(), iLJJIJ, (int) ((C1621630sBy.LJJIJ(C1621630sBy.LJIL()) * 0.3d) - 48));
        Window window = liveBottomSheetDialog.getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.windowAnimations = R.style.__res_0x7f120c90;
            }
        } else {
            attributes = null;
        }
        Window window2 = liveBottomSheetDialog.getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        liveBottomSheetDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        for (DrawerLayout.DrawerListener drawerListener : this.drawerListener) {
            if (drawerListener instanceof C04KO) {
                C04KO c04ko = (C04KO) drawerListener;
                String str = this.closeType;
                c04ko.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c04ko.LIZ = str;
            }
            View view = this.rootView;
            if (view != null) {
                drawerListener.onDrawerClosed(view);
            }
        }
        if (this.isFromPreview && this.startTime > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.startTime;
            String closeType = this.closeType;
            Map<String, String> logExtra = getLogExtra();
            Intrinsics.checkNotNullParameter(closeType, "closeType");
            Intrinsics.checkNotNullParameter(logExtra, "logExtra");
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(jElapsedRealtime));
            map.put("pull_type", "button");
            map.put("is_preview", ProfileManager.VERSION);
            map.put("back_type", closeType);
            map.putAll(logExtra);
            C2359291HGy.LIZLLL().sendLog("livesdk_more_anchor_duration", map, LiveDrawerLog.class, Room.class);
            this.startTime = 0L;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        Bundle arguments;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.panelFragment == null) {
            IHostFeed iHostFeed = (IHostFeed) ServiceManager.getService(IHostFeed.class);
            if (iHostFeed == null) {
                return;
            } else {
                this.panelFragment = iHostFeed.createDrawerFeedFragment(new C1EL3() { // from class: X.0nS1
                    @Override // X.C1EL3, X.InterfaceC2283991ELi
                    public final void LJJLIIIIJ() {
                    }

                    @Override // X.C1EL3, X.InterfaceC2283991ELi
                    public final void LIZ() {
                        LiveBottomDrawerFragment liveBottomDrawerFragment = this.LIZ;
                        if (!liveBottomDrawerFragment.isFromPreview) {
                            liveBottomDrawerFragment.dismiss();
                        }
                    }

                    @Override // X.C1EL3, X.InterfaceC2283991ELi
                    public final void LJJIIJZLJL(boolean z) {
                        this.LIZ.recyclerViewReachTop = z;
                    }
                }, true);
            }
        }
        Fragment fragment = this.panelFragment;
        if (fragment != null) {
            fragment.setArguments(this.drawerArgs);
        }
        Fragment fragment2 = this.panelFragment;
        if (fragment2 != null && (arguments = fragment2.getArguments()) != null) {
            arguments.putBoolean("live_drawer_bottom_half", true);
        }
        updateWindowSize();
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragment3 = this.panelFragment;
        if (fragment3 != null && !fragment3.isAdded()) {
            fragmentTransactionBeginTransaction.add(R.id.s2i, fragment3);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        for (DrawerLayout.DrawerListener drawerListener : this.drawerListener) {
            View view2 = this.rootView;
            if (view2 != null) {
                drawerListener.onDrawerOpened(view2);
            }
        }
        if (this.isFromPreview) {
            Map<String, String> logExtra = getLogExtra();
            Intrinsics.checkNotNullParameter(logExtra, "logExtra");
            HashMap map = new HashMap();
            map.put("pull_type", "button");
            map.put("status", LiveAudienceAvatarConfig.DEFAULT);
            map.put("is_preview", ProfileManager.VERSION);
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
                enterFromMerge = "";
            }
            map.put("drawer_page", enterFromMerge);
            map.putAll(logExtra);
            C2359291HGy.LIZLLL().sendLog("livesdk_more_anchor_show", map, LiveDrawerLog.class, Room.class);
            this.startTime = SystemClock.elapsedRealtime();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3940, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.topContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.rootView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b7d);
        }
        this.closeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 671));
        }
        View view2 = this.topContainer;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 672));
        }
        View view3 = this.topContainer;
        if (view3 != null) {
            view3.setAlpha(0.0f);
        }
        return this.rootView;
    }
}
