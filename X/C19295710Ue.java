package X;

import Y.AObjectS175S0100000_38;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.model.ProfileUpstairsShopEntrance;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatar;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarMy;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser;
import com.ss.android.ugc.aweme.profile.ui.ProfileBannerLayout;
import com.ss.android.ugc.aweme.profile.ui.widget.UnderCoverContainerDelegateView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10Ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19295710Ue extends C10TV implements InterfaceC1652306Sg, ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final int f3922m = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 800.0f);
    public C19295410Ub d;
    public ProfileBannerLayout e;
    public User f;
    public int g = -1;
    public int h = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaProfileCover";
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        ProfileBannerLayout profileBannerLayout = this.e;
        if (profileBannerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            return null;
        }
        return profileBannerLayout;
    }

    public final int LJJZZIII() {
        if (LJL()) {
            return this.g;
        }
        return LJJZ();
    }

    public static boolean LJL() {
        IPadUIService.Companion companion = IPadUIService.LIZ;
        if (companion.getInstance().LJIILJJIL()) {
            IPadUIService companion2 = companion.getInstance();
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (companion2.LJIIL(DuxWindowAdaptManager.LJIIIZ(), "profile") >= 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1652306Sg
    public final void LIZJ() {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User user = this.f;
        if (user != null) {
            Intrinsics.checkNotNull(user);
            uid = user.getUid();
        } else {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
        eventMapBuilderNewBuilder.appendParam("action_type", "slide_top");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("head_image_action", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaProfileCover", "com.ss.android.ugc.aweme.profile.panda.PandaProfileCover", "onCoverSelect", "(I)V", "0");
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        if (!this.i) {
            boolean z = this.j;
        }
        LJLIIL(null);
        LJJLJ();
        ProfileBannerLayout profileBannerLayout = this.e;
        if (profileBannerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            profileBannerLayout = null;
        }
        profileBannerLayout.setMaskShowOrHide(true);
        this.f = null;
        this.l = false;
    }

    public final int LJJZ() {
        float f;
        float f2;
        if (LJL()) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        int i = this.h;
        if (i >= f3922m) {
            f = i;
            f2 = 0.4090909f;
        } else {
            f = i;
            f2 = 0.5625f;
        }
        return (int) (f * f2);
    }

    public final void LJLI() {
        String str;
        String groupId;
        if (LJJJLIIL()) {
            str = "personal_homepage_head_background_image";
        } else {
            str = "others_homepage_head_background_image";
        }
        String strLIZIZ = C10V9.LIZIZ(LJJJLIIL(), LJJJJLL());
        boolean zLJJJLIIL = LJJJLIIL();
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (LJJJJLI() == null) {
            groupId = null;
        } else {
            Aweme awemeLJJJJLI = LJJJJLI();
            Intrinsics.checkNotNull(awemeLJJJJLI);
            groupId = awemeLJJJJLI.getGroupId();
        }
        C10V9.LIZJ(this.f, "show_store_entrance", str, strLIZIZ, C10V9.LIZ(zLJJJLIIL, c19348710g6LJJJJLL, groupId));
    }

    public final void LJJLJ() {
        C19295410Ub c19295410Ub = this.d;
        ProfileBannerLayout profileBannerLayout = null;
        if (c19295410Ub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaHeader");
            c19295410Ub = null;
        }
        c19295410Ub.LJJLJLI(C19297110Us.LIZ());
        ProfileBannerLayout profileBannerLayout2 = this.e;
        if (profileBannerLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
        } else {
            profileBannerLayout = profileBannerLayout2;
        }
        profileBannerLayout.setData(new C10V1(null, LJJJLIIL(), false, this, this.h, LJJZZIII(), LJJIL().LJIIIZ, LJJIL().LJIIJ, LJJIL().LJIIJJI, LJJJLL(), LJL()));
    }

    public final boolean LJLIL(User user) {
        IAvatarDecorationViewService.LIZ.getClass();
        if (AnonymousClass1087.LIZIZ(user)) {
            return false;
        }
        List<UrlModel> listLIZIZ = C19297110Us.LIZIZ(user);
        if (listLIZIZ != null && listLIZIZ.size() > 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1652306Sg
    public final void LJIILIIL(int i) {
        if (C10RI.LJIIJ(this.f) == null) {
            if (LJJJLIIL() || C10RI.LJIIJJI(this.f) == null) {
                C19295410Ub c19295410Ub = this.d;
                if (c19295410Ub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaHeader");
                    c19295410Ub = null;
                }
                c19295410Ub.LJJLJLI(i);
            }
        }
    }

    public final void LJLIIIL(int i) {
        PandaHeaderAvatar pandaHeaderAvatar;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout frameLayout;
        if (LJJJLIIL()) {
            pandaHeaderAvatar = (PandaHeaderAvatar) LJJIJ(PandaHeaderAvatarMy.class);
        } else {
            pandaHeaderAvatar = (PandaHeaderAvatar) LJJIJ(PandaHeaderAvatarUser.class);
        }
        ViewGroup.LayoutParams layoutParams = null;
        if (pandaHeaderAvatar != null && (frameLayout = pandaHeaderAvatar.g) != null) {
            layoutParams = frameLayout.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJLIIL(user);
        LJJLJLI(user);
        ProfileBannerLayout profileBannerLayout = this.e;
        ProfileBannerLayout profileBannerLayout2 = null;
        if (profileBannerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            profileBannerLayout = null;
        }
        profileBannerLayout.setMaskShowOrHide(true);
        IPadUIService.Companion companion = IPadUIService.LIZ;
        IPadUIService companion2 = companion.getInstance();
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iLJIIL = companion2.LJIIL(DuxWindowAdaptManager.LJIIIZ(), "profile");
        if (companion.getInstance().LJIILJJIL()) {
            if (iLJIIL < 2) {
                ProfileBannerLayout profileBannerLayout3 = this.e;
                if (profileBannerLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                } else {
                    profileBannerLayout2 = profileBannerLayout3;
                }
                profileBannerLayout2.setMaskShowOrHide(true);
            } else {
                ProfileBannerLayout profileBannerLayout4 = this.e;
                if (profileBannerLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                } else {
                    profileBannerLayout2 = profileBannerLayout4;
                }
                profileBannerLayout2.setMaskShowOrHide(false);
            }
        }
        this.l = true;
    }

    public final void LJLJI(int i) {
        ProfileBannerLayout profileBannerLayout = null;
        if (i >= 0) {
            ProfileBannerLayout profileBannerLayout2 = this.e;
            if (profileBannerLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                profileBannerLayout2 = null;
            }
            profileBannerLayout2.LJ(-i);
            ProfileBannerLayout profileBannerLayout3 = this.e;
            if (profileBannerLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            } else {
                profileBannerLayout = profileBannerLayout3;
            }
            profileBannerLayout.LIZJ(1.0f);
            return;
        }
        int iLJJZZIII = LJJZZIII();
        if (iLJJZZIII == 0) {
            return;
        }
        float f = ((i * (-1.0f)) / iLJJZZIII) + 1.0f;
        ProfileBannerLayout profileBannerLayout4 = this.e;
        if (profileBannerLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            profileBannerLayout4 = null;
        }
        profileBannerLayout4.LJ(0.0f);
        ProfileBannerLayout profileBannerLayout5 = this.e;
        if (profileBannerLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
        } else {
            profileBannerLayout = profileBannerLayout5;
        }
        profileBannerLayout.LIZJ(f);
    }

    public final void LJJLJLI(User user) {
        this.f = user;
        ProfileBannerLayout profileBannerLayout = this.e;
        ProfileBannerLayout profileBannerLayout2 = null;
        if (profileBannerLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            profileBannerLayout = null;
        }
        int iLJJZZIII = LJJZZIII();
        ViewGroup.LayoutParams layoutParams = profileBannerLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iLJJZZIII;
        }
        if (user != null) {
            boolean zLJJI = C10W6.LJJI(user);
            this.i = zLJJI;
            if (zLJJI) {
                C19295410Ub c19295410Ub = this.d;
                if (c19295410Ub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaHeader");
                    c19295410Ub = null;
                }
                c19295410Ub.getClass();
                if (C10W6.LJIIZILJ(user) || C10W6.LJJI(user)) {
                    c19295410Ub.LJJZZIII(user);
                }
                try {
                    ProfileBannerLayout profileBannerLayout3 = this.e;
                    if (profileBannerLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                    } else {
                        profileBannerLayout2 = profileBannerLayout3;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    profileBannerLayout2.setData(new C10V1(user, LJJJLIIL(), true, this, this.h, LJJZZIII(), LJJIL().LJIIIZ, LJJIL().LJIIJ, LJJIL().LJIIJJI, LJJJLL(), LJL()));
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan10", "makvscov", "java/lang/Throwable", ProfileManager.VERSION);
                    C10RI.LIZIZ(th);
                    return;
                }
            }
            boolean zLJIIZILJ = C10W6.LJIIZILJ(user);
            this.j = zLJIIZILJ;
            if (zLJIIZILJ) {
                C19295410Ub c19295410Ub2 = this.d;
                if (c19295410Ub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaHeader");
                    c19295410Ub2 = null;
                }
                c19295410Ub2.getClass();
                if (C10W6.LJIIZILJ(user) || C10W6.LJJI(user)) {
                    c19295410Ub2.LJJZZIII(user);
                }
                try {
                    ProfileBannerLayout profileBannerLayout4 = this.e;
                    if (profileBannerLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                    } else {
                        profileBannerLayout2 = profileBannerLayout4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    profileBannerLayout2.setData(new C10V1(user, LJJJLIIL(), false, this, this.h, LJJZZIII(), LJJIL().LJIIIZ, LJJIL().LJIIJ, LJJIL().LJIIJJI, LJJJLL(), LJL()));
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.pan10", "maklvcov", "java/lang/Throwable", ProfileManager.VERSION);
                    C10RI.LIZIZ(th);
                    return;
                }
            }
        }
        ProfileBannerLayout profileBannerLayout5 = this.e;
        if (profileBannerLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            profileBannerLayout5 = null;
        }
        profileBannerLayout5.setData(new C10V1(user, LJJJLIIL(), false, this, this.h, LJJZZIII(), LJJIL().LJIIIZ, LJJIL().LJIIJ, LJJIL().LJIIJJI, LJJJLL(), LJL()));
        User user2 = this.f;
        if (user2 != null) {
            Intrinsics.checkNotNull(user2);
            if (user2.getProfileUpstairsShopEntrance() != null) {
                User user3 = this.f;
                Intrinsics.checkNotNull(user3);
                ProfileUpstairsShopEntrance profileUpstairsShopEntrance = user3.getProfileUpstairsShopEntrance();
                Intrinsics.checkNotNull(profileUpstairsShopEntrance);
                if (!TextUtils.isEmpty(profileUpstairsShopEntrance.getGotoUrl()) && !this.k) {
                    C10V9.LJ(LJJJLIIL(), "upstairs_entrance_show", this.f, null);
                    this.k = true;
                    LJLI();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIL(com.ss.android.ugc.aweme.profile.model.User r9) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19295710Ue.LJLIIL(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup == null) {
            return null;
        }
        if (viewGroup instanceof ProfileBannerLayout) {
            C19295410Ub c19295410Ub = (C19295410Ub) LJJIJ(C19295410Ub.class);
            if (c19295410Ub != null) {
                this.d = c19295410Ub;
                ProfileBannerLayout profileBannerLayout = (ProfileBannerLayout) viewGroup;
                this.e = profileBannerLayout;
                profileBannerLayout.setIsMyProfileInMainTab(LJJJLL());
                C19295410Ub c19295410Ub2 = this.d;
                if (c19295410Ub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaHeader");
                    c19295410Ub2 = null;
                }
                UnderCoverContainerDelegateView underCoverContainerDelegateView = c19295410Ub2.f3921t;
                if (underCoverContainerDelegateView != null) {
                    ProfileBannerLayout profileBannerLayout2 = this.e;
                    if (profileBannerLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                        profileBannerLayout2 = null;
                    }
                    underCoverContainerDelegateView.setDelegateView(profileBannerLayout2);
                }
                LJJLJ();
                ProfileBannerLayout profileBannerLayout3 = this.e;
                if (profileBannerLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                    profileBannerLayout3 = null;
                }
                profileBannerLayout3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10Ug
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9 = i3 - i;
                        if (i9 != i7 - i5) {
                            this.a.h = i9;
                            if (!C10RI.LJIILIIL(r0.LJJIJIIJI())) {
                                C19295710Ue c19295710Ue = this.a;
                                c19295710Ue.LJLIIL(c19295710Ue.f);
                            }
                        }
                    }
                });
                LJJLIIIJILLIZJL(this);
                LJJLIIIJLLLLLLLZ(new AObjectS175S0100000_38(this, 140));
                LJJLIIJ(new AObjectS175S0100000_38(this, 142));
                LJJLIL(new AObjectS175S0100000_38(this, 143));
                LJJLIIIJLLLLLLLZ(new AObjectS175S0100000_38(this, 153));
                ProfileBannerLayout profileBannerLayout4 = this.e;
                if (profileBannerLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
                    return null;
                }
                return profileBannerLayout4;
            }
            throw new RuntimeException("PandaProfileCover needs PandaHeader");
        }
        "need ProfileBannerLayout".toString();
        throw new IllegalArgumentException("need ProfileBannerLayout");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01fd  */
    @Override // X.InterfaceC1652306Sg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(int r25, android.view.View r26) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19295710Ue.LJIJJLI(int, android.view.View):void");
    }
}
