package com.bytedance.android.livesdk.interactivity.medialink.dialog;

import X.C04YG;
import X.C0BW9;
import X.C0BWR;
import X.C0BWV;
import X.C0BWW;
import X.C0BWZ;
import X.C0CF8;
import X.C1621630sBy;
import X.C17K5;
import X.C293410BVg;
import X.InterfaceC1461790o2A;
import X.InterfaceC291070BMg;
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
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaLinkDialog;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.presenter.MediaAnchorLinkUserListPresenter;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* loaded from: classes52.dex */
public class MediaLinkDialog extends LiveDialogFragment implements InterfaceC291070BMg {
    public Animation animationBgIn;
    public Animation animationBgOut;
    public View defaultLeftButton;
    public ValueAnimator dialogHeightAnimator;
    public ViewGroup fragmentContainer;
    public C0BW9 initFragment;
    public int initialType;
    public ViewGroup leftLayout;
    public LifecycleOwner lifecycleOwner;
    public View outside;
    public C0BWV params;
    public C0BWW presenter;
    public ViewGroup rightLayout;
    public View rootView;
    public TextView tvTitle;
    public View viewShadow;
    public List<Runnable> pendingRunnableList = new ArrayList();
    public Stack<C0BW9> fragmentStack = new Stack<>();
    public boolean cancelOutSide = true;

    public static /* synthetic */ boolean lambda$onViewCreated$2() {
        return true;
    }

    public static /* synthetic */ boolean lambda$setOutsideCancelable$6(boolean z) {
        return !z;
    }

    public View getInfoView() {
        return null;
    }

    private void refuseInvite() {
        dismiss();
    }

