package com.bytedance.android.live.livepkaudience.dialog;

import X.AbstractC293330BUy;
import X.C0BVC;
import X.C0BWJ;
import X.C0BWL;
import X.C0BWP;
import X.C0CF8;
import X.C1621630sBy;
import X.C289910BHu;
import X.C292720BSp;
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
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class RevLinkDialog extends LiveDialogFragment implements C0BVC {
    public Animation animationBgIn;
    public Animation animationBgOut;
    public DataCenter dataCenter;
    public View defaultLeftButton;
    public ValueAnimator dialogHeightAnimator;
    public ViewGroup fragmentContainer;
    public AbstractC293330BUy initFragment;
    public int initialType;
    public ViewGroup leftLayout;
    public LifecycleOwner lifecycleOwner;
    public View outside;
    public C0BWJ params;
    public C0BWP presenter;
    public ViewGroup rightLayout;
    public View rootView;
    public TextView tvTitle;
    public View viewShadow;
    public List<Runnable> pendingRunnableList = new ArrayList();
    public Stack<AbstractC293330BUy> fragmentStack = new Stack<>();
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

    @Override // X.C0BVC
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

    @Override // X.C0BVC
    public int getFragmentStackCount() {
        return this.fragmentStack.size();
    }

    public void refreshTitle() {
        updateTitle(getTopFragment());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ((C0BWL) this.presenter).LIZ.clear();
    }

    private AbstractC293330BUy getTopFragment() {
        if (this.fragmentStack.empty()) {
            return null;
        }
        return this.fragmentStack.peek();
    }

    private void goOut() {
        this.outside.startAnimation(this.animationBgOut);
        this.animationBgOut.setAnimationListener(new Animation.AnimationListener() { // from class: X.0BWK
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
        if (!HostEnv.LIZIZ() && (view = this.rootView) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.js9);
        }
        return null;
    }

    @Override // X.C0BVC
    public void popTopFragment() {
        if (getDialog() != null && !this.fragmentStack.isEmpty()) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS344S0100000_6(this, 5));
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

    public Room getCurrentRoom() {
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        HashMap map = new HashMap();
        if (currentRoom == null) {
            map.put("dataCenter", this.dataCenter);
            map.put("getRoomFromRoomContext", "null");
            map.put("getRoomFromService", "null");
            Room room = new Room();
            C0CF8.LJJIFFI("LinkDialog.getCurrentRoom", map);
            return room;
        }
        return currentRoom;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        if (!this.fragmentStack.isEmpty()) {
            this.fragmentStack.peek().getClass();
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
        AbstractC293330BUy abstractC293330BUy = this.initFragment;
        if (abstractC293330BUy != null) {
            goToFragment(abstractC293330BUy);
            return;
        }
        if (this.initialType == 16) {
            DataCenter dataCenter = this.dataCenter;
            C0BWJ c0bwj = this.params;
            int i = c0bwj.LIZLLL;
            String requestPage = c0bwj.LJI;
            int i2 = c0bwj.LJ;
            Room room = c0bwj.LIZJ;
            boolean z = c0bwj.LJFF;
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            C292720BSp c292720BSp = new C292720BSp();
            c292720BSp.c = this;
            c292720BSp.o = dataCenter;
            c292720BSp.p = i;
            c292720BSp.q = requestPage;
            c292720BSp.r = i2;
            c292720BSp.s = room;
            c292720BSp.f1400t = z;
            Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c292720BSp.k = ((Boolean) obj).booleanValue();
            goToFragment(c292720BSp);
        }
    }

    public View getDefaultLeftButtonView() {
        if (this.defaultLeftButton == null) {
            AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new ViewGroup.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
            autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086906));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS43S0100000_6(this, 206));
            this.defaultLeftButton = autoRTLImageView;
            LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        }
        return this.defaultLeftButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDefaultLeftButtonView$5(View view) {
        popTopFragment();
    }

    public void setInitFragment(AbstractC293330BUy abstractC293330BUy) {
        this.initFragment = abstractC293330BUy;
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

    private void updateFragment(AbstractC293330BUy abstractC293330BUy) {
        executeAfterResumed(new ARunnableS147S0200000_6(abstractC293330BUy, this, 3));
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
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BWM
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return RevLinkDialog.lambda$setOutsideCancelable$6(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$goToFragment$4(AbstractC293330BUy abstractC293330BUy) {
        if (!this.fragmentStack.isEmpty() && this.fragmentStack.peek().d.equals(abstractC293330BUy.d)) {
            return;
        }
        updateFragment(abstractC293330BUy);
    }

    public void goToFragment(AbstractC293330BUy abstractC293330BUy) {
        if (getDialog() != null && abstractC293330BUy != null) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS147S0200000_6(abstractC293330BUy, this, 4));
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
        this.presenter = new C0BWL();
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
    public /* synthetic */ void lambda$updateFragment$7(AbstractC293330BUy abstractC293330BUy) {
        hideKeyBoard();
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        if (!this.fragmentStack.empty()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit, R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit);
        }
        if (abstractC293330BUy != null) {
            hideLastFragment(abstractC293330BUy);
            fragmentTransactionBeginTransaction.add(R.id.hkp, abstractC293330BUy);
            fragmentTransactionBeginTransaction.addToBackStack("link_dialog");
            this.fragmentStack.add(abstractC293330BUy);
        } else {
            childFragmentManager.popBackStack();
            Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.hkp);
            if (fragmentFindFragmentById != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            }
            this.fragmentStack.pop();
            hideLastFragment(abstractC293330BUy);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        updateHeight(abstractC293330BUy);
    }

    private void updateHeight(AbstractC293330BUy abstractC293330BUy) {
        if (abstractC293330BUy == null && (this.fragmentStack.isEmpty() || (abstractC293330BUy = this.fragmentStack.peek()) == null)) {
            return;
        }
        int iLIZJ = C1621630sBy.LIZJ(abstractC293330BUy.uV());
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
            valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0200000_6(this, layoutParams, 5));
            this.dialogHeightAnimator.setDuration(300L).start();
        } else {
            layoutParams.height = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    private void updateTitle(AbstractC293330BUy abstractC293330BUy) {
        View view;
        if (getDialog() != null && abstractC293330BUy != null && abstractC293330BUy.isViewValid()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.jj2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).setVisibility(0);
            this.fragmentContainer.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white)));
            ViewGroup viewGroupVV = abstractC293330BUy.vV();
            if (viewGroupVV != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(viewGroupVV, new FrameLayout.LayoutParams(-1, -1));
                this.tvTitle.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).getLayoutParams().height = C1621630sBy.LIZJ(56.0f);
            } else {
                this.tvTitle.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                this.tvTitle.setText(abstractC293330BUy.getTitle());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.leftLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.rightLayout);
            if (!LiveFlavorUtils.isDouyin && (view = this.rootView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.js9).setVisibility(8);
            }
            this.viewShadow.setVisibility(0);
        }
    }

    public static C0BWJ builder(DataCenter dataCenter, LifecycleOwner lifecycleOwner) {
        return new C0BWJ(dataCenter, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateHeight$8(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getChildFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: X.0BWN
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
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BWO
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return RevLinkDialog.lambda$onViewCreated$2();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bd9, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        this.leftLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.odj);
        this.rightLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.of9);
        this.fragmentContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.hkp);
        this.viewShadow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._4qo_res_0x7f0ac748);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.ssz);
        this.outside = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.outside, new ACListenerS43S0100000_6(this, 202));
        return this.rootView;
    }
}
