package com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui;

import X.C0BAT;
import X.C0CF8;
import X.C1621630sBy;
import X.C17K1;
import X.C17K2;
import X.C17K3;
import X.C17K4;
import X.C17KZ;
import X.C289910BHu;
import X.InterfaceC1461790o2A;
import X.InterfaceC21056817Ln;
import Y.ACListenerS80S0100000_43;
import Y.ARunnableS174S0200000_43;
import Y.ARunnableS379S0100000_43;
import Y.AUListenerS231S0200000_43;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveLinkDialog;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* loaded from: classes39.dex */
public class ScreenLiveLinkDialog extends LiveDialogFragment implements C0BAT {
    public Animation animationBgIn;
    public Animation animationBgOut;
    public DataCenter dataCenter;
    public View defaultLeftButton;
    public ValueAnimator dialogHeightAnimator;
    public ViewGroup fragmentContainer;
    public C17K3 initFragment;
    public int initialType;
    public ViewGroup leftLayout;
    public LifecycleOwner lifecycleOwner;
    public C17K3 mFragment;
    public View outside;
    public C17K1 params;
    public InterfaceC21056817Ln presenter;
    public ViewGroup rightLayout;
    public View rootView;
    public TextView tvTitle;
    public View viewShadow;
    public List<Runnable> pendingRunnableList = new ArrayList();
    public Stack<C17K3> fragmentStack = new Stack<>();
    public boolean cancelOutSide = true;

    private boolean interceptOutSideClick() {
        return true;
    }

    public static /* synthetic */ boolean lambda$onViewCreated$2() {
        return true;
    }

    public static /* synthetic */ boolean lambda$setOutsideCancelable$6(boolean z) {
        return !z;
    }

    private void dismissRandomCheckDialog() {
        getFragmentManager();
    }

    private void refuseInvite() {
        dismiss();
    }

    @Override // X.C0BAT
    public LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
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

    @Override // X.C0BAT
    public int getFragmentStackCount() {
        return this.fragmentStack.size();
    }

    public void refreshTitle() {
        updateTitle(getTopFragment());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ((C17KZ) this.presenter).LIZ.clear();
    }

    private C17K3 getTopFragment() {
        if (this.fragmentStack.empty()) {
            return null;
        }
        return this.fragmentStack.peek();
    }

