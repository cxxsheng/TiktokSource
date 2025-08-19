package com.bytedance.android.live.revlink.impl.control.dialog;

import X.AbstractC210098173l;
import X.AbstractC210125174m;
import X.AnonymousClass1712;
import X.AnonymousClass1754;
import X.AnonymousClass1756;
import X.AnonymousClass1768;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1641000shD;
import X.C175A;
import X.C20872816fL;
import X.C20884316hC;
import X.C20887516hi;
import X.C20901916k2;
import X.C20903816kL;
import X.C20987116xm;
import X.C20987816xt;
import X.C210087173a;
import X.C21248617yr;
import X.InterfaceC1461790o2A;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20961816th;
import X.InterfaceC210136174x;
import X.ViewOnClickListenerC210118174f;
import X.ViewOnClickListenerC210119174g;
import X.ViewOnClickListenerC210129174q;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS17S0001000_19;
import Y.ARunnableS174S0200000_43;
import Y.ARunnableS379S0100000_43;
import Y.AUListenerS231S0200000_43;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public class RevLinkDialog extends LinkCommonDialogFragment implements InterfaceC210136174x {
    public Animation animationBgIn;
    public Animation animationBgOut;
    public DataCenter dataCenter;
    public View defaultLeftButton;
    public ValueAnimator dialogHeightAnimator;
    public ViewGroup fragmentContainer;
    public AnonymousClass1754 initFragment;
    public int initialType;
    public ViewGroup leftLayout;
    public LifecycleOwner lifecycleOwner;
    public AnonymousClass1754 mFragment;
    public View outside;
    public C20872816fL params;
    public C175A presenter;
    public ViewGroup rightLayout;
    public View rootView;
    public TextView tvTitle;
    public View viewShadow;
    public List<Runnable> pendingRunnableList = new ArrayList();
    public Stack<AnonymousClass1754> fragmentStack = new Stack<>();
    public boolean cancelOutSide = true;

    public static /* synthetic */ boolean lambda$onViewCreated$2() {
        return true;
    }

    public static /* synthetic */ boolean lambda$setOutsideCancelable$6(boolean z) {
        return !z;
    }

    @Override // X.InterfaceC210136174x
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

    @Override // X.InterfaceC210136174x
    public int getFragmentStackCount() {
        return this.fragmentStack.size();
    }

    public void refreshTitle() {
        updateTitle(getTopFragment());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ((AnonymousClass1756) this.presenter).LIZ.clear();
    }

    private AnonymousClass1754 getTopFragment() {
        if (this.fragmentStack.empty()) {
            return null;
        }
        return this.fragmentStack.peek();
    }

    private void goOut() {
        this.outside.startAnimation(this.animationBgOut);
        this.animationBgOut.setAnimationListener(new Animation.AnimationListener() { // from class: X.1755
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

    private boolean interceptOutSideClick() {
        AnonymousClass1754 topFragment = getTopFragment();
        if (topFragment instanceof ViewOnClickListenerC210129174q) {
            ((ViewOnClickListenerC210129174q) topFragment).HV(3);
            popTopFragment();
            return false;
        }
        if (topFragment instanceof C210087173a) {
            popTopFragment();
            setOutsideCancelable(false);
            return false;
        }
        return true;
    }

    public View getInfoView() {
        View view;
        if (!C1641000shD.LIZ() && (view = this.rootView) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.js9);
        }
        return null;
    }

    @Override // X.InterfaceC210136174x
    public void popTopFragment() {
        if (getDialog() != null && !this.fragmentStack.isEmpty()) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS379S0100000_43(this, 36));
        }
    }

    private void dismissRandomCheckDialog() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        if (fragmentManager.findFragmentByTag("random_pk_check_fragment") != null) {
            ((DialogFragment) fragmentManager.findFragmentByTag("random_pk_check_fragment")).dismiss();
        }
        if (fragmentManager.findFragmentByTag("randon_pk_attention_fragment") != null) {
            ((DialogFragment) fragmentManager.findFragmentByTag("randon_pk_attention_fragment")).dismiss();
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

    @Override // X.InterfaceC210136174x
    public IRoom getCurrentRoom() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.getRoom()) == null) {
            return (IRoom) C21248617yr.LIZLLL(IRoom.class);
        }
        return room;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        if (!this.fragmentStack.isEmpty()) {
            if (this.fragmentStack.peek().xV() != null) {
                this.fragmentStack.peek().xV().performClick();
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

    @Override // X.InterfaceC210136174x
    public void updateTitleContainerHeight() {
        if (!(getTopFragment() instanceof AnchorInteractContainerFragment)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).getLayoutParams().height = C1621630sBy.LIZJ(106.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1).setBackgroundColor(0);
    }

    public View getDefaultLeftButtonView() {
        if (this.defaultLeftButton == null) {
            AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new ViewGroup.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
            autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086906));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS80S0100000_43(this, BalanceExecutionNormalLow.ID));
            this.defaultLeftButton = autoRTLImageView;
            LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        }
        return this.defaultLeftButton;
    }

    private void initFragment() {
        AnonymousClass1754 anonymousClass1754 = this.initFragment;
        if (anonymousClass1754 != null) {
            goToFragment(anonymousClass1754);
            return;
        }
        int i = this.initialType;
        if (i != 1) {
            if (i != 10) {
                if (i != 12) {
                    if (i == 13) {
                        goToFragment(AnonymousClass1712.LIZ(this, this.dataCenter, 2, null));
                        return;
                    }
                    return;
                }
                goToFragment(AnonymousClass1712.LIZ(this, this.dataCenter, 1, this.params.LJIIIIZZ));
                return;
            }
            DataCenter dataCenter = this.dataCenter;
            C20872816fL c20872816fL = this.params;
            goToFragment(AnchorInteractContainerFragment.Companion.LIZ(this, dataCenter, c20872816fL.LJI, "", c20872816fL.LJII, ""));
            this.params.LJII = false;
            return;
        }
        if (!TextUtils.isEmpty(this.params.LJ)) {
            this.params.LJ = getString(R.string.__res_0x7f11a24a);
        }
        ILinkerMessage iLinkerMessage = this.params.LJFF;
        if (iLinkerMessage == null || C20887516hi.LIZ(iLinkerMessage) == null || C20887516hi.LIZ(this.params.LJFF).getInviteRoom() == null) {
            return;
        }
        ILinkerMessage linkerMessage = this.params.LJFF;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        ViewOnClickListenerC210118174f viewOnClickListenerC210118174f = new ViewOnClickListenerC210118174f();
        viewOnClickListenerC210118174f.e = new AbstractC210098173l(viewOnClickListenerC210118174f, C20887516hi.LIZ(linkerMessage)) { // from class: X.173Y
            public final IBattleLinkerInviteMessageExtra LIZLLL;
            public Disposable LJ;

            @Override // X.AbstractC210098173l
            public final void LJFF() {
                Disposable disposable = this.LJ;
                if (disposable != null) {
                    Intrinsics.checkNotNull(disposable);
                    disposable.dispose();
                }
            }

            @Override // X.AbstractC210098173l
            public final void LJII(int i2) {
                this.LJ = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(i2 + 1).map(new AFunctionS17S0001000_19(i2, 1)).observeOn(AndroidSchedulers.mainThread()).as(this.LIZJ.uV())).LIZJ(new AConsumerS130S0100000_43(this, 445), new AConsumerS130S0100000_43(this, 446));
            }

            {
                this.LIZLLL = iBattleLinkerInviteMessageExtra;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC210098173l
            public final void LJI(int i2, long j, long j2, IBaseUser user) {
                Intrinsics.checkNotNullParameter(user, "user");
                if (C20901916k2.LJJIZ() != null) {
                    InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
                    Intrinsics.checkNotNull(interfaceC210069172iLJJIZ);
                    if (interfaceC210069172iLJJIZ.B9() != null) {
                        String strLIZ = null;
                        Boolean bool = null;
                        Object[] objArr = 0;
                        Object[] objArr2 = 0;
                        Object[] objArr3 = 0;
                        Object[] objArr4 = 0;
                        C20941516qQ c20941516qQ = new C20941516qQ(0, 0, 0, null, false, false, false, null, 0, null, null, null, 4095);
                        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtra = this.LIZLLL;
                        if (iBattleLinkerInviteMessageExtra != null) {
                            c20941516qQ.LJIIIIZZ = iBattleLinkerInviteMessageExtra.getSwitchPlayMode();
                        }
                        InterfaceC210069172i interfaceC210069172iLJJIZ2 = C20901916k2.LJJIZ();
                        Intrinsics.checkNotNull(interfaceC210069172iLJJIZ2);
                        InterfaceC20961816th interfaceC20961816thB9 = interfaceC210069172iLJJIZ2.B9();
                        if (interfaceC20961816thB9 != null) {
                            int iLIZ = C20891516iM.LIZ();
                            int iOrdinal = BizType.PK.ordinal();
                            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                            if (c20903316kGLJJJJIZL != null && c20903316kGLJJJJIZL.LIZLLL() != null) {
                                C20903316kG c20903316kGLJJJJIZL2 = C20901916k2.LJJJJIZL();
                                if (c20903316kGLJJJJIZL2 != null) {
                                    strLIZ = c20903316kGLJJJJIZL2.LIZLLL();
                                }
                            } else {
                                strLIZ = C1639270seQ.LIZ(user);
                            }
                            int i3 = MessageConstant.CommandId.COMMAND_BASE;
                            interfaceC20961816thB9.LIZJ(new C20987116xm(iLIZ, iOrdinal, j, j2, i2, strLIZ, user.getSecUid(), bool, objArr4 == true ? 1 : 0, c20941516qQ, objArr3 == true ? 1 : 0, "", objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, i3), null);
                        }
                    }
                }
                ((AbstractC210099173m) this.LIZJ).EV(i2);
            }

            @Override // X.AbstractC210098173l
            public final void LJ(long j, long j2, long j3, String toUserId, String secToUid, String reqSrc) {
                int iLIZ;
                String str;
                InterfaceC210069172i interfaceC210069172iLJJIZ;
                Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                Intrinsics.checkNotNullParameter(secToUid, "secToUid");
                Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
                C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                if (c20903316kGLJJJJIZL != null) {
                    iLIZ = c20903316kGLJJJJIZL.LIZ();
                } else {
                    iLIZ = 0;
                }
                long jLJFF = 0;
                if (iLIZ > 0) {
                    C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                    if (c20903816kLLJIIIZ != null) {
                        jLJFF = c20903816kLLJIIIZ.LJFF();
                    }
                    str = toUserId;
                } else {
                    str = null;
                }
                HashMap map = new HashMap();
                map.put("pk_description", "routine");
                map.put("pk_activity_type", "");
                map.put("match_type", "single");
                if (C20901916k2.LJJIL() != null) {
                    InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
                    Intrinsics.checkNotNull(interfaceC20946916rILJJIL);
                    if (interfaceC20946916rILJJIL.LIZIZ() != null) {
                        InterfaceC20946916rI interfaceC20946916rILJJIL2 = C20901916k2.LJJIL();
                        Intrinsics.checkNotNull(interfaceC20946916rILJJIL2);
                        C20982116wy c20982116wyLIZIZ = interfaceC20946916rILJJIL2.LIZIZ();
                        Intrinsics.checkNotNull(c20982116wyLIZIZ);
                        c20982116wyLIZIZ.LIZ(map);
                    }
                }
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
                C20935816pV c20935816pV = new C20935816pV(c210257179oQR);
                c20935816pV.LJ(str);
                c20935816pV.LIZLLL(jLJFF);
                ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
                C20903916kM.LIZIZ(c20936016pX);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("match_cancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    if (C20901916k2.LJJIZ() != null && (interfaceC210069172iLJJIZ = C20901916k2.LJJIZ()) != null && interfaceC210069172iLJJIZ.B9() != null) {
                        InterfaceC210069172i interfaceC210069172iLJJIZ2 = C20901916k2.LJJIZ();
                        Intrinsics.checkNotNull(interfaceC210069172iLJJIZ2);
                        InterfaceC20961816th interfaceC20961816thB9 = interfaceC210069172iLJJIZ2.B9();
                        if (interfaceC20961816thB9 != null) {
                            interfaceC20961816thB9.LJFF(new C20962016tj(j, j3, 1, toUserId, secToUid, reqSrc, "", 0), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        };
        viewOnClickListenerC210118174f.c = this;
        viewOnClickListenerC210118174f.l = getCurrentRoom().getOwner();
        viewOnClickListenerC210118174f.o = getCurrentRoom().getId();
        viewOnClickListenerC210118174f.M = linkerMessage;
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(linkerMessage);
        Intrinsics.checkNotNull(iBattleLinkerInviteMessageExtraLIZ);
        if (iBattleLinkerInviteMessageExtraLIZ.getInviteRoom() != null) {
            IRoom inviteRoom = iBattleLinkerInviteMessageExtraLIZ.getInviteRoom();
            Intrinsics.checkNotNull(inviteRoom);
            viewOnClickListenerC210118174f.f4353m = inviteRoom.getOwner();
        }
        viewOnClickListenerC210118174f.n = linkerMessage.getLinkerId();
        viewOnClickListenerC210118174f.s = iBattleLinkerInviteMessageExtraLIZ.getInviteRoom();
        viewOnClickListenerC210118174f.r = iBattleLinkerInviteMessageExtraLIZ.getTips();
        viewOnClickListenerC210118174f.f4354t = (int) iBattleLinkerInviteMessageExtraLIZ.getInviteType();
        viewOnClickListenerC210118174f.u = iBattleLinkerInviteMessageExtraLIZ.getExtra();
        viewOnClickListenerC210118174f.v = iBattleLinkerInviteMessageExtraLIZ.getTagList();
        viewOnClickListenerC210118174f.I = iBattleLinkerInviteMessageExtraLIZ;
        this.mFragment = viewOnClickListenerC210118174f;
        goToFragment(viewOnClickListenerC210118174f);
    }

    private void refuseInvite() {
        AnonymousClass1754 anonymousClass1754;
        long jLIZJ;
        String interactIdStr;
        ILinkerInviteContent invite;
        ILinkMicInfo fromLinkMicInfo;
        if (this.initialType == 1 && (anonymousClass1754 = this.mFragment) != null) {
            if (anonymousClass1754 instanceof ViewOnClickListenerC210118174f) {
                ViewOnClickListenerC210118174f viewOnClickListenerC210118174f = (ViewOnClickListenerC210118174f) anonymousClass1754;
                IBaseUser iBaseUser = viewOnClickListenerC210118174f.f4353m;
                if (iBaseUser != null) {
                    ((AbstractC210098173l) viewOnClickListenerC210118174f.e).LJI(2, viewOnClickListenerC210118174f.n, viewOnClickListenerC210118174f.o, iBaseUser);
                }
                ((AbstractC210098173l) viewOnClickListenerC210118174f.e).LJFF();
            } else if (anonymousClass1754 instanceof ViewOnClickListenerC210119174g) {
                ViewOnClickListenerC210119174g viewOnClickListenerC210119174g = (ViewOnClickListenerC210119174g) anonymousClass1754;
                int i = viewOnClickListenerC210119174g.p;
                if (i == 1) {
                    InterfaceC20961816th interfaceC20961816th = viewOnClickListenerC210119174g.C;
                    Intrinsics.checkNotNull(interfaceC20961816th);
                    interfaceC20961816th.LIZJ(new C20987116xm(7, BizType.AnchorLink.ordinal(), viewOnClickListenerC210119174g.u, viewOnClickListenerC210119174g.v, 2, viewOnClickListenerC210119174g.r, viewOnClickListenerC210119174g.s, Boolean.FALSE, Integer.valueOf(viewOnClickListenerC210119174g.GV()), viewOnClickListenerC210119174g.HV(), viewOnClickListenerC210119174g.F, "", viewOnClickListenerC210119174g.G, null), null);
                    ViewOnClickListenerC210119174g.PV(viewOnClickListenerC210119174g, "reject");
                } else if (i == 2) {
                    InterfaceC20961816th interfaceC20961816th2 = viewOnClickListenerC210119174g.C;
                    Intrinsics.checkNotNull(interfaceC20961816th2);
                    C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                    if (c20903816kLLJIIIZ != null) {
                        jLIZJ = c20903816kLLJIIIZ.LIZJ();
                    } else {
                        jLIZJ = 0;
                    }
                    long j = viewOnClickListenerC210119174g.v;
                    String str = viewOnClickListenerC210119174g.r;
                    String str2 = viewOnClickListenerC210119174g.s;
                    ILinkerMessage iLinkerMessage = viewOnClickListenerC210119174g.D;
                    if (iLinkerMessage != null && (invite = iLinkerMessage.getInvite()) != null && (fromLinkMicInfo = invite.getFromLinkMicInfo()) != null) {
                        interactIdStr = fromLinkMicInfo.getInteractIdStr();
                    } else {
                        interactIdStr = null;
                    }
                    interfaceC20961816th2.LJII(new C20987816xt(7, str, jLIZJ, str2, j, 2, interactIdStr), null);
                    ViewOnClickListenerC210119174g.PV(viewOnClickListenerC210119174g, "reject");
                    viewOnClickListenerC210119174g.OV("2");
                } else if (i == 3) {
                    viewOnClickListenerC210119174g.RV(2);
                    ViewOnClickListenerC210119174g.PV(viewOnClickListenerC210119174g, "reject");
                }
                viewOnClickListenerC210119174g.c.dismiss();
                ((AbstractC210125174m) viewOnClickListenerC210119174g.e).LJ();
            }
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDefaultLeftButtonView$5(View view) {
        popTopFragment();
    }

    public void setInitFragment(AnonymousClass1754 anonymousClass1754) {
        this.initFragment = anonymousClass1754;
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

    private void updateFragment(AnonymousClass1754 anonymousClass1754) {
        executeAfterResumed(new ARunnableS174S0200000_43(this, anonymousClass1754, 7));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // X.InterfaceC210136174x
    public void setOutsideCancelable(final boolean z) {
        this.cancelOutSide = z;
        setCancelable(z);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.1757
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
    public void lambda$goToFragment$4(AnonymousClass1754 anonymousClass1754) {
        if (!this.fragmentStack.isEmpty() && this.fragmentStack.peek().d.equals(anonymousClass1754.d)) {
            return;
        }
        updateFragment(anonymousClass1754);
    }

    @Override // X.InterfaceC210136174x
    public void goToFragment(AnonymousClass1754 anonymousClass1754) {
        if (getDialog() != null && anonymousClass1754 != null) {
            this.cancelOutSide = true;
            executeAfterResumed(new ARunnableS174S0200000_43(this, anonymousClass1754, 8));
        }
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.presenter = new AnonymousClass1756();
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
    public /* synthetic */ void lambda$updateFragment$7(AnonymousClass1754 anonymousClass1754) {
        hideKeyBoard();
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        if (!this.fragmentStack.empty()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit, R.anim.ttlive_fragment_slide_enter, R.anim.ttlive_fragment_slide_exit);
        }
        if (anonymousClass1754 != null) {
            hideLastFragment(anonymousClass1754);
            fragmentTransactionBeginTransaction.add(R.id.hkp, anonymousClass1754);
            fragmentTransactionBeginTransaction.addToBackStack("link_dialog");
            this.fragmentStack.add(anonymousClass1754);
        } else {
            childFragmentManager.popBackStack();
            Fragment fragmentFindFragmentById = childFragmentManager.findFragmentById(R.id.hkp);
            if (fragmentFindFragmentById != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            }
            this.fragmentStack.pop();
            hideLastFragment(anonymousClass1754);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        updateHeight(anonymousClass1754);
    }

    private void updateHeight(AnonymousClass1754 anonymousClass1754) {
        if (anonymousClass1754 == null && (this.fragmentStack.isEmpty() || (anonymousClass1754 = this.fragmentStack.peek()) == null)) {
            return;
        }
        int iLIZJ = C1621630sBy.LIZJ(anonymousClass1754.wV());
        ViewGroup.LayoutParams layoutParams = this.fragmentContainer.getLayoutParams();
        if (!this.fragmentStack.empty() && !C20884316hC.LIZ()) {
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
            if (i != iLIZJ) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, iLIZJ);
                this.dialogHeightAnimator = valueAnimatorOfInt;
                valueAnimatorOfInt.addUpdateListener(new AUListenerS231S0200000_43(this, layoutParams, 1));
                this.dialogHeightAnimator.setDuration(300L).start();
            }
        } else {
            layoutParams.height = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void updateTitle(X.AnonymousClass1754 r8) {
        /*
            r7 = this;
            android.app.Dialog r0 = r7.getDialog()
            if (r0 == 0) goto Le1
            if (r8 == 0) goto Le1
            boolean r0 = r8.isViewValid()
            if (r0 == 0) goto Le1
            android.view.View r1 = r7.rootView
            r0 = 2131378530(0x7f0a4162, float:1.8377295E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            android.view.View r0 = r7.rootView
            r4 = 2131398548(0x7f0a8f94, float:1.8417896E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            r2 = 0
            r0.setVisibility(r2)
            android.view.ViewGroup r5 = r7.fragmentContainer
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            android.content.Context r0 = r7.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131107186(0x7f061d72, float:1.7826944E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r3.<init>(r0)
            r5.setBackground(r3)
            android.view.ViewGroup r5 = r8.BV()
            r3 = 8
            if (r5 == 0) goto Le2
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r6)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            r6.addView(r5, r1)
            android.widget.TextView r0 = r7.tvTitle
            r0.setVisibility(r3)
            android.view.View r0 = r7.rootView
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            int r0 = r8.AV(r5)
            r1.height = r0
            r1 = 2131394566(0x7f0a8006, float:1.840982E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r1)
            if (r0 == 0) goto Lf3
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r1)
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lf3
            android.view.View r0 = r7.rootView
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r0 = 1121189888(0x42d40000, float:106.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            r1.height = r0
            android.view.View r0 = r7.rootView
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            r0.setBackgroundColor(r2)
        L96:
            android.view.ViewGroup r0 = r7.leftLayout
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            android.view.ViewGroup r0 = r7.rightLayout
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            android.view.View r0 = r8.xV()
            if (r0 == 0) goto Laf
            android.view.ViewGroup r1 = r7.leftLayout
            android.view.View r0 = r8.xV()
            r1.addView(r0)
        Laf:
            android.view.View r0 = r8.zV()
            if (r0 == 0) goto Lbe
            android.view.ViewGroup r1 = r7.rightLayout
            android.view.View r0 = r8.zV()
            r1.addView(r0)
        Lbe:
            boolean r0 = X.C1641000shD.LIZ()
            if (r0 != 0) goto Ld2
            android.view.View r1 = r7.rootView
            if (r1 == 0) goto Ld2
            r0 = 2131378898(0x7f0a42d2, float:1.8378041E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r0.setVisibility(r3)
        Ld2:
            java.lang.Boolean r0 = r8.CV()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le1
            android.view.View r0 = r7.viewShadow
            r0.setVisibility(r2)
        Le1:
            return
        Le2:
            android.widget.TextView r0 = r7.tvTitle
            r0.setVisibility(r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r6)
            android.widget.TextView r1 = r7.tvTitle
            java.lang.String r0 = r8.getTitle()
            r1.setText(r0)
        Lf3:
            android.view.View r0 = r7.rootView
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            int r0 = r8.AV(r5)
            r1.height = r0
            android.view.View r0 = r7.rootView
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            r0 = 2131255907(0x7f086263, float:1.8128586E38)
            android.graphics.drawable.Drawable r0 = X.C1621630sBy.LJIIJJI(r0)
            r1.setBackground(r0)
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog.updateTitle(X.1754):void");
    }

    public static C20872816fL builder(DataCenter dataCenter, LifecycleOwner lifecycleOwner) {
        return new C20872816fL(dataCenter, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateHeight$8(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.fragmentContainer, layoutParams);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getChildFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: X.1758
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                this.a.lambda$onViewCreated$1();
            }
        });
        if (this.fragmentStack.empty()) {
            initFragment();
        }
        String string = getString(R.string.__res_0x7f11a296);
        KProperty<Object>[] kPropertyArr = AnonymousClass1768.LIZ;
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        AnonymousClass1768.LJJIIZI.setValue(null, AnonymousClass1768.LIZ[30], string);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.1759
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3be2, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        this.leftLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.odj);
        this.rightLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.of9);
        this.fragmentContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.hkp);
        this.viewShadow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._4qo_res_0x7f0ac748);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.ssz);
        this.outside = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.outside, new ACListenerS80S0100000_43(this, 159));
        return this.rootView;
    }
}
