package X;

import Y.ACListenerS30S0200000_17;
import Y.AObjectS175S0100000_38;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.experiment.ProfileHotFilterExperiment;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileVideoCoverClickOpt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.PandaVideoCover;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileBannerLayout;
import com.ss.android.ugc.aweme.profile.ui.widget.UnderCoverContainerDelegateView;
import com.ss.android.ugc.aweme.profile.widgets.NoticeConstraintLayout;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19295410Ub extends C10TV implements ByteXGenericLifecycleObserver {
    public static final float u = PandaViewUtils.LJIIL(12.0f);
    public View d;
    public PandaHeaderAvatar e;
    public PandaHeaderValueArea f;
    public C19297510Uw g;
    public C19283710Po h;
    public View i;
    public View j;
    public User k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f3920m;
    public View n;
    public C836410Wkm o;
    public int p;
    public View q;
    public NoticeConstraintLayout r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public UnderCoverContainerDelegateView f3921t;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeader";
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        View view = this.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            return null;
        }
        return view;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        UnderCoverContainerDelegateView underCoverContainerDelegateView = this.f3921t;
        if (underCoverContainerDelegateView != null) {
            underCoverContainerDelegateView.setEnable(true);
        }
        LJLIIIL(1.0f);
        LJJZZIII(null);
        this.k = null;
    }

    public final void LJJLJ() {
        ViewGroup.LayoutParams layoutParams;
        int iRoundToInt;
        IPadUIService.Companion companion = IPadUIService.LIZ;
        IPadUIService companion2 = companion.getInstance();
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iLJIIL = companion2.LJIIL(DuxWindowAdaptManager.LJIIIZ(), "profile");
        if (!companion.getInstance().LJIILJJIL()) {
            return;
        }
        View view = this.f3920m;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            C19295710Ue c19295710Ue = (C19295710Ue) LJJIJ(C19295710Ue.class);
            if (c19295710Ue != null) {
                iRoundToInt = c19295710Ue.LJJZ();
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            layoutParams.height = iRoundToInt;
        }
        View view2 = this.n;
        if (view2 != null) {
            if (iLJIIL < 2) {
                Intrinsics.checkNotNull(view2);
                view2.setVisibility(0);
            } else {
                PandaVideoCover pandaVideoCover = (PandaVideoCover) LJJIJ(PandaVideoCover.class);
                if (pandaVideoCover != null && (pandaVideoCover.k || pandaVideoCover.j)) {
                    View view3 = this.n;
                    Intrinsics.checkNotNull(view3);
                    view3.setVisibility(0);
                } else {
                    View view4 = this.n;
                    Intrinsics.checkNotNull(view4);
                    view4.setVisibility(8);
                }
            }
        }
        View view5 = this.q;
        if (view5 != null) {
            if (iLJIIL < 2) {
                Intrinsics.checkNotNull(view5);
                view5.setAlpha(1.0f);
            } else {
                Intrinsics.checkNotNull(view5);
                view5.setAlpha(0.0f);
            }
        }
    }

    public final void LJJLJLI(int i) {
        View view = this.n;
        if (view != null) {
            view.setBackgroundColor(i);
        }
        View view2 = this.n;
        if (view2 != null) {
            view2.invalidate();
        }
    }

    public final void LJJZ(C10TV c10tv) {
        User user;
        if (AnonymousClass0194.LIZIZ.LIZIZ() && (user = LJJIZ().LJIILIIL().LJIIIIZZ) != null) {
            c10tv.LJJII(user);
        }
    }

    public final void LJLI(float f) {
        if (C10W6.LJJI(this.k) || C10W6.LJIIZILJ(this.k)) {
            LJLIIIL(f);
        }
    }

    public final void LJLIIIL(float f) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        C19297510Uw c19297510Uw = this.g;
        if (c19297510Uw != null && (linearLayout2 = c19297510Uw.d) != null) {
            linearLayout2.setAlpha(f);
        }
        C19283710Po c19283710Po = this.h;
        if (c19283710Po != null && (linearLayout = c19283710Po.e) != null) {
            linearLayout.setAlpha(f);
        }
        C836410Wkm c836410Wkm = this.o;
        if (c836410Wkm != null) {
            c836410Wkm.setAlpha((int) (f * 255));
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        boolean z;
        float alpha;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(user, "user");
        this.k = user;
        if (C10RI.LJIIJJI(user) == null && C10RI.LJIIJ(user) == null) {
            z = false;
        } else {
            z = true;
        }
        UnderCoverContainerDelegateView underCoverContainerDelegateView = this.f3921t;
        if (underCoverContainerDelegateView != null) {
            underCoverContainerDelegateView.setEnable(!z);
        }
        if (C10W6.LJJI(user) || C10W6.LJIIZILJ(user)) {
            C19297510Uw c19297510Uw = this.g;
            if (c19297510Uw != null && (linearLayout = c19297510Uw.d) != null) {
                alpha = linearLayout.getAlpha();
            } else {
                alpha = 1.0f;
            }
            LJLI(alpha);
        }
        LJJLJ();
    }

    public final void LJL(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int iRoundToInt;
        View view = this.f3920m;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            C19295710Ue c19295710Ue = (C19295710Ue) LJJIJ(C19295710Ue.class);
            if (c19295710Ue != null) {
                iRoundToInt = c19295710Ue.LJJZ();
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            layoutParams.height = iRoundToInt;
        }
        if (z) {
            View view2 = this.f3920m;
            if (view2 != null) {
                view2.setBackground(new C19285910Qk(C19297110Us.LIZJ(), 0.4f));
            }
            LJJLJLI(C19297110Us.LIZJ());
            ViewUtils.LJIILLIIL(this.f3920m);
            return;
        }
        ViewUtils.LJ(this.f3920m);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0118 A[Catch: Exception -> 0x016e, TryCatch #1 {Exception -> 0x016e, blocks: (B:58:0x0112, B:60:0x0118, B:62:0x0122, B:64:0x0130, B:65:0x0143, B:67:0x014d, B:69:0x015b), top: B:76:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0143 A[Catch: Exception -> 0x016e, TryCatch #1 {Exception -> 0x016e, blocks: (B:58:0x0112, B:60:0x0118, B:62:0x0122, B:64:0x0130, B:65:0x0143, B:67:0x014d, B:69:0x015b), top: B:76:0x0112 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0100 -> B:53:0x0105). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZZIII(com.ss.android.ugc.aweme.profile.model.User r14) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19295410Ub.LJJZZIII(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup == null) {
            View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b8b, LJJJLIIL());
            if (viewLJII != null) {
                this.d = viewLJII;
            } else {
                throw new RuntimeException("PandaHeader not mPandaView");
            }
        } else {
            this.d = viewGroup;
        }
        View view2 = this.d;
        KeyEvent.Callback callback = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s01);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(C19297110Us.LIZ());
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewLJJJJZ = LJJJJZ();
        if (viewLJJJJZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZ, R.id.s02);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewLJJJJZ2 = LJJJJZ();
        if (viewLJJJJZ2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZ2, R.id.s0y);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view3 = null;
        }
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.uvr);
        View view4 = this.d;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view4 = null;
        }
        this.f3920m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.o_1_res_0x7f0a6597);
        View view5 = this.d;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view5 = null;
        }
        this.r = (NoticeConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.u0m);
        View view6 = this.d;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view6 = null;
        }
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.fdq);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.BGPrimary);
        if (ProfileVideoCoverClickOpt.LIZ()) {
            View view7 = this.d;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                view7 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._4d6_res_0x7f0ac54f);
            this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS30S0200000_17(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this, 5));
            }
        }
        View view8 = this.d;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view8 = null;
        }
        UnderCoverContainerDelegateView underCoverContainerDelegateView = (UnderCoverContainerDelegateView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.s07);
        this.f3921t = underCoverContainerDelegateView;
        if (underCoverContainerDelegateView != null) {
            underCoverContainerDelegateView.setPandaZoo(LJJIZ());
        }
        View view9 = this.d;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view9 = null;
        }
        ConstraintHelper constraintHelper = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.b5j);
        if (constraintHelper != null) {
            constraintHelper.setReferencedIds(new int[]{R.id.s0z, R.id.s0__res_0x7f0a7d3b});
        }
        LJJZZIII(null);
        if (LJJJLIIL()) {
            View view10 = this.d;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                view10 = null;
            }
            this.e = (PandaHeaderAvatar) LJJLIIIIJ(PandaHeaderAvatarMy.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.s0z));
            PandaViewUtils.LJIILIIL(this.q, DuxUnitExtensionKt.dp2px(16));
            C19295510Uc.LIZLLL(LJJJJZ(), new ALambdaS563S0200000_38(this, activity, 73));
        } else {
            View view11 = this.d;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                view11 = null;
            }
            this.e = (PandaHeaderAvatar) LJJLIIIIJ(PandaHeaderAvatarUser.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.s0z));
            if (ProfileHotFilterExperiment.LIZ()) {
                LJJLIIIIJ(C10T9.class, activity, this.r);
            }
        }
        View view12 = this.d;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view12 = null;
        }
        this.h = (C19283710Po) LJJLIIIIJ(C19283710Po.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.s08));
        View view13 = this.d;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view13 = null;
        }
        LJJLIIIIJ(C19285710Qi.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.s0__res_0x7f0a7d3b));
        C19295510Uc.LIZLLL(LJJJJZ(), new ALambdaS563S0200000_38(this, activity, 74));
        if (LJJJLIIL()) {
            C19295510Uc.LIZLLL(LJJJJZ(), new ALambdaS563S0200000_38(this, activity, 75));
        } else {
            View view14 = this.d;
            if (view14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                view14 = null;
            }
            this.f = (PandaHeaderValueArea) LJJLIIIIJ(PandaHeaderValueArea.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.s0_));
        }
        View view15 = this.d;
        if (view15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view15 = null;
        }
        this.g = (C19297510Uw) LJJLIIIIJ(C19297510Uw.class, activity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.s0v));
        KeyEvent.Callback callback2 = this.d;
        if (callback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
        } else {
            callback = callback2;
        }
        LJJLIIIIJ(PandaTabLayout.class, activity, (ViewGroup) callback);
        if (IPadUIService.LIZ.getInstance().LJIILJJIL() && (view = this.i) != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10Uf
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view16, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    View view17;
                    C19295710Ue c19295710Ue;
                    int top;
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        C19295410Ub c19295410Ub = this.a;
                        c19295410Ub.getClass();
                        if (IPadUIService.LIZ.getInstance().LJIILJJIL() && (view17 = c19295410Ub.i) != null && (c19295710Ue = (C19295710Ue) c19295410Ub.LJJIJ(C19295710Ue.class)) != null && (top = view17.getTop() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) != c19295710Ue.g && top >= 0) {
                            if (C19295710Ue.LJL()) {
                                c19295710Ue.g = top;
                            } else {
                                c19295710Ue.g = c19295710Ue.LJJZ();
                            }
                            ProfileBannerLayout profileBannerLayout = c19295710Ue.e;
                            ProfileBannerLayout profileBannerLayout2 = null;
                            if (profileBannerLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                                profileBannerLayout = null;
                            }
                            int iLJJZZIII = c19295710Ue.LJJZZIII();
                            ViewGroup.LayoutParams layoutParams = profileBannerLayout.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = iLJJZZIII;
                            }
                            c19295710Ue.i = C10W6.LJJI(c19295710Ue.f);
                            ProfileBannerLayout profileBannerLayout3 = c19295710Ue.e;
                            if (profileBannerLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                            } else {
                                profileBannerLayout2 = profileBannerLayout3;
                            }
                            profileBannerLayout2.setData(new C10V1(c19295710Ue.f, c19295710Ue.LJJJLIIL(), false, c19295710Ue, c19295710Ue.h, c19295710Ue.LJJZZIII(), c19295710Ue.LJJIL().LJIIIZ, c19295710Ue.LJJIL().LJIIJ, c19295710Ue.LJJIL().LJIIJJI, c19295710Ue.LJJJLL(), C19295710Ue.LJL()));
                        }
                    }
                }
            });
        }
        LJJLIL(new AObjectS175S0100000_38(this, 139));
        LJJLIIIJILLIZJL(this);
        LJJLIIIJLLLLLLLZ(new AObjectS175S0100000_38(this, 141));
        return LJJJJZ();
    }
}