    @Override // X.InterfaceC291070BMg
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
        ((C0BWR) this.presenter).LIZ.clear();
    }

    private C0BW9 getTopFragment() {
        if (this.fragmentStack.empty()) {
            return null;
        }
        return this.fragmentStack.peek();
    }

    private void goOut() {
        this.outside.startAnimation(this.animationBgOut);
        this.animationBgOut.setAnimationListener(new Animation.AnimationListener() { // from class: X.0BWQ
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

    private void initFragment() {
        C0BW9 c0bw9 = this.initFragment;
        if (c0bw9 != null) {
            goToFragment(c0bw9);
        } else if (this.initialType == 10) {
            C0BW9<C0BWZ> c0bw92 = new C0BW9<C0BWZ>() { // from class: X.0BVj
                public ViewGroup f;

                @Override // X.C0BW9, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/bytedance/android/livesdk/interactivity/medialink/dialog/MediaAnchorInteractContainerFragment";
                }

                @Override // X.C0BW9, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "MediaAnchorInteractContainerFragment";
                }

                @Override // X.C0BW9
                public final String getTitle() {
                    return "";
                }

                @Override // X.C0BW9
                public final float vV() {
                    return 432.0f;
                }

                @Override // X.C0BW9
                public final ViewGroup zV() {
                    return this.f;
                }

                @Override // androidx.fragment.app.Fragment
                public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3f49, viewGroup, false);
                    FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
                    InterfaceC291070BMg interfaceC291070BMg = this.c;
                    C17K5 c17k5 = new C17K5();
                    c17k5.e = new MediaAnchorLinkUserListPresenter(c17k5);
                    c17k5.c = interfaceC291070BMg;
                    c17k5.n = 4;
                    fragmentTransactionBeginTransaction.add(R.id.lwo, c17k5);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    this.f = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3f4a, (ViewGroup) null);
                    InterfaceC306520Bt9.Y2.getClass();
                    if (!C306510Bt8.LIZ().getLinkUserCenter().LLILZIL().isEmpty()) {
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.anp);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 274));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id._0tf_res_0x7f0aae86).setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.xv3).setVisibility(8);
                        imageView.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id._0ny_res_0x7f0aad96).setVisibility(0);
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.xv3), new ACListenerS43S0100000_6(this, 275));
                    LiveAccessibilityHelper.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.xv3), C1621630sBy.LJJIII(R.string.__res_0x7f11af1b));
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
            };
            c0bw92.c = this;
            goToFragment(c0bw92);
        }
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

    @Override // X.InterfaceC291070BMg
    public void popTopFragment() {
        if (getDialog() != null && !this.fragmentStack.isEmpty()) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS344S0100000_6(this, 15));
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

    @Override // X.InterfaceC291070BMg
    public Room getCurrentRoom() {
        C04YG c04yg = RoomContext.R9;
        c04yg.getClass();
        Room currentRoom = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && roomContextLIZLLL.getRoom() != null) {
            currentRoom = roomContextLIZLLL.getRoom().getValue();
        }
        HashMap map = new HashMap();
        if (currentRoom == null) {
            map.put("roomContext", roomContextLIZLLL);
            map.put("getRoomFromRoomContext", "null");
            currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
            if (currentRoom == null) {
                map.put("getRoomFromService", "null");
                currentRoom = new Room();
            } else if (1 != 0) {
            }
            C0CF8.LJJIFFI("MediaLinkDialog.getCurrentRoom", map);
        }
        return currentRoom;
    }

    public View getDefaultLeftButtonView() {
        if (this.defaultLeftButton == null) {
            AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new ViewGroup.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
            autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086906));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS43S0100000_6(this, 278));
            this.defaultLeftButton = autoRTLImageView;
            LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        }
        return this.defaultLeftButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDefaultLeftButtonView$5(View view) {
        popTopFragment();
    }

    public void setInitFragment(C0BW9 c0bw9) {
        this.initFragment = c0bw9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        if (this.cancelOutSide) {
            goOut();
        }
    }

    public static C0BWV mediaBuilder(LifecycleOwner lifecycleOwner) {
        return new C0BWV(lifecycleOwner);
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

    private void updateFragment(C0BW9 c0bw9) {
        executeAfterResumed(new ARunnableS147S0200000_6(c0bw9, this, 8));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // X.InterfaceC291070BMg
    public void setOutsideCancelable(final boolean z) {
        this.cancelOutSide = z;
        setCancelable(z);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BWS
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return MediaLinkDialog.lambda$setOutsideCancelable$6(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$goToFragment$4(C0BW9 c0bw9) {
        if (!this.fragmentStack.isEmpty() && this.fragmentStack.peek().d.equals(c0bw9.d)) {
            return;
        }
        updateFragment(c0bw9);
    }

    @Override // X.InterfaceC291070BMg
    public void goToFragment(C0BW9 c0bw9) {
        if (getDialog() != null && c0bw9 != null) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS147S0200000_6(c0bw9, this, 9));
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
        this.presenter = new C0BWR();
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
    public /* synthetic */ void lambda$updateFragment$7(C0BW9 c0bw9) {
        hideKeyBoard();
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        if (!this.fragmentStack.empty()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit, R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit);
        }
        if (c0bw9 != null) {
            hideLastFragment(c0bw9);
            fragmentTransactionBeginTransaction.add(R.id.hkp, c0bw9);
            fragmentTransactionBeginTransaction.addToBackStack("link_dialog");
            this.fragmentStack.add(c0bw9);
        } else {
            childFragmentManager.popBackStack();
            Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.hkp);
            if (fragmentFindFragmentById != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            }
            this.fragmentStack.pop();
            hideLastFragment(c0bw9);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        updateHeight(c0bw9);
    }

    private void updateHeight(C0BW9 c0bw9) {
        if (c0bw9 == null && (this.fragmentStack.isEmpty() || (c0bw9 = this.fragmentStack.peek()) == null)) {
            return;
        }
        int iLIZJ = C1621630sBy.LIZJ(c0bw9.vV());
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
            valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0200000_6(this, layoutParams, 6));
            this.dialogHeightAnimator.setDuration(300L).start();
        } else {
            layoutParams.height = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    private void updateTitle(C0BW9 c0bw9) {
        if (getDialog() != null && c0bw9 != null && c0bw9.isViewValid()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.jj2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).setVisibility(0);
            this.fragmentContainer.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.white)));
            ViewGroup viewGroupZV = c0bw9.zV();
            if (viewGroupZV != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(viewGroupZV, new FrameLayout.LayoutParams(-1, -1));
                this.tvTitle.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).getLayoutParams().height = c0bw9.xV(viewGroupZV);
            } else {
                this.tvTitle.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                this.tvTitle.setText(c0bw9.getTitle());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.leftLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.rightLayout);
            if (c0bw9.wV() != null) {
                this.leftLayout.addView(c0bw9.wV());
            }
            if (this.rootView != null) {
                if (!(c0bw9 instanceof C17K5) && !(c0bw9 instanceof C293410BVg)) {
                    this.viewShadow.setVisibility(8);
                } else {
                    this.viewShadow.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateHeight$8(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getChildFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: X.0BWT
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                this.a.lambda$onViewCreated$1();
            }
        });
        if (this.fragmentStack.empty()) {
            initFragment();
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BWU
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return MediaLinkDialog.lambda$onViewCreated$2();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bd6, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        this.leftLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.odj);
        this.rightLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.of9);
        this.fragmentContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.hkp);
        this.viewShadow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._4qo_res_0x7f0ac748);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.ssz);
        this.outside = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.outside, new ACListenerS43S0100000_6(this, 277));
        return this.rootView;
    }
}
