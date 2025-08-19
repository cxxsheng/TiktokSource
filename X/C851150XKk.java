package X;

import O.O;
import X.C0XHH;
import X.C0XP6;
import X.C851150XKk;
import Y.AObjectS157S0100000_19;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.SideBarNotificationCellComponent;
import com.ss.android.ugc.aweme.sidebar.viewmodel.ProfileSideBarViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0XKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851150XKk implements InterfaceC829820Wa9, ByteXGenericLifecycleObserver {
    public final ProfileSideBarFragment a;
    public final LiteComponentManager<BaseSideBarCellComponent> b;
    public final LiteComponentManager<BaseSideBarCellComponent> c;
    public final List<InterfaceC565180LzN> d;
    public final String e;
    public final Lazy f;
    public final ProfileSideBarViewModel g;

    @Override // X.InterfaceC851170XKm
    public final int LIZ() {
        return -1;
    }

    @Override // X.C0XJ0
    public final String LJI() {
        return "";
    }

    @Override // X.C0XJ0
    public final String LJIIL() {
        return "";
    }

    @Override // X.InterfaceC851170XKm
    public final C0WY0 LJIL() {
        return null;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJ(String businessId, String businessScene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
    }

    @Override // X.C0XJ0
    public final String LJJIIJZLJL() {
        return "";
    }

    @Override // X.C0XJ0
    public final boolean LJJIIZI() {
        return false;
    }

    @Override // X.C0XJ0
    public final void LJJIJLIJ(String businessId, String text, IHomePageBubbleListener iHomePageBubbleListener, String str) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJI(Object obj, String businessId, String key) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJLI(String str, boolean z) {
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJLL(AObjectS157S0100000_19 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJJZ(InterfaceC565180LzN interfaceC565180LzN) {
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJJLZIJ(String businessId, String key, LifecycleOwner lifecycleOwner, Observer<Object> observer) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.C0XJ0
    public final void LJJLIIIIJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJ(String str, String targetBusinessId, boolean z) {
        Intrinsics.checkNotNullParameter(targetBusinessId, "targetBusinessId");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIIJLJLI(SideBarNotificationCellComponent self) {
        Intrinsics.checkNotNullParameter(self, "self");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLIIJ(String enterFrom, String enterEntrancePendantStatus, String businessId, String componentId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterEntrancePendantStatus, "enterEntrancePendantStatus");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLIL(AObjectS157S0100000_19 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC851170XKm
    public final void LLD(C852460XPl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC851170XKm
    public final void x1(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    @Override // X.C0XJ0
    public final long LJJJJIZL() {
        return this.a.h;
    }

    @Override // X.C0XJ0
    public final String getEnterFrom() {
        return this.a.getEnterFrom();
    }

    @Override // X.C0XJ0
    public final String getEnterMethod() {
        return this.a.g;
    }

    @Override // X.C0XJ0
    public final C0XOJ LJJIL() {
        return new C0XOJ(0L, "", null);
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJIILIIL() {
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.f.getValue();
        if (abstractC21633419ej != null) {
            return abstractC21633419ej.isCurrentPager(this.e);
        }
        return false;
    }

    @Override // X.C0XJ0
    public final long LJJLI() {
        long j = this.a.h;
        if (j <= 0) {
            C0XP6 c0xp6 = C0XP6.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("durationAfterEnterSideBar, enterTimeStamp:");
            sb.append(j);
            sb.append(", sidebar is opened:");
            sb.append(LJIILIIL());
            c0xp6.LIZJ("ProfileSideBarAbility", StringBuilderCache.release(sb));
            return 0L;
        }
        return SystemClock.elapsedRealtime() - j;
    }

    @Override // X.InterfaceC851170XKm
    public final boolean LJJIJL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return false;
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLJJLL(InterfaceC565180LzN interfaceC565180LzN) {
        LJIJJLI(null, interfaceC565180LzN);
    }

    @Override // X.InterfaceC851170XKm
    public final void LJLL(boolean z) {
        this.a.vV(0L, z);
    }

    @Override // X.C0XJ0
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // X.C0XJ0
    public final void LJJLL(final String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.sidebar.ability.ProfileSideBarAbility$removeComponent$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                Pair pair;
                ViewParent parent;
                ViewGroup viewGroup;
                List<String> listEmptyList;
                C0XP6.LIZIZ.LIZJ("ProfileSideBarAbility", O.C("Remove Component:", businessId));
                C851150XKk c851150XKk = this;
                String str = businessId;
                try {
                    objCreateFailure = null;
                    if (c851150XKk.b.LIZIZ(str) != null) {
                        pair = new Pair(c851150XKk.b.LIZIZ(str), c851150XKk.b);
                    } else if (c851150XKk.c.LIZIZ(str) != null) {
                        pair = new Pair(c851150XKk.c.LIZIZ(str), c851150XKk.c);
                    } else {
                        pair = new Pair(null, null);
                    }
                    BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) pair.getFirst();
                    LiteComponentManager liteComponentManager = (LiteComponentManager) pair.getSecond();
                    if (baseSideBarCellComponent != 0) {
                        if ((baseSideBarCellComponent instanceof C0XHH) && ((C0XHH) baseSideBarCellComponent).LJIJI() >= 0) {
                            ((C0XHH) baseSideBarCellComponent).LJIIIIZZ(new ALambdaS851S0100000_20(baseSideBarCellComponent, 715));
                        } else {
                            View viewLJJ = BaseSideBarCellComponent.LJJ(baseSideBarCellComponent);
                            if (viewLJJ != null) {
                                parent = viewLJJ.getParent();
                            } else {
                                parent = null;
                            }
                            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLJJ);
                                if (viewGroup.getChildCount() <= 0) {
                                    ViewExtensionsKt.LJIIIZ(viewGroup);
                                }
                            }
                            baseSideBarCellComponent.LJII();
                            baseSideBarCellComponent.LJIIIZ();
                        }
                        if (liteComponentManager != null) {
                            liteComponentManager.LIZLLL(str);
                        }
                        ProfileSideBarViewModel profileSideBarViewModel = c851150XKk.g;
                        if (profileSideBarViewModel != null) {
                            listEmptyList = profileSideBarViewModel.b;
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                        } else {
                            listEmptyList = null;
                        }
                        if (TypeIntrinsics.isMutableList(listEmptyList) && listEmptyList != null) {
                            objCreateFailure = Boolean.valueOf(listEmptyList.remove(str));
                        }
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.abi.ProfileSideBarAbility$removeComponent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C0XP6.LIZIZ.LIZIZ("ProfileSideBarAbility", "HomeSideBar#removeComponent", thM1869exceptionOrNullimpl);
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HomeSideBar#removeComponent");
                }
            }
        });
    }

    @Override // X.C0XJ0
    public final int LJLLI(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (this.b.LIZIZ(businessId) != null) {
            return 1;
        }
        if (this.c.LIZIZ(businessId) != null) {
            return 2;
        }
        return -1;
    }

    @Override // X.C0XJ0
    public final void setEnterMethod(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // X.InterfaceC851170XKm
    public final void LJJLJ(String method, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
        LJLL(z);
    }

    @Override // X.InterfaceC851170XKm
    public final void LJIJJLI(final LifecycleOwner lifecycleOwner, InterfaceC565180LzN interfaceC565180LzN) {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        Lifecycle.State currentState2 = null;
        if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle2.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState != Lifecycle.State.DESTROYED && !CollectionsKt___CollectionsKt.contains(this.d, interfaceC565180LzN)) {
            if (interfaceC565180LzN != null) {
                ((ArrayList) this.d).add(interfaceC565180LzN);
                if (lifecycleOwner != null) {
                    final WeakReference weakReference = new WeakReference(interfaceC565180LzN);
                    lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this, lifecycleOwner, weakReference) { // from class: X.0UqF
                        public final LifecycleOwner a;
                        public final WeakReference<InterfaceC565180LzN> b;
                        public final /* synthetic */ C851150XKk c;

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                            Intrinsics.checkNotNullParameter(source, "source");
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED && this.b.get() != null) {
                                this.c.getClass();
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(lifecycleOwner, "mOwner");
                            Intrinsics.checkNotNullParameter(weakReference, "mWrapped");
                            this.c = this;
                            this.a = lifecycleOwner;
                            this.b = weakReference;
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current lifecycle state:");
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState2 = lifecycle.getCurrentState();
        }
        sb.append(currentState2);
        sb.append(", or has contained this listener");
        c0xp6.LIZ("ProfileSideBarAbility", StringBuilderCache.release(sb));
    }

    public C851150XKk(ProfileSideBarFragment fragment, C0XG6 componentManager, C0XG6 moreComponentManager) {
        ProfileSideBarViewModel profileSideBarViewModel;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        Intrinsics.checkNotNullParameter(moreComponentManager, "moreComponentManager");
        this.a = fragment;
        this.b = componentManager;
        this.c = moreComponentManager;
        this.d = new ArrayList();
        this.e = "page_setting";
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 716));
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            profileSideBarViewModel = (ProfileSideBarViewModel) ViewModelProviders.of(activity).get(ProfileSideBarViewModel.class);
        } else {
            profileSideBarViewModel = null;
        }
        this.g = profileSideBarViewModel;
    }
}
