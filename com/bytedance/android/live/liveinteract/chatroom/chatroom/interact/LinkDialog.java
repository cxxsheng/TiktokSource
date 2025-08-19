package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import X.C0B3Y;
import X.C0BST;
import X.C0BUS;
import X.C0BW2;
import X.C0BWA;
import X.C0BWB;
import X.C0BWC;
import X.C0BYT;
import X.C0BZ8;
import X.C0CF8;
import X.C1621630sBy;
import X.C21248617yr;
import X.C289910BHu;
import X.C293240BUp;
import X.C294400BZb;
import X.C309360Bxj;
import X.InterfaceC1461790o2A;
import Y.ACListenerS43S0100000_6;
import Y.ARunnableS147S0200000_6;
import Y.ARunnableS344S0100000_6;
import Y.AUListenerS212S0200000_6;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.LinkDialog;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSwitchSceneFragment;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* loaded from: classes52.dex */
public class LinkDialog extends LiveDialogFragment implements C0BUS {
    public Animation animationBgIn;
    public Animation animationBgOut;
    public DataCenter dataCenter;
    public View defaultLeftButton;
    public ValueAnimator dialogHeightAnimator;
    public ViewGroup fragmentContainer;
    public C0BW2 initFragment;
    public int initialType;
    public ViewGroup leftLayout;
    public LifecycleOwner lifecycleOwner;
    public C0BW2 mFragment;
    public View outside;
    public C0BWC params;
    public C0BWA presenter;
    public ViewGroup rightLayout;
    public View rootView;
    public TextView tvTitle;
    public View viewShadow;
    public List<Runnable> pendingRunnableList = new ArrayList();
    public Stack<C0BW2> fragmentStack = new Stack<>();
    public boolean cancelOutSide = true;

    public static /* synthetic */ boolean lambda$onViewCreated$2() {
        return true;
    }

    public static /* synthetic */ boolean lambda$setOutsideCancelable$6(boolean z) {
        return !z;
    }

    public View getInfoView() {
        boolean z = C0BST.LIZ;
        return null;
    }

    private void refuseInvite() {
        dismiss();
    }

