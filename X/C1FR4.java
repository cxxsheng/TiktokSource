package X;

import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.android.ug.legacy.bargain.BargainCountdownTaskManager;
import com.bytedance.android.ug.legacy.bargain.BargainNetworkHelper;
import com.bytedance.android.ug.legacy.bargain.IBargainService$Page;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FR4, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FR4 implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int f = 0;
    public final LifecycleOwner a;
    public final FragmentActivity b;
    public final IBargainService$Page c;
    public final C1FR8 d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.e = false;
        C1FR8 c1fr8 = this.d;
        c1fr8.getClass();
        BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
        CopyOnWriteArrayList<C1FR7> copyOnWriteArrayList = BargainCountdownTaskManager.LIZIZ;
        copyOnWriteArrayList.remove(c1fr8);
        if (copyOnWriteArrayList.size() == 0) {
            BargainCountdownTaskManager.LIZIZ();
            BargainCountdownTaskManager.LJI();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.e = false;
        C1FR8 c1fr8 = this.d;
        c1fr8.getClass();
        BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
        CopyOnWriteArrayList<C1FR7> copyOnWriteArrayList = BargainCountdownTaskManager.LIZIZ;
        copyOnWriteArrayList.remove(c1fr8);
        if (copyOnWriteArrayList.size() == 0) {
            BargainCountdownTaskManager.LIZIZ();
            BargainCountdownTaskManager.LJI();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (!AccountProxyService.get().userService().isLogin()) {
            return;
        }
        this.e = true;
        C1FR8 c1fr8 = this.d;
        c1fr8.getClass();
        BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
        if (!((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            BargainCountdownTaskManager.LIZIZ();
        }
        CopyOnWriteArrayList<C1FR7> copyOnWriteArrayList = BargainCountdownTaskManager.LIZIZ;
        if (!copyOnWriteArrayList.contains(c1fr8)) {
            copyOnWriteArrayList.add(c1fr8);
            BargainCountdownTaskManager.LIZ();
        }
        Long l = BargainCountdownTaskManager.LJIIJ;
        if (l != null) {
            Iterator<C1FR7> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1FR7 next = it.next();
                l.longValue();
                next.LIZ();
            }
        }
    }

    public final boolean LIZ() {
        IAccountUserService iAccountUserServiceUserService;
        KeyEventDispatcher.Component component = this.b;
        if (component == null) {
            return false;
        }
        IBargainService$Page iBargainService$Page = this.c;
        if (iBargainService$Page == IBargainService$Page.MainPage) {
            if (component instanceof IMainActivity) {
                Intrinsics.checkNotNull(component, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainActivity");
                if (((IMainActivity) component).getCurFragment() instanceof InterfaceC2209291BSa) {
                    EzHomePage ezHomePage = EzHomePage.INSTANCE;
                    IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
                    if (iMFPageAbility != null) {
                        if (!iMFPageAbility.onFeedPage()) {
                            if (iMFPageAbility.mM()) {
                                IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                                if (iAccountServiceLIZLLL == null || (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) == null || !iAccountUserServiceUserService.isLogin()) {
                                }
                            }
                        }
                        return true;
                    }
                    if (this.b != null) {
                        IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
                        if (iMFPageAbility2 != null && iMFPageAbility2.F80()) {
                            return false;
                        }
                        IMFPageAbility iMFPageAbility3 = ezHomePage.getIMFPageAbility();
                        if (iMFPageAbility3 != null && iMFPageAbility3.z70()) {
                            return false;
                        }
                    }
                    if (FamiliarTabService.INSTANCE.baseService().LLILL()) {
                        return true;
                    }
                }
            }
        } else if (iBargainService$Page == IBargainService$Page.SecondNearbyPage) {
            if (component instanceof IMainActivity) {
                Intrinsics.checkNotNull(component, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainActivity");
                if (NearbyServiceImpl.LIZIZ().LLJJ(((IMainActivity) component).getCurFragment())) {
                    return true;
                }
            }
        } else if (iBargainService$Page == IBargainService$Page.DetailPage) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1FR8] */
    public C1FR4(LifecycleOwner lifecycleOwner, FragmentActivity fragmentActivity, IBargainService$Page currentPage) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        this.a = lifecycleOwner;
        this.b = fragmentActivity;
        this.c = currentPage;
        this.d = new C1FR7() { // from class: X.1FR8
            @Override // X.C1FR7
            public final void LIZ() {
            }

            @Override // X.C1FR7
            public final void LIZIZ(Function0<Unit> onAnimEnd) {
                Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
            }

            @Override // X.C1FR7
            public final void LIZJ(String taskName) {
                Intrinsics.checkNotNullParameter(taskName, "taskName");
            }

            @Override // X.C1FR7
            public final void LJ() {
            }

            @Override // X.C1FR7
            public final void LJFF() {
            }

            @Override // X.C1FR7
            public final void LJI() {
            }

            @Override // X.C1FR7
            public final void LIZLLL() {
                Task.callInBackground(new Callable() { // from class: X.08Ci
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        BargainNetworkHelper.LIZ(null);
                        return Unit.INSTANCE;
                    }
                });
            }
        };
        this.e = true;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