    private void goOut() {
        this.outside.startAnimation(this.animationBgOut);
        this.animationBgOut.setAnimationListener(new Animation.AnimationListener() { // from class: X.17KW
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

    public View getInfoView() {
        View view;
        if (!LiveFlavorUtils.isDouyin && (view = this.rootView) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.js9);
        }
        return null;
    }

    @Override // X.C0BAT
    public void popTopFragment() {
        if (getDialog() != null && !this.fragmentStack.isEmpty()) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS379S0100000_43(this, 2));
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        if (!this.fragmentStack.isEmpty()) {
            if (this.fragmentStack.peek().vV() != null) {
                this.fragmentStack.peek().vV().performClick();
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        dismissRandomCheckDialog();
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

    private void initFragment() {
        C17K3 c17k3 = this.initFragment;
        if (c17k3 != null) {
            goToFragment(c17k3);
            return;
        }
        int i = this.initialType;
        if (i != 1) {
            if (i == 10) {
                DataCenter dataCenter = this.dataCenter;
                C17K4 c17k4 = new C17K4();
                c17k4.e = new C17K2(c17k4);
                c17k4.c = this;
                c17k4.q = dataCenter;
                c17k4.r = false;
                c17k4.f4422t = 3;
                goToFragment(c17k4);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(this.params.LIZJ)) {
            this.params.LIZJ = getString(R.string.__res_0x7f11a24a);
        }
        this.params.getClass();
    }

    @Override // X.C0BAT
    public Room getCurrentRoom() {
        Room currentRoom;
        RoomContext roomContextLIZIZ = RoomContext.R9.LIZIZ(this.dataCenter);
        if (roomContextLIZIZ != null && roomContextLIZIZ.getRoom() != null) {
            currentRoom = roomContextLIZIZ.getRoom().getValue();
        } else {
            currentRoom = null;
        }
        HashMap map = new HashMap();
        if (currentRoom == null) {
            map.put("dataCenter", this.dataCenter);
            map.put("roomContext", roomContextLIZIZ);
            map.put("getRoomFromRoomContext", "null");
            currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
            if (currentRoom == null) {
                map.put("getRoomFromService", "null");
                currentRoom = new Room();
            } else if (1 != 0) {
            }
            C0CF8.LJJIFFI("LinkDialog.getCurrentRoom", map);
        }
        return currentRoom;
    }

    public View getDefaultLeftButtonView() {
        if (this.defaultLeftButton == null) {
            AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new ViewGroup.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
            autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086906));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS80S0100000_43(this, 4));
            this.defaultLeftButton = autoRTLImageView;
            LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        }
        return this.defaultLeftButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDefaultLeftButtonView$5(View view) {
        popTopFragment();
    }

    public void setInitFragment(C17K3 c17k3) {
        this.initFragment = c17k3;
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

    private void updateFragment(C17K3 c17k3) {
        executeAfterResumed(new ARunnableS174S0200000_43(this, c17k3, 1));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // X.C0BAT
    public void setOutsideCancelable(final boolean z) {
        this.cancelOutSide = z;
        setCancelable(z);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.17Kh
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return ScreenLiveLinkDialog.lambda$setOutsideCancelable$6(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$goToFragment$4(C17K3 c17k3) {
        if (!this.fragmentStack.isEmpty() && this.fragmentStack.peek().d.equals(c17k3.d)) {
            return;
        }
        updateFragment(c17k3);
    }

    @Override // X.C0BAT
    public void goToFragment(C17K3 c17k3) {
        if (getDialog() != null && c17k3 != null) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS174S0200000_43(this, c17k3, 0));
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
        this.presenter = new C17KZ();
        this.animationBgIn = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030d);
        this.animationBgOut = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f01030e);
    }

    private void hideLastFragment(Fragment fragment) {
        if (fragment != null) {
            if (!this.fragmentStack.empty() && this.fragmentStack.peek().getView() != null) {
                this.fragmentStack.peek().getView().setVisibility(8);
                return;
            }
            return;
        }
        if (this.fragmentStack.empty() || this.fragmentStack.peek().getView() == null) {
            return;
        }
        this.fragmentStack.peek().getView().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateFragment$7(C17K3 c17k3) {
        hideKeyBoard();
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        if (!this.fragmentStack.empty()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit, R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit);
        }
        if (c17k3 != null) {
            hideLastFragment(c17k3);
            fragmentTransactionBeginTransaction.add(R.id.hkp, c17k3);
            fragmentTransactionBeginTransaction.addToBackStack("link_dialog");
            this.fragmentStack.add(c17k3);
        } else {
            childFragmentManager.popBackStack();
            Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.hkp);
            if (fragmentFindFragmentById != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            }
            this.fragmentStack.pop();
            hideLastFragment(c17k3);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        updateHeight(c17k3);
    }

    private void updateHeight(C17K3 c17k3) {
        if (c17k3 == null && (this.fragmentStack.isEmpty() || (c17k3 = this.fragmentStack.peek()) == null)) {
            return;
        }
        int iLIZJ = C1621630sBy.LIZJ(c17k3.uV());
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
            valueAnimatorOfInt.addUpdateListener(new AUListenerS231S0200000_43(this, layoutParams, 0));
            this.dialogHeightAnimator.setDuration(300L).start();
        } else {
            layoutParams.height = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    private void updateTitle(C17K3 c17k3) {
        View view;
        if (getDialog() != null && c17k3 != null && c17k3.isViewValid()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.jj2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).setVisibility(0);
            this.fragmentContainer.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white)));
            ViewGroup viewGroupXV = c17k3.xV();
            if (viewGroupXV != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(viewGroupXV, new FrameLayout.LayoutParams(-1, -1));
                this.tvTitle.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).getLayoutParams().height = C1621630sBy.LIZJ(56.0f);
            } else {
                this.tvTitle.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                this.tvTitle.setText(c17k3.getTitle());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.leftLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.rightLayout);
            if (c17k3.vV() != null) {
                this.leftLayout.addView(c17k3.vV());
            }
            if (c17k3.wV() != null) {
                this.rightLayout.addView(c17k3.wV());
            }
            if (!LiveFlavorUtils.isDouyin && (view = this.rootView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.js9).setVisibility(8);
            }
            this.viewShadow.setVisibility(0);
        }
    }

    public static C17K1 builder(DataCenter dataCenter, LifecycleOwner lifecycleOwner) {
        return new C17K1(dataCenter, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateHeight$8(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getChildFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: X.17Ki
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                this.a.lambda$onViewCreated$1();
            }
        });
        if (this.fragmentStack.empty()) {
            initFragment();
        }
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_INTERACT_PK_THEME;
        String string = getString(R.string.__res_0x7f11a296);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, string);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.17Kj
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return ScreenLiveLinkDialog.lambda$onViewCreated$2();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d383c, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        this.leftLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.odj);
        this.rightLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.of9);
        this.fragmentContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.hkp);
        this.viewShadow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._4qo_res_0x7f0ac748);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.ssz);
        this.outside = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.outside, new ACListenerS80S0100000_43(this, 5));
        return this.rootView;
    }
}