    @Override // X.C0BUS
    public LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    private boolean interceptOutSideClick() {
        getTopFragment();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1() {
        updateTitle(getTopFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$popTopFragment$3() {
        updateFragment(null);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        hideKeyBoard();
        super.dismiss();
    }

    @Override // X.C0BUS
    public int getFragmentStackCount() {
        return this.fragmentStack.size();
    }

    public void refreshTitle() {
        updateTitle(getTopFragment());
    }

    private void goIn() {
        this.outside.startAnimation(this.animationBgIn);
        this.animationBgIn.setFillAfter(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.presenter.detachView();
    }

    private C0BW2 getTopFragment() {
        if (this.fragmentStack.empty()) {
            return null;
        }
        return this.fragmentStack.peek();
    }

    private void goOut() {
        this.outside.startAnimation(this.animationBgOut);
        this.animationBgOut.setAnimationListener(new Animation.AnimationListener() { // from class: X.0BWD
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                this.a.dismiss();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewGroup viewGroup = this.leftLayout;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.rightLayout;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        super.onDestroyView();
        ValueAnimator valueAnimator = this.dialogHeightAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.fragmentStack.removeAllElements();
    }

    @Override // X.C0BUS
    public void popTopFragment() {
        if (getDialog() != null && !this.fragmentStack.isEmpty()) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS344S0100000_6(this, 26));
        }
    }

    private void hideKeyBoard() {
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        Context context = getContext();
        if (dialog != null && context != null && (currentFocus = getDialog().getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public IRoom getCurrentRoom() {
        IRoom currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        HashMap map = new HashMap();
        if (currentRoom == null) {
            map.put("dataCenter", this.dataCenter);
            map.put("getRoomFromRoomContext", "null");
            currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom == null) {
                map.put("getRoomFromService", "null");
                currentRoom = (IRoom) C21248617yr.LIZLLL(IRoom.class);
            } else if (1 != 0) {
            }
            C0CF8.LJJIFFI("LinkDialog.getCurrentRoom", map);
        }
        return currentRoom;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        if (!this.fragmentStack.isEmpty()) {
            if (this.fragmentStack.peek().wV() != null) {
                this.fragmentStack.peek().wV().performClick();
                return true;
            }
            if (this.fragmentStack.size() == 1) {
                if (this.cancelOutSide) {
                    refuseInvite();
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!Lists.isEmpty(this.pendingRunnableList)) {
            Iterator<Runnable> it = this.pendingRunnableList.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
        this.pendingRunnableList.clear();
    }

    public View getDefaultLeftButtonView() {
        if (this.defaultLeftButton == null) {
            AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new ViewGroup.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
            autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086906));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS43S0100000_6(this, 625));
            this.defaultLeftButton = autoRTLImageView;
            LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        }
        return this.defaultLeftButton;
    }

    private void initFragment() {
        C0BW2 c0bw2 = this.initFragment;
        if (c0bw2 != null) {
            goToFragment(c0bw2);
            return;
        }
        int i = this.initialType;
        if (i != 0) {
            if (i != 15) {
                if (i != 18) {
                    if (i != 23) {
                        if (i != 25) {
                            if (i != 8) {
                                if (i == 9) {
                                    DataCenter dataCenter = this.dataCenter;
                                    C294400BZb c294400BZb = new C294400BZb();
                                    c294400BZb.f = dataCenter;
                                    c294400BZb.c = this;
                                    goToFragment(c294400BZb);
                                    return;
                                }
                                return;
                            }
                            goToFragment(C0BZ8.CV(this, this.dataCenter));
                            return;
                        }
                        this.params.getClass();
                        DataCenter dataCenter2 = this.dataCenter;
                        this.params.getClass();
                        this.params.getClass();
                        this.params.getClass();
                        goToFragment(C0B3Y.LIZ(this, null, dataCenter2, null, null, 0, false));
                        return;
                    }
                    DataCenter dataCenter3 = this.dataCenter;
                    IRoom currentRoom = getCurrentRoom();
                    C0BWB c0bwb = new C0BWB();
                    C294400BZb c294400BZb2 = new C294400BZb();
                    c294400BZb2.f = dataCenter3;
                    c294400BZb2.c = this;
                    c0bwb.f = c294400BZb2;
                    C0BYT c0byt = new C0BYT();
                    c0byt.c = this;
                    c0bwb.g = c0byt;
                    c0bwb.h = dataCenter3;
                    c0bwb.j = currentRoom;
                    goToFragment(c0bwb);
                    return;
                }
                this.outside.setAlpha(0.53f);
                DataCenter dataCenter4 = this.dataCenter;
                VideoTalkSwitchSceneFragment videoTalkSwitchSceneFragment = new VideoTalkSwitchSceneFragment();
                videoTalkSwitchSceneFragment.g = dataCenter4;
                videoTalkSwitchSceneFragment.c = this;
                goToFragment(videoTalkSwitchSceneFragment);
                return;
            }
            goToFragment(C293240BUp.CV(this, this.dataCenter));
            return;
        }
        DataCenter dataCenter5 = this.dataCenter;
        C294400BZb c294400BZb3 = new C294400BZb();
        c294400BZb3.f = dataCenter5;
        c294400BZb3.c = this;
        goToFragment(c294400BZb3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDefaultLeftButtonView$5(View view) {
        popTopFragment();
    }

    public void setInitFragment(C0BW2 c0bw2) {
        this.initFragment = c0bw2;
    }

    public void updateTitle(String str) {
        UIUtils.setText(this.tvTitle, str);
    }

    private void executeAfterResumed(Runnable runnable) {
        if (isResumed()) {
            runnable.run();
        } else {
            this.pendingRunnableList.add(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        if (this.cancelOutSide && interceptOutSideClick()) {
            goOut();
        }
    }

    private void updateFragment(C0BW2 c0bw2) {
        executeAfterResumed(new ARunnableS147S0200000_6(c0bw2, this, 12));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public void setOutsideCancelable(final boolean z) {
        this.cancelOutSide = z;
        setCancelable(z);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BWF
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return LinkDialog.lambda$setOutsideCancelable$6(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$goToFragment$4(C0BW2 c0bw2) {
        if (!this.fragmentStack.isEmpty() && this.fragmentStack.peek().d.equals(c0bw2.d)) {
            return;
        }
        updateFragment(c0bw2);
    }

    @Override // X.C0BUS
    public void goToFragment(C0BW2 c0bw2) {
        if (getDialog() != null && c0bw2 != null) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS147S0200000_6(c0bw2, this, 11));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        this.presenter = new C0BWA() { // from class: X.0BWE
            public final CompositeDisposable LIZ = new CompositeDisposable();

            @Override // X.C0BWA
            public final void detachView() {
                this.LIZ.clear();
            }
        };
        this.animationBgIn = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030d);
        this.animationBgOut = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030e);
    }

    private void hideLastFragment(Fragment fragment) {
        if (fragment != null) {
            if (!this.fragmentStack.empty() && this.fragmentStack.peek().getView() != null) {
                this.fragmentStack.peek().getView().setVisibility(8);
                this.fragmentStack.peek().BV();
                return;
            }
            return;
        }
        if (this.fragmentStack.empty() || this.fragmentStack.peek().getView() == null) {
            return;
        }
        this.fragmentStack.peek().getView().setVisibility(0);
        this.fragmentStack.peek().AV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateFragment$7(C0BW2 c0bw2) {
        hideKeyBoard();
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        if (!this.fragmentStack.empty()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit, R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit);
        }
        if (c0bw2 != null) {
            hideLastFragment(c0bw2);
            fragmentTransactionBeginTransaction.add(R.id.hkp, c0bw2);
            fragmentTransactionBeginTransaction.addToBackStack("link_dialog");
            this.fragmentStack.add(c0bw2);
        } else {
            childFragmentManager.popBackStack();
            Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.hkp);
            if (fragmentFindFragmentById != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            }
            this.fragmentStack.pop();
            hideLastFragment(c0bw2);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        updateHeight(c0bw2);
    }

    private void updateHeight(C0BW2 c0bw2) {
        if (c0bw2 == null && (this.fragmentStack.isEmpty() || (c0bw2 = this.fragmentStack.peek()) == null)) {
            return;
        }
        int iLIZJ = C1621630sBy.LIZJ(c0bw2.vV());
        ViewGroup.LayoutParams layoutParams = this.fragmentContainer.getLayoutParams();
        if (!this.fragmentStack.empty()) {
            int i = layoutParams.height;
            ValueAnimator valueAnimator = this.dialogHeightAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.dialogHeightAnimator.removeAllListeners();
                this.dialogHeightAnimator.cancel();
            }
            if (i <= 0) {
                i = 0;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, iLIZJ);
            this.dialogHeightAnimator = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0200000_6(this, layoutParams, 8));
            this.dialogHeightAnimator.setDuration(300L).start();
        } else {
            layoutParams.height = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    private void updateTitle(C0BW2 c0bw2) {
        if (getDialog() != null && c0bw2 != null && c0bw2.isViewValid()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.jj2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).setVisibility(0);
            this.fragmentContainer.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white)));
            ViewGroup viewGroupZV = c0bw2.zV();
            if (viewGroupZV != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(viewGroupZV, new FrameLayout.LayoutParams(-1, -1));
                this.tvTitle.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).getLayoutParams().height = C1621630sBy.LIZJ(56.0f);
            } else {
                this.tvTitle.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                this.tvTitle.setText(c0bw2.getTitle());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.leftLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.rightLayout);
            if (c0bw2.wV() != null) {
                this.leftLayout.addView(c0bw2.wV());
            }
            if (c0bw2.xV() != null) {
                this.rightLayout.addView(c0bw2.xV());
            }
            boolean z = C0BST.LIZ;
            if (this.rootView != null) {
                this.viewShadow.setVisibility(8);
            }
        }
    }

    public static C0BWC builder(DataCenter dataCenter, LifecycleOwner lifecycleOwner) {
        return new C0BWC(dataCenter, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateHeight$8(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getChildFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: X.0BWG
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                this.a.lambda$onViewCreated$1();
            }
        });
        if (this.fragmentStack.empty()) {
            initFragment();
        }
        PluginProperty<String> pluginProperty = LiveInfraPluginProperties.LIVE_INTERACT_PK_THEME;
        String string = getString(R.string.__res_0x7f11a296);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, string);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BWH
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return LinkDialog.lambda$onViewCreated$2();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bc0, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        this.leftLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.odj);
        this.rightLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.of9);
        this.fragmentContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.hkp);
        this.viewShadow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._4qo_res_0x7f0ac748);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.ssz);
        this.outside = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.outside, new ACListenerS43S0100000_6(this, 626));
        return this.rootView;
    }
}
