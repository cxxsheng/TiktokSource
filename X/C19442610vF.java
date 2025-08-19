package X;

import Y.ACListenerS19S0200000_6;
import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import Y.AObjectS336S0200000_28;
import Y.ARunnableS89S0300000_38;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.FollowRequestResult;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.10vF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19442610vF implements Observer<FollowStatus>, Function1<FollowStatus, Unit> {
    public final InterfaceC1382030lxW a;
    public final FragmentActivity b;
    public final InterfaceC19442910vI c;
    public User d;
    public InterfaceC19443510vO e;
    public InterfaceC19443110vK f;
    public InterfaceC880290YYm g;
    public C0BEF h;
    public boolean i;
    public final boolean j;
    public InterfaceC19443610vP k;
    public final Function0<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3965m;
    public final Observer<C19312810aJ> n;
    public InterfaceC19319110bK o;
    public boolean p;
    public final boolean q;
    public InterfaceC19443410vN r;
    public final PublishSubject s;

    /* renamed from: t, reason: collision with root package name */
    public String f3966t;

    public C19442610vF() {
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(FollowStatus followStatus) {
        onChanged(followStatus);
        return null;
    }

    public void LJI(C19312810aJ c19312810aJ) {
        if (c19312810aJ != null && TextUtils.equals(c19312810aJ.LIZ, this.d.getUid())) {
            this.d.setFollowerStatus(c19312810aJ.LIZJ);
            this.a.LJIIIZ(this.d.getFollowStatus(), c19312810aJ.LIZJ);
        }
    }

    public final void LJIIJJI(User user) {
        boolean z;
        C19309610Zn c19309610Zn = new C19309610Zn();
        C10ZF xPlanService = IMProxy.get().getXPlanService();
        FragmentActivity fragmentActivity = this.b;
        if (user.getFollowStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        xPlanService.LIZLLL(fragmentActivity, z, new ARunnableS89S0300000_38(this, user, c19309610Zn, 2), c19309610Zn);
    }

    public void LJ(User user) {
        if (this.d != null) {
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LIZIZ(this);
            iUserService.LJJJLL(this.n);
        }
        this.d = user;
        int followStatus = user.getFollowStatus();
        int i = 0;
        if (TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId())) {
            InterfaceC1382030lxW interfaceC1382030lxW = this.a;
            if (this.d.getFollowerStatus() == 1) {
                i = 1;
            }
            interfaceC1382030lxW.LJIIIZ(3, i);
            this.a.setOnClickListener(null);
            return;
        }
        InterfaceC1382030lxW interfaceC1382030lxW2 = this.a;
        if (this.d.getFollowerStatus() == 1) {
            i = 1;
        }
        interfaceC1382030lxW2.LJIIIZ(followStatus, i);
        IUserService iUserService2 = C556160Lkp.LIZ;
        iUserService2.LJJJ(C08CP.LIZ(new AObjectS327S0100000_38(this, 32)), this);
        iUserService2.LJIIZILJ(C08CP.LIZ(new AObjectS327S0100000_38(this, 33)), this.n);
        this.a.setOnClickListener(new ACListenerS19S0200000_6(user, this, 168));
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public void onChanged(FollowStatus followStatus) {
        if (followStatus != null && TextUtils.equals(followStatus.getUserId(), this.d.getUid())) {
            if (this.d.getFollowStatus() != followStatus.getFollowStatus()) {
                this.d.setFollowStatus(followStatus.getFollowStatus());
            }
            if (followStatus.getFollowStatus() == 0 && this.d.getNewFriendType() == 1) {
                this.d.setNewFriendType(2);
            }
            if (followStatus.getFollowerStatus() != -1 && followStatus.getFollowerStatus() != this.d.getFollowerStatus()) {
                this.d.setFollowerStatus(followStatus.getFollowerStatus());
            }
            InterfaceC19443110vK interfaceC19443110vK = this.f;
            if (interfaceC19443110vK != null) {
                interfaceC19443110vK.LIZIZ();
            }
            this.a.LJIIIZ(this.d.getFollowStatus(), this.d.getFollowerStatus());
            InterfaceC19443510vO interfaceC19443510vO = this.e;
            if (interfaceC19443510vO != null) {
                interfaceC19443510vO.LIZ(followStatus);
            }
            InterfaceC19443110vK interfaceC19443110vK2 = this.f;
            if (interfaceC19443110vK2 != null) {
                interfaceC19443110vK2.onFollowSuccess(followStatus);
            }
        }
    }

    public void LJIIJ(final User user) {
        String str;
        if (this.i) {
            LJIIIZ(user, true);
            return;
        }
        if ((user.getIsTop() || user.specialFollowStatus == 1) && user.getFollowStatus() == 1) {
            if (user.getIsTop()) {
                str = "Ta 是你的置顶，确认取消关注？";
            } else {
                str = "Ta 是你的特别关注，确认取消关注？";
            }
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            duxActionSheetBuilder.addHighlightAction("取消关注", new Function2() { // from class: X.10vM
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C19442610vF c19442610vF = this.a;
                    User user2 = user;
                    c19442610vF.getClass();
                    ((DialogFragment) obj2).dismiss();
                    c19442610vF.LJIIJJI(user2);
                    return null;
                }
            });
            duxActionSheetBuilder.LIZ = null;
            duxActionSheetBuilder.LIZIZ = str;
            duxActionSheetBuilder.build().show(this.b.getSupportFragmentManager(), "");
            return;
        }
        LJIIJJI(user);
    }

    public final void LJIIIIZZ(final User user) throws Resources.NotFoundException {
        this.f3966t = "follow_by_click";
        IAwemeHotsoonService iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class);
        user.getRegisterFrom();
        user.getAwemeHotsoonAuth();
        iAwemeHotsoonService.LJFF();
        InterfaceC19319110bK interfaceC19319110bK = this.o;
        if (interfaceC19319110bK != null && interfaceC19319110bK.isLoading() && this.p) {
            return;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), R.string.network_unavailable).show();
            return;
        }
        InterfaceC19443610vP interfaceC19443610vP = this.k;
        if (interfaceC19443610vP != null && interfaceC19443610vP.LIZ(user.getFollowStatus())) {
            return;
        }
        if (user.getFollowingListSecondaryInfoStruct() != null && user.getFollowingListSecondaryInfoStruct().getInformationPriority() == 16 && user.getFollowStatus() != 1 && user.getFollowStatus() != 2) {
            DuxToast.showToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11507f, (Drawable) null);
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            String string = this.b.getResources().getString(R.string.__res_0x7f113151);
            FragmentActivity fragmentActivity = this.b;
            String enterFrom = this.c.getEnterFrom();
            String enterMethod = this.c.getEnterMethod();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            AccountProxyService.showLogin(fragmentActivity, enterFrom, enterMethod, c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.10vJ
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    if (AccountProxyService.userService().isLogin()) {
                        this.b.LJIIJ(user);
                        this.b.getClass();
                    } else {
                        this.b.getClass();
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    this.b.getClass();
                }
            });
        } else {
            InterfaceC19443110vK interfaceC19443110vK = this.f;
            if (interfaceC19443110vK != null) {
                interfaceC19443110vK.LIZ();
            }
            LJIIJ(user);
        }
        InterfaceC880290YYm interfaceC880290YYm = this.g;
        if (interfaceC880290YYm != null) {
            interfaceC880290YYm.LIZ();
        }
    }

    public final void LJIIIZ(User user, boolean z) {
        String enterFrom;
        InterfaceC19442910vI interfaceC19442910vI = this.c;
        String previousPage = "";
        if (interfaceC19442910vI == null) {
            enterFrom = "";
        } else {
            enterFrom = interfaceC19442910vI.getEnterFrom();
        }
        InterfaceC19442910vI interfaceC19442910vI2 = this.c;
        if (interfaceC19442910vI2 != null) {
            previousPage = interfaceC19442910vI2.getPreviousPage();
        }
        C19391710n2.LIZIZ.LJIILIIL().wrapWithAlterDialog(z, this.b, user, new C19302610Wv(enterFrom, previousPage, user.getUid()), new AObjectS336S0200000_28(this, user, 2));
    }

    public final void LJII(int i, User user) {
        final int i2;
        boolean z;
        String json;
        int channelId;
        String enterFrom;
        int iLIZ;
        int iLIZIZ;
        int iLJFF;
        int i3;
        int iLIZLLL;
        Function0<Boolean> function0;
        boolean z2 = true;
        int iLIZ2 = 0;
        if (user.getFollowStatus() == 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        InterfaceC19442910vI interfaceC19442910vI = this.c;
        if (interfaceC19442910vI != null) {
            interfaceC19442910vI.LJ(i, user);
        }
        if (user.getFollowingListSecondaryInfoStruct() != null && user.getFollowingListSecondaryInfoStruct().getInformationPriority() == 16) {
            z = true;
        } else {
            z = false;
        }
        String strLIZJ = null;
        if (z) {
            HashMap map = new HashMap();
            map.put("invalid_user", "true");
            json = GsonUtil.toJson(map);
        } else {
            json = null;
        }
        final String uid = user.getUid();
        String secUid = user.getSecUid();
        int followerStatus = user.getFollowerStatus();
        String registerFrom = user.getRegisterFrom();
        user.getAwemeHotsoonAuth();
        C19471010zp c19471010zp = C19471010zp.LIZIZ;
        final InterfaceC19319110bK interfaceC19319110bKLIZJ = c19471010zp.LIZJ();
        this.o = interfaceC19319110bKLIZJ;
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(uid);
        c19358810hj.LIZIZ(secUid);
        c19358810hj.LIZ.LIZJ = i2;
        InterfaceC19442910vI interfaceC19442910vI2 = this.c;
        int iLIZIZ2 = -1;
        if (interfaceC19442910vI2 == null) {
            channelId = -1;
        } else {
            channelId = interfaceC19442910vI2.getChannelId();
        }
        c19358810hj.LIZ.LJIJ = channelId;
        InterfaceC19442910vI interfaceC19442910vI3 = this.c;
        if (interfaceC19442910vI3 == null) {
            enterFrom = "";
        } else {
            enterFrom = interfaceC19442910vI3.getEnterFrom();
        }
        c19358810hj.LIZ.LJI = enterFrom;
        InterfaceC19442910vI interfaceC19442910vI4 = this.c;
        if (interfaceC19442910vI4 == null) {
            iLIZ = 0;
        } else {
            iLIZ = interfaceC19442910vI4.LIZ();
        }
        c19358810hj.LIZ.LIZLLL = iLIZ;
        InterfaceC19442910vI interfaceC19442910vI5 = this.c;
        if (interfaceC19442910vI5 == null) {
            iLIZIZ = -1;
        } else {
            iLIZIZ = interfaceC19442910vI5.LIZIZ();
        }
        c19358810hj.LIZ.LJ = iLIZIZ;
        InterfaceC19442910vI interfaceC19442910vI6 = this.c;
        if (interfaceC19442910vI6 == null) {
            iLJFF = 0;
        } else {
            iLJFF = interfaceC19442910vI6.LJFF();
        }
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LJFF = iLJFF;
        c19358710hi.LJIIJJI = followerStatus;
        c19358710hi.LJIIL = null;
        if (this.f3965m || ((function0 = this.l) != null && function0.invoke().booleanValue())) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        c19358810hj.LIZ.LJIILIIL = i3;
        InterfaceC19442910vI interfaceC19442910vI7 = this.c;
        if (interfaceC19442910vI7 == null) {
            iLIZLLL = -1;
        } else {
            iLIZLLL = interfaceC19442910vI7.LIZLLL();
        }
        C19358710hi c19358710hi2 = c19358810hj.LIZ;
        c19358710hi2.LJIILJJIL = iLIZLLL;
        c19358710hi2.LJJ = registerFrom;
        c19358710hi2.getClass();
        User user2 = this.d;
        if (user2 == null || !user2.hideRecFollowButton) {
            z2 = false;
        }
        c19358710hi2.LJJI = z2;
        c19358710hi2.LJJIFFI = json;
        InterfaceC19442910vI interfaceC19442910vI8 = this.c;
        if (interfaceC19442910vI8 != null) {
            strLIZJ = interfaceC19442910vI8.LIZJ();
        }
        c19358810hj.LIZ.LJII = strLIZJ;
        interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
        User user3 = this.d;
        if (user3 != null) {
            boolean zIsSecret = user3.isSecret();
            InterfaceC19442910vI interfaceC19442910vI9 = this.c;
            if (interfaceC19442910vI9 != null) {
                iLIZ2 = interfaceC19442910vI9.LIZ();
            }
            InterfaceC19442910vI interfaceC19442910vI10 = this.c;
            if (interfaceC19442910vI10 != null) {
                iLIZIZ2 = interfaceC19442910vI10.LIZIZ();
            }
            c19471010zp.LJJIIJZLJL(i2, iLIZ2, iLIZIZ2, zIsSecret);
        }
        this.a.getLifeCycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.10vL
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                interfaceC19319110bKLIZJ.unBindView();
            }
        });
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.10vG
            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                InterfaceC19443410vN interfaceC19443410vN = this.c.r;
                if (interfaceC19443410vN != null) {
                    interfaceC19443410vN.onFollowSuccess(followStatus);
                }
                FollowRequestResult followRequestResult = new FollowRequestResult(uid, followStatus, null);
                followRequestResult.LIZ(this.c.f3966t);
                this.c.s.onNext(followRequestResult);
                this.c.f3966t = "";
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                if (i2 == 0) {
                    C819590Vyk.LJFF(this.c.b, exc, R.string.__res_0x7f11315b);
                } else {
                    C819590Vyk.LJFF(this.c.b, exc, R.string.__res_0x7f11316d);
                }
                InterfaceC19443110vK interfaceC19443110vK = this.c.f;
                if (interfaceC19443110vK != null) {
                    interfaceC19443110vK.onFollowFail(exc);
                }
                InterfaceC19443410vN interfaceC19443410vN = this.c.r;
                if (interfaceC19443410vN != null) {
                    interfaceC19443410vN.onFollowFail(exc);
                }
                FollowRequestResult followRequestResult = new FollowRequestResult(uid, null, exc);
                followRequestResult.LIZ(this.c.f3966t);
                this.c.s.onNext(followRequestResult);
                this.c.f3966t = "";
            }
        });
    }

    public C19442610vF(InterfaceC1382030lxW interfaceC1382030lxW, C19321610bj c19321610bj, Function0 function0) {
        this.j = true;
        this.n = new AObjectS175S0100000_38(this, 242);
        this.q = true;
        this.s = PublishSubject.create();
        this.f3966t = "";
        this.a = interfaceC1382030lxW;
        this.b = (FragmentActivity) ViewUtils.getActivity(interfaceC1382030lxW.getContext());
        this.c = c19321610bj;
        this.l = function0;
    }

    public C19442610vF(InterfaceC1382030lxW interfaceC1382030lxW, InterfaceC19442910vI interfaceC19442910vI, boolean z) {
        this.j = true;
        this.n = new AObjectS175S0100000_38(this, 242);
        this.q = true;
        this.s = PublishSubject.create();
        this.f3966t = "";
        this.a = interfaceC1382030lxW;
        this.b = (FragmentActivity) ViewUtils.getActivity(interfaceC1382030lxW.getContext());
        this.c = interfaceC19442910vI;
        this.f3965m = z;
    }
}
