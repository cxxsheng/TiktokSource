package com.bytedance.android.horizon;

import O.O;
import X.C0B9O;
import X.C0BRW;
import X.C1657430t7i;
import X.C1660260tCH;
import X.C1660340tCP;
import X.C1660630tCs;
import X.C1660720tD1;
import X.C1660750tD4;
import X.C1660980tDR;
import X.C1662030tF8;
import X.C1665630tKw;
import X.InterfaceC1306230jzG;
import X.InterfaceC1660280tCJ;
import X.InterfaceC1660290tCK;
import X.InterfaceC1660310tCM;
import X.InterfaceC1660400tCV;
import X.InterfaceC1660680tCx;
import X.InterfaceC1660690tCy;
import X.InterfaceC1660700tCz;
import X.InterfaceC1660710tD0;
import X.InterfaceC1660870tDG;
import X.InterfaceC1660950tDO;
import X.InterfaceC1661020tDV;
import X.InterfaceC1661070tDa;
import X.InterfaceC1661310tDy;
import X.InterfaceC1661380tE5;
import X.InterfaceC1662260tFV;
import X.InterfaceC20076613aD;
import X.InterfaceC20181013r3;
import X.ViewOnAttachStateChangeListenerC1660640tCt;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.adapter.HorizonBreakUpPagerAdapter;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.api.IHorizonLoopState;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonConfig;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.player.HorizonPlayerController;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import com.bytedance.android.horizon.presenter.VideoPlayerPresenter;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.android.horizon.progress.view.RectListProgressBar;
import com.bytedance.android.horizon.progress.view.StyleEdgeTransparentView;
import com.bytedance.android.horizon.ui.IHorizonPagerInterceptor;
import com.bytedance.android.horizon.ui.ScrollInterceptor;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.android.horizon.view.HorizonViewPager;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class HorizonView implements IHorizonView, IProgressCallback, InterfaceC1660950tDO, View.OnClickListener, View.OnLongClickListener, InterfaceC1660710tD0, C0B9O, InterfaceC1660280tCJ, InterfaceC1660310tCM {
    public final C1662030tF8 A;
    public final C1660340tCP B;
    public final ViewGroup C;
    public final HorizonParams D;
    public final Context a;
    public final HorizonPagerAdapter adapter;
    public final View b;
    public final C1657430t7i c;
    public final C1660720tD1 d;
    public boolean e;
    public boolean f;
    public final Lazy g;
    public final Lazy h;
    public HorizonItemViewModel horizonItemViewModel;
    public InterfaceC1660400tCV i;
    public final C1660980tDR j;
    public final C1660630tCs k;
    public final ViewOnAttachStateChangeListenerC1660640tCt l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList<ViewPager.OnPageChangeListener> f5534m;
    public final CopyOnWriteArrayList<View.OnAttachStateChangeListener> n;
    public final CopyOnWriteArrayList<IProgressCallback> o;
    public final CopyOnWriteArrayList<InterfaceC1660700tCz> p;
    public IHorizonPagerInterceptor pagerInterceptor;
    public final CopyOnWriteArrayList<InterfaceC1660700tCz> q;
    public IHorizonProgressEnable r;
    public View.OnLongClickListener s;
    public ScrollInterceptor scrollInterceptor;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1660680tCx f5535t;
    public InterfaceC1660710tD0 u;
    public C0B9O v;
    public final HorizonViewPager viewPager;
    public final AObserverS263S0100000_33 w;
    public final AObserverS263S0100000_33 x;
    public final Function0<Unit> y;
    public final Function0<Unit> z;

    public final IHorizonLoopState getLoopState() {
        return this;
    }

    @Override // X.InterfaceC1660950tDO
    public final HorizonView getProgressCallback() {
        return this;
    }

    @Override // X.InterfaceC1660310tCM
    public final String getTag() {
        return "HorizonView";
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
    }

    @Override // X.InterfaceC1660950tDO
    public final C1662030tF8 LJ() {
        return this.A;
    }

    @Override // X.InterfaceC1660950tDO
    public final InterfaceC1660400tCV LJIIIIZZ() {
        return this.i;
    }

    public C1660630tCs LJIILIIL() {
        return this.k;
    }

    public final HorizonViewPager LJIILL() {
        return this.viewPager;
    }

    @Override // X.InterfaceC1660280tCJ, X.InterfaceC1657510t7q
    public final C1657430t7i LJJII() {
        return this.c;
    }

    @Override // com.bytedance.android.horizon.base.IHorizonContext
    public final HandyViewPager getHandyViewPager() {
        return this.viewPager;
    }

    @Override // X.InterfaceC1660950tDO
    public final HorizonItemViewModel getHorizonItemViewModel() {
        return this.horizonItemViewModel;
    }

    @Override // X.InterfaceC1660950tDO
    public final IHorizonProgressEnable getHorizonProgressEnable() {
        return this.r;
    }

    @Override // X.InterfaceC1660950tDO
    public final Function0<Unit> getLoopListener() {
        return this.y;
    }

    @Override // X.InterfaceC1660950tDO
    public final Function0<Unit> getRealLoopListener() {
        return this.z;
    }

    @Override // X.InterfaceC1660950tDO
    public final C1660630tCs LJFF() {
        return LJIILIIL();
    }

    public HorizonConfig LJIIL() {
        return this.D.LIZIZ();
    }

    public C1657430t7i LJIIZILJ() {
        return C1660260tCH.LIZIZ("Horizon", null, null);
    }

    @Override // X.InterfaceC1657510t7q
    public final InterfaceC1661380tE5 LJJII() {
        return this.c;
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final int getCurrentItem() {
        return this.horizonItemViewModel.c;
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final int getCurrentPosition() {
        return this.horizonItemViewModel.getCurrentPosition();
    }

    public final int getCurrentVideoInitialTimeMs() {
        return this.A.s;
    }

    public final HorizonPagerAdapter.Holder getLastSelectedViewHolder() {
        return this.adapter.f;
    }

    public final InterfaceC1306230jzG getPlayStateInfo() {
        return this.i.getPlayStateInfo();
    }

    public final int getVideoPlayState() {
        return this.A.q;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void initialLoop() {
        LJIILJJIL().initialLoop();
    }

    public final boolean isStoppedByDrag() {
        return this.horizonItemViewModel.dl1();
    }

    public final void onDestroy() {
        LJIILIIL().onDestroy();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void onDragByUser() {
        LJIILJJIL().onDragByUser();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void pauseLoop() {
        LJIILJJIL().pauseLoop();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void restartLoop() {
        LJIILJJIL().restartLoop();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void resumeLoop() {
        LJIILJJIL().resumeLoop();
    }

    public final void startMusic() {
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null) {
            c1660980tDR.startMusic();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void startSingleLoop() {
        LJIILJJIL().startSingleLoop();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void stopLoop() {
        LJIILJJIL().stopLoop();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final boolean enableAutoPlay() {
        return LJIILJJIL().enableAutoPlay();
    }

    @Override // com.bytedance.android.horizon.base.IHorizonContext
    public final int getClipCount() {
        return this.D.LIZJ().size();
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final InterfaceC1661310tDy getHorizonListPlayer() {
        InterfaceC1660290tCK interfaceC1660290tCKLJIILJJIL = LJIILJJIL();
        if (!(interfaceC1660290tCKLJIILJJIL instanceof HorizonPlayerController)) {
            interfaceC1660290tCKLJIILJJIL = null;
        }
        return (HorizonPlayerController) interfaceC1660290tCKLJIILJJIL;
    }

    public final InterfaceC1662260tFV getMusicPlayer() {
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null) {
            return c1660980tDR.getMusicPlayer();
        }
        return null;
    }

    public final View getProgressBar() {
        Function0<? extends View> function0 = this.horizonItemViewModel.o;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public final String getUniqueKey() {
        return String.valueOf(hashCode());
    }

    public final void pauseMusic() {
        InterfaceC1662260tFV musicPlayer;
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null && (musicPlayer = c1660980tDR.getMusicPlayer()) != null) {
            musicPlayer.pause();
        }
    }

    public final void stopMusic() {
        InterfaceC1662260tFV musicPlayer;
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null && (musicPlayer = c1660980tDR.getMusicPlayer()) != null) {
            musicPlayer.stop();
        }
    }

    public final InterfaceC1660290tCK LJIILJJIL() {
        if (this.D.LIZIZ().LIZ) {
            return (InterfaceC1660290tCK) this.g.getValue();
        }
        return (InterfaceC1660290tCK) this.h.getValue();
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public HorizonStruct getCurrentStruct() {
        HorizonPagerAdapter.Holder holderLJJ = this.adapter.LJJ();
        if (holderLJJ == null && (holderLJJ = this.adapter.h) == null) {
            return null;
        }
        return holderLJJ.g;
    }

    public final long getCurrentVideoPosition() {
        Long lInvoke;
        Function0<Long> function0 = this.A.p;
        if (function0 != null && (lInvoke = function0.invoke()) != null) {
            return lInvoke.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.horizon.api.IHorizonLoopState
    public final boolean isLooping() {
        Function0<Boolean> function0 = this.horizonItemViewModel.l;
        if (function0 != null && function0.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.api.IHorizonLoopState
    public final boolean isPaused() {
        Function0<Boolean> function0 = this.horizonItemViewModel.k;
        if (function0 != null && function0.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.api.IHorizonLoopState
    public final boolean isSingleLooping() {
        Function0<Boolean> function0 = this.horizonItemViewModel.f5554m;
        if (function0 != null && function0.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void resumeMusic() {
        InterfaceC1662260tFV musicPlayer;
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null && c1660980tDR.j != null && (musicPlayer = c1660980tDR.getMusicPlayer()) != null) {
            musicPlayer.resume();
        }
    }

    public final void LJIJJLI() {
        ((CommonHorizonView) this).I.unbind();
        this.f5534m.clear();
        this.n.clear();
        this.adapter.LJJI();
        this.viewPager.setIsOptOnPageChange(false);
        this.horizonItemViewModel.fl1(false);
        this.horizonItemViewModel.el1(0);
        this.horizonItemViewModel.c = 0;
    }

    public void LJIILLIIL() {
        final HorizonConfig horizonConfigLIZIZ = this.D.LIZIZ();
        int i = horizonConfigLIZIZ.LJIL;
        if (i != -1) {
            this.viewPager.setImportantForAccessibility(i);
        }
        HorizonViewPager horizonViewPager = this.viewPager;
        horizonViewPager.setAdapter(this.adapter);
        ((ArrayList) horizonViewPager.x1).add(this.adapter);
        ((ArrayList) horizonViewPager.x1).add(this.B);
        horizonViewPager.addOnAttachStateChangeListener(this.l);
        horizonViewPager.setDisableTouch(horizonConfigLIZIZ.LJJII);
        C1660720tD1 c1660720tD1 = this.d;
        c1660720tD1.getClass();
        horizonViewPager.setScroller(c1660720tD1);
        final CommonHorizonView commonHorizonView = (CommonHorizonView) this;
        horizonViewPager.setSwipeOutListener(new InterfaceC1660680tCx() { // from class: X.0tCu
            @Override // X.InterfaceC1660680tCx
            public final void LIZ() {
                InterfaceC1660680tCx interfaceC1660680tCx = commonHorizonView.f5535t;
                if (interfaceC1660680tCx != null) {
                    interfaceC1660680tCx.LIZ();
                }
            }

            @Override // X.InterfaceC1660680tCx
            public final void LIZJ() {
                InterfaceC1660680tCx interfaceC1660680tCx = commonHorizonView.f5535t;
                if (interfaceC1660680tCx != null) {
                    interfaceC1660680tCx.LIZJ();
                }
            }

            @Override // X.InterfaceC1660680tCx
            public final boolean LIZIZ() {
                InterfaceC1660680tCx interfaceC1660680tCx = commonHorizonView.f5535t;
                if ((interfaceC1660680tCx == null || interfaceC1660680tCx.LIZIZ()) && commonHorizonView.horizonItemViewModel.getCurrentPosition() == 0) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1660680tCx
            public final boolean LIZLLL() {
                InterfaceC1660680tCx interfaceC1660680tCx = commonHorizonView.f5535t;
                if ((interfaceC1660680tCx == null || interfaceC1660680tCx.LIZLLL()) && commonHorizonView.horizonItemViewModel.getCurrentPosition() == commonHorizonView.getClipCount() - 1) {
                    return true;
                }
                return false;
            }
        });
        horizonViewPager.setScrollListener(new InterfaceC1661070tDa() { // from class: X.0tCw
            @Override // X.InterfaceC1661070tDa
            public final void LIZ() {
                if (!horizonConfigLIZIZ.LJJIIZ) {
                    commonHorizonView.onDragByUser();
                }
            }
        });
        horizonViewPager.setHorizonPagerInterceptor(new IHorizonPagerInterceptor() { // from class: X.0tCv
            @Override // com.bytedance.android.horizon.ui.IHorizonPagerInterceptor
            public final boolean interceptInFirstPage() {
                IHorizonPagerInterceptor iHorizonPagerInterceptor = commonHorizonView.pagerInterceptor;
                if ((iHorizonPagerInterceptor == null || iHorizonPagerInterceptor.interceptInFirstPage()) && commonHorizonView.horizonItemViewModel.getCurrentPosition() == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.IHorizonPagerInterceptor
            public final boolean interceptInLastPage() {
                IHorizonPagerInterceptor iHorizonPagerInterceptor = commonHorizonView.pagerInterceptor;
                if ((iHorizonPagerInterceptor == null || iHorizonPagerInterceptor.interceptInLastPage()) && commonHorizonView.horizonItemViewModel.getCurrentPosition() == commonHorizonView.getClipCount() - 1) {
                    return true;
                }
                return false;
            }
        });
        horizonViewPager.setScrollInterceptorOfKotlin(new ScrollInterceptor() { // from class: X.0tDQ
            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean forbidScrollHorizontally() {
                ScrollInterceptor scrollInterceptor = commonHorizonView.scrollInterceptor;
                if (scrollInterceptor != null) {
                    return scrollInterceptor.forbidScrollHorizontally();
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptLastSlideLeft() {
                ScrollInterceptor scrollInterceptor = commonHorizonView.scrollInterceptor;
                if (scrollInterceptor != null) {
                    return scrollInterceptor.interceptLastSlideLeft();
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideLeft() {
                ScrollInterceptor scrollInterceptor = commonHorizonView.scrollInterceptor;
                if (scrollInterceptor != null) {
                    return scrollInterceptor.interceptSlideLeft();
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideRight() {
                ScrollInterceptor scrollInterceptor = commonHorizonView.scrollInterceptor;
                if (scrollInterceptor != null) {
                    return scrollInterceptor.interceptSlideRight();
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptLastSlideLeft() {
                ScrollInterceptor scrollInterceptor = commonHorizonView.scrollInterceptor;
                if (scrollInterceptor != null) {
                    scrollInterceptor.onInterceptLastSlideLeft();
                }
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideLeft() {
                ScrollInterceptor scrollInterceptor = commonHorizonView.scrollInterceptor;
                if (scrollInterceptor != null) {
                    scrollInterceptor.onInterceptSlideLeft();
                }
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideRight() {
                ScrollInterceptor scrollInterceptor = commonHorizonView.scrollInterceptor;
                if (scrollInterceptor != null) {
                    scrollInterceptor.onInterceptSlideRight();
                }
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean notInterceptFromActionDown() {
                boolean zNotInterceptFromActionDown;
                HorizonView horizonView = commonHorizonView;
                ScrollInterceptor scrollInterceptor = horizonView.scrollInterceptor;
                if (scrollInterceptor != null) {
                    zNotInterceptFromActionDown = scrollInterceptor.notInterceptFromActionDown();
                } else {
                    zNotInterceptFromActionDown = horizonView.D.LIZIZ().LJIIJ;
                }
                if (zNotInterceptFromActionDown) {
                    if (commonHorizonView.horizonItemViewModel.getCurrentPosition() == 0 || commonHorizonView.horizonItemViewModel.getCurrentPosition() == commonHorizonView.getClipCount() - 1) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        LJIIJ();
    }

    @Override // com.bytedance.android.horizon.base.IHorizonContext
    public final HorizonPagerAdapter.Holder getCurrentViewHolder() {
        HorizonPagerAdapter.Holder holderLJJ = this.adapter.LJJ();
        if (holderLJJ == null) {
            HorizonPagerAdapter.Holder holder = this.adapter.h;
            if (holder == null) {
                View currentView = this.viewPager.getCurrentView();
                if (currentView != null) {
                    return getChildViewHolder(currentView);
                }
                int childCount = this.viewPager.getChildCount();
                if (childCount > 0) {
                    int i = 0;
                    do {
                        View child = this.viewPager.getChildAt(i);
                        Intrinsics.checkNotNullExpressionValue(child, "child");
                        if (child.getLeft() == 0) {
                            return getChildViewHolder(child);
                        }
                        i++;
                    } while (i < childCount);
                }
                return null;
            }
            return holder;
        }
        return holderLJJ;
    }

    public final void LJIIJ() {
        Integer numValueOf;
        HorizonConfig horizonConfigLIZIZ = this.D.LIZIZ();
        Integer num = horizonConfigLIZIZ.LIZJ;
        if (num != null) {
            this.b.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), num.intValue()));
        }
        if (LJIIL().LIZ) {
            LJIILIIL().LIZ((IHorizonViewPresenter) this.g.getValue());
            C1660630tCs c1660630tCsLJIILIIL = LJIILIIL();
            if (this.f && c1660630tCsLJIILIIL != null) {
                c1660630tCsLJIILIIL.LIZIZ((IHorizonViewPresenter) this.h.getValue());
            }
        } else {
            LJIILIIL().LIZ((IHorizonViewPresenter) this.h.getValue());
            C1660630tCs c1660630tCsLJIILIIL2 = LJIILIIL();
            if (this.e && c1660630tCsLJIILIIL2 != null) {
                c1660630tCsLJIILIIL2.LIZIZ((IHorizonViewPresenter) this.g.getValue());
            }
        }
        if (!horizonConfigLIZIZ.LIZ && horizonConfigLIZIZ.LIZLLL && (this.i instanceof C1660750tD4)) {
            VideoPlayerPresenter videoPlayerPresenter = new VideoPlayerPresenter(this.D);
            InterfaceC1660400tCV interfaceC1660400tCV = this.i;
            if (interfaceC1660400tCV != null) {
                List<InterfaceC20181013r3> list = ((C1660750tD4) interfaceC1660400tCV).a;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        videoPlayerPresenter.addIPlayListener((InterfaceC20181013r3) it.next());
                    }
                }
                LJIILIIL().LIZIZ(this.i);
                this.i = videoPlayerPresenter;
                LJIILIIL().LIZ(this.i);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.horizon.presenter.empty.EmptyPlayerPresenter");
            }
        }
        this.viewPager.setDisableScrollOfKotlin(!horizonConfigLIZIZ.LJIIIIZZ);
        this.viewPager.setDisableOutScroll(!horizonConfigLIZIZ.LJIIIZ);
        this.viewPager.setDisableTouch(horizonConfigLIZIZ.LJJII);
        this.viewPager.setSlideParams(this.D.LIZIZ().LJJIJLIJ);
        this.viewPager.setScrollerGap(Long.valueOf(horizonConfigLIZIZ.LJJIIZI));
        C1660720tD1 c1660720tD1 = this.d;
        c1660720tD1.LIZ = (int) horizonConfigLIZIZ.LJIILIIL;
        Float f = this.D.LIZIZ().LJJIJLIJ.LIZ;
        if (f != null && (numValueOf = Integer.valueOf((int) f.floatValue())) != null && numValueOf.intValue() > 0) {
            c1660720tD1.LIZIZ = numValueOf.intValue();
        }
        LJIILIIL().onConfigChanged();
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final void setIHorizonProgressEnable(IHorizonProgressEnable iHorizonProgressEnable) {
        this.r = iHorizonProgressEnable;
    }

    public final void setLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.s = onLongClickListener;
    }

    public final void setOnSwipeListener(InterfaceC1660680tCx interfaceC1660680tCx) {
        this.f5535t = interfaceC1660680tCx;
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final void setScrollInterceptor(ScrollInterceptor scrollInterceptor) {
        this.scrollInterceptor = scrollInterceptor;
    }

    public final void setTouchInterceptor(InterfaceC1660710tD0 interfaceC1660710tD0) {
        this.u = interfaceC1660710tD0;
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final void setViewPagerInterceptor(IHorizonPagerInterceptor iHorizonPagerInterceptor) {
        this.pagerInterceptor = iHorizonPagerInterceptor;
    }

    public final void addHorizonLoopListener(InterfaceC1660700tCz interfaceC1660700tCz) {
        this.p.add(interfaceC1660700tCz);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        LJIILJJIL().addIPlayListener(interfaceC20181013r3);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        LJIILJJIL().removeIPlayListener(interfaceC20181013r3);
    }

    public final void removeOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        if (onAttachStateChangeListener != null) {
            this.n.remove(onAttachStateChangeListener);
        }
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener != null) {
            this.f5534m.remove(onPageChangeListener);
        }
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final void removeProgressCallback(IProgressCallback iProgressCallback) {
        if (iProgressCallback != null) {
            this.o.remove(iProgressCallback);
        }
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.D.LJIIJJI = onClickListener;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setEnableAutoPlay(boolean z) {
        LJIILJJIL().setEnableAutoPlay(z);
    }

    public final void setOnLongPressInterceptor(C0B9O interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.v = interceptor;
    }

    public final void setPagerTouchInterceptor(InterfaceC1660710tD0 interfaceC1660710tD0) {
        this.viewPager.P3 = interfaceC1660710tD0;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setSingleLoop(boolean z) {
        LJIILJJIL().setSingleLoop(z);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void startLoop(boolean z) {
        LJIILJJIL().startLoop(z);
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final void addOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        if (onAttachStateChangeListener != null && !this.n.contains(onAttachStateChangeListener)) {
            this.n.add(onAttachStateChangeListener);
        }
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener != null && !this.f5534m.contains(onPageChangeListener)) {
            this.f5534m.add(onPageChangeListener);
        }
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final void addProgressCallback(IProgressCallback iProgressCallback) {
        if (!this.o.contains(iProgressCallback)) {
            this.o.add(iProgressCallback);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.s;
        if (onLongClickListener != null) {
            return onLongClickListener.onLongClick(view);
        }
        return false;
    }

    @Override // X.C0B9O
    public final boolean onLongPressIntercept(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0B9O c0b9o = this.v;
        if (c0b9o != null) {
            return c0b9o.onLongPressIntercept(view);
        }
        return false;
    }

    @Override // X.InterfaceC1660710tD0
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC1660710tD0 interfaceC1660710tD0 = this.u;
        if (interfaceC1660710tD0 != null) {
            return interfaceC1660710tD0.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void removeMusicPlayListener(IPlayListener iPlayListener) {
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null && iPlayListener != null) {
            ((ArrayList) c1660980tDR.k).remove(iPlayListener);
        }
    }

    public final void setVideoMute(boolean z) {
        this.i.setVideoMute(z);
        InterfaceC1661310tDy horizonListPlayer = getHorizonListPlayer();
        if (horizonListPlayer != null) {
            horizonListPlayer.setMute(z);
        }
    }

    public final void addMusicPlayListener(IPlayListener iPlayListener) {
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null && iPlayListener != null && !((ArrayList) c1660980tDR.k).contains(iPlayListener)) {
            ((ArrayList) c1660980tDR.k).add(iPlayListener);
        }
    }

    @Override // com.bytedance.android.horizon.base.IHorizonContext
    public final HorizonPagerAdapter.Holder getChildViewHolder(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        Object tag = child.getTag(LJIIL().LJJIJ.LIZLLL);
        if (!(tag instanceof HorizonPagerAdapter.Holder)) {
            tag = null;
        }
        return (HorizonPagerAdapter.Holder) tag;
    }

    @Override // com.bytedance.android.horizon.progress.IProgressCallback
    public final void onPlayCompleted(int i) {
        Iterator<IProgressCallback> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted(i);
        }
    }

    public final void seekMusic(float f) {
        InterfaceC1662260tFV musicPlayer;
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null && c1660980tDR.j != null && (musicPlayer = c1660980tDR.getMusicPlayer()) != null) {
            musicPlayer.seek(f);
        }
    }

    public final void setMusic(InterfaceC20076613aD interfaceC20076613aD) {
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null) {
            c1660980tDR.LJJIJIIJI(interfaceC20076613aD);
            InterfaceC1662260tFV musicPlayer = c1660980tDR.getMusicPlayer();
            if (musicPlayer != null) {
                musicPlayer.stop();
            }
            c1660980tDR.startMusic();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void updateSpeed(float f) {
        InterfaceC1662260tFV musicPlayer;
        LJIILJJIL().updateSpeed(f);
        C1660980tDR c1660980tDR = this.j;
        if (c1660980tDR != null && (musicPlayer = c1660980tDR.getMusicPlayer()) != null) {
            musicPlayer.setSpeed(f);
        }
    }

    public final <VM extends ViewModel> VM getHorizonVM(Class<VM> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getName());
        sb.append(getUniqueKey());
        VM vm = (VM) new ViewModelProvider(this.D.LIZLLL()).get(StringBuilderCache.release(sb), cls);
        Intrinsics.checkNotNullExpressionValue(vm, "ViewModelProvider(innerP…outerOwner).get(key, cls)");
        return vm;
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public final void handleProgressSwitch(boolean z) {
        this.horizonItemViewModel.n.LJI(Boolean.TRUE);
        if (z) {
            setCurrentPosition(this.horizonItemViewModel.c + 1, true, 0L);
        } else {
            int i = this.horizonItemViewModel.c;
            if (i >= 1) {
                setCurrentPosition(i - 1, true, 0L);
            }
        }
        onDragByUser();
    }

    public void LJIJ(int i) {
        LJIILIIL().onPageScrollStateChanged(i);
        Iterator<ViewPager.OnPageChangeListener> it = this.f5534m.iterator();
        while (it.hasNext()) {
            it.next().onPageScrollStateChanged(i);
        }
        if (i != 0) {
            if (i == 1) {
                C1660720tD1 c1660720tD1 = this.d;
                c1660720tD1.LIZJ = false;
                c1660720tD1.LIZLLL.LIZLLL = false;
                if (LJIIL().LJJIIZ) {
                    onDragByUser();
                    return;
                }
                return;
            }
            return;
        }
        C1660720tD1 c1660720tD12 = this.d;
        c1660720tD12.LIZJ = false;
        C1665630tKw c1665630tKw = c1660720tD12.LIZLLL;
        c1665630tKw.LIZLLL = false;
        c1665630tKw.LIZ = 0;
    }

    public final void LJIJJ(int i) {
        int clipCount;
        boolean z;
        HorizonItemViewModel horizonItemViewModel = this.horizonItemViewModel;
        if (getClipCount() > 0) {
            clipCount = i % getClipCount();
        } else {
            clipCount = i;
        }
        horizonItemViewModel.el1(clipCount);
        HorizonItemViewModel horizonItemViewModel2 = this.horizonItemViewModel;
        horizonItemViewModel2.c = i;
        horizonItemViewModel2.a.LJI(Integer.valueOf(i));
        HorizonViewPager horizonViewPager = this.viewPager;
        boolean z2 = true;
        if (this.horizonItemViewModel.getCurrentPosition() == getClipCount() - 1) {
            z = true;
        } else {
            z = false;
        }
        horizonViewPager.V2 = z;
        HorizonViewPager horizonViewPager2 = this.viewPager;
        if (this.horizonItemViewModel.getCurrentPosition() != 0) {
            z2 = false;
        }
        horizonViewPager2.o3 = z2;
        LJIILIIL().onPageSelected(this.horizonItemViewModel.getCurrentPosition());
        Iterator<ViewPager.OnPageChangeListener> it = this.f5534m.iterator();
        while (it.hasNext()) {
            it.next().onPageSelected(this.horizonItemViewModel.getCurrentPosition());
        }
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public void setIsSelected(boolean z) {
        Object obj;
        InterfaceC1660870tDG interfaceC1660870tDG;
        Object obj2;
        InterfaceC1660870tDG interfaceC1660870tDG2;
        this.horizonItemViewModel.e.LJI(Boolean.valueOf(z));
        LJIILIIL().onSelected(z);
        HorizonPagerAdapter.Holder currentViewHolder = getCurrentViewHolder();
        if ((currentViewHolder == null || currentViewHolder.f != getCurrentPosition()) && z) {
            HorizonViewPager horizonViewPager = this.viewPager;
            if (horizonViewPager.y1) {
                this.adapter.onPageSelected(horizonViewPager.getCurrentItem());
                return;
            }
        }
        InterfaceC1660870tDG interfaceC1660870tDG3 = null;
        if (z) {
            if (!(currentViewHolder instanceof InterfaceC1660690tCy)) {
                obj2 = null;
            } else {
                obj2 = currentViewHolder;
            }
            InterfaceC1660690tCy interfaceC1660690tCy = (InterfaceC1660690tCy) obj2;
            if (interfaceC1660690tCy != null) {
                interfaceC1660690tCy.onViewHolderSelected(this.viewPager.getCurrentItem());
            }
            if (currentViewHolder != null) {
                interfaceC1660870tDG2 = currentViewHolder.h;
            } else {
                interfaceC1660870tDG2 = null;
            }
            if (interfaceC1660870tDG2 instanceof InterfaceC1660690tCy) {
                interfaceC1660870tDG3 = interfaceC1660870tDG2;
            }
            InterfaceC1660690tCy interfaceC1660690tCy2 = (InterfaceC1660690tCy) interfaceC1660870tDG3;
            if (interfaceC1660690tCy2 != null) {
                interfaceC1660690tCy2.onViewHolderSelected(this.viewPager.getCurrentItem());
                return;
            }
            return;
        }
        if (!(currentViewHolder instanceof InterfaceC1660690tCy)) {
            obj = null;
        } else {
            obj = currentViewHolder;
        }
        InterfaceC1660690tCy interfaceC1660690tCy3 = (InterfaceC1660690tCy) obj;
        if (interfaceC1660690tCy3 != null) {
            interfaceC1660690tCy3.onViewHolderUnSelected();
        }
        if (currentViewHolder != null) {
            interfaceC1660870tDG = currentViewHolder.h;
        } else {
            interfaceC1660870tDG = null;
        }
        if (interfaceC1660870tDG instanceof InterfaceC1660690tCy) {
            interfaceC1660870tDG3 = interfaceC1660870tDG;
        }
        InterfaceC1660690tCy interfaceC1660690tCy4 = (InterfaceC1660690tCy) interfaceC1660870tDG3;
        if (interfaceC1660690tCy4 == null) {
            return;
        }
        interfaceC1660690tCy4.onViewHolderUnSelected();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.bytedance.android.horizon.base.model.HorizonModel r8) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.HorizonView.LJIIJJI(com.bytedance.android.horizon.base.model.HorizonModel):void");
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void seek(float f, boolean z) {
        LJIILJJIL().seek(f, z);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void reset(int i, long j) {
        this.d.LIZLLL.LIZ = 0;
        LJIILJJIL().reset(i, j);
        LJIILIIL().reset();
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0tCt] */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.0tCP] */
    public HorizonView(ViewGroup container, HorizonParams innerParams) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        InterfaceC1660400tCV c1660750tD4;
        C1660980tDR c1660980tDR;
        Object objCreateFailure;
        Object objCreateFailure2;
        HorizonPagerAdapter horizonPagerAdapter;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(innerParams, "innerParams");
        this.C = container;
        this.D = innerParams;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "container.context");
        this.a = context;
        if (innerParams.LIZIZ().LJI) {
            Resources resources = context.getResources();
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.root_view);
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.android.horizon.HorizonView.inflateView()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            container.addView(frameLayout);
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(R.id.rtw);
            SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.bytedance.android.horizon.HorizonView.inflateView()");
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.__res_0x7f07062d);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelOffset, dimensionPixelOffset);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            frameLayout2.setAlpha(0.0f);
            frameLayout.addView(frameLayout2);
            View horizonViewPager = new HorizonViewPager(context, null);
            horizonViewPager.setId(R.id.wjc);
            SceneContextHookUtil.setViewInvokePoint(horizonViewPager, "com.bytedance.android.horizon.HorizonView.inflateView()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(horizonViewPager, new FrameLayout.LayoutParams(-1, -1));
            horizonViewPager.setImportantForAccessibility(2);
            horizonViewPager.setOverScrollMode(2);
            frameLayout.addView(horizonViewPager);
            View view = new View(context);
            view.setId(R.id.u2n);
            SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.horizon.HorizonView.inflateView()");
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, resources.getDimensionPixelOffset(R.dimen.__res_0x7f07062d));
            layoutParams2.gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            view.setBackgroundResource(R.drawable.__res_0x7f080cb1);
            view.setVisibility(8);
            frameLayout.addView(view);
            StyleEdgeTransparentView styleEdgeTransparentView = new StyleEdgeTransparentView(context, null);
            styleEdgeTransparentView.setId(R.id.u2l);
            SceneContextHookUtil.setViewInvokePoint(styleEdgeTransparentView, "com.bytedance.android.horizon.HorizonView.inflateView()");
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams3.gravity = 80;
            int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.__res_0x7f07062b);
            layoutParams3.leftMargin = dimensionPixelOffset2;
            layoutParams3.rightMargin = dimensionPixelOffset2;
            layoutParams3.setMarginStart(dimensionPixelOffset2);
            layoutParams3.setMarginEnd(dimensionPixelOffset2);
            layoutParams3.bottomMargin = resources.getDimensionPixelOffset(R.dimen.__res_0x7f07062a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleEdgeTransparentView, layoutParams3);
            frameLayout.addView(styleEdgeTransparentView);
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setId(R.id.fin);
            SceneContextHookUtil.setViewInvokePoint(frameLayout3, "com.bytedance.android.horizon.HorizonView.inflateView()");
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams4.gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams4);
            frameLayout3.setVisibility(8);
            styleEdgeTransparentView.addView(frameLayout3);
            RectListProgressBar rectListProgressBar = new RectListProgressBar(context, null, 6);
            rectListProgressBar.setId(R.id.kqc);
            SceneContextHookUtil.setViewInvokePoint(rectListProgressBar, "com.bytedance.android.horizon.HorizonView.inflateView()");
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, resources.getDimensionPixelOffset(R.dimen.__res_0x7f07062c));
            layoutParams5.gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rectListProgressBar, layoutParams5);
            rectListProgressBar.setOrientation(0);
            rectListProgressBar.setVisibility(8);
            styleEdgeTransparentView.addView(rectListProgressBar);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = container;
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d15c9, container, true);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "LayoutInflater.from(cont…ayoutId, container, true)");
        }
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1657430t7i c1657430t7iLJIIZILJ = LJIIZILJ();
        this.c = c1657430t7iLJIIZILJ;
        innerParams.LJ = container;
        innerParams.LJIIIZ = this;
        innerParams.LJIIJ = this;
        innerParams.LJIIJJI = this;
        innerParams.LJIIL = this;
        innerParams.LJIILIIL = this;
        innerParams.LJIILJJIL = this;
        innerParams.LIZLLL = context;
        innerParams.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        innerParams.LJIILL = c1657430t7iLJIIZILJ;
        this.d = new C1660720tD1(context);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 6));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 7));
        if (innerParams.LIZIZ().LIZLLL) {
            c1660750tD4 = new VideoPlayerPresenter(innerParams);
        } else {
            c1660750tD4 = new C1660750tD4();
        }
        this.i = c1660750tD4;
        if (innerParams.LIZIZ().LJ) {
            c1660980tDR = new C1660980tDR(innerParams);
        } else {
            c1660980tDR = null;
        }
        this.j = c1660980tDR;
        C1660630tCs c1660630tCs = new C1660630tCs(innerParams);
        c1660630tCs.LIZ(this.i);
        if (c1660980tDR != null) {
            c1660630tCs.LIZ(c1660980tDR);
        }
        this.k = c1660630tCs;
        final CommonHorizonView commonHorizonView = (CommonHorizonView) this;
        this.l = new View.OnAttachStateChangeListener() { // from class: X.0tCt
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Iterator<View.OnAttachStateChangeListener> it = commonHorizonView.n.iterator();
                while (it.hasNext()) {
                    it.next().onViewAttachedToWindow(view2);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Iterator<View.OnAttachStateChangeListener> it = commonHorizonView.n.iterator();
                while (it.hasNext()) {
                    it.next().onViewDetachedFromWindow(view2);
                }
            }
        };
        this.f5534m = new CopyOnWriteArrayList<>();
        this.n = new CopyOnWriteArrayList<>();
        this.o = new CopyOnWriteArrayList<>();
        this.p = new CopyOnWriteArrayList<>();
        this.q = new CopyOnWriteArrayList<>();
        this.w = new AObserverS263S0100000_33(commonHorizonView, 3);
        this.x = new AObserverS263S0100000_33(commonHorizonView, 4);
        this.y = new ALambdaS864S0100000_33(this, 4);
        this.z = new ALambdaS864S0100000_33(this, 5);
        try {
            new StringBuilder();
            String name = HorizonItemViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = innerParams.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) HorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner2 = innerParams.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) HorizonItemViewModel.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.HorizonView", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        HorizonItemViewModel horizonItemViewModel = (HorizonItemViewModel) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.horizonItemViewModel = horizonItemViewModel == null ? new HorizonItemViewModel() : horizonItemViewModel;
        HorizonParams horizonParams = this.D;
        try {
            new StringBuilder();
            String name2 = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "viewModelClass.java.name");
            String strC2 = O.C(name2, getUniqueKey());
            C0BRW c0brw2 = new C0BRW();
            LifecycleOwner lifecycleOwner3 = horizonParams.LIZ;
            Fragment fragment2 = (Fragment) (lifecycleOwner3 instanceof Fragment ? lifecycleOwner3 : null);
            if (fragment2 == null || (objCreateFailure2 = ViewModelProviders.of(fragment2, c0brw2).get(strC2, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner4 = horizonParams.LIZ;
                FragmentActivity fragmentActivity2 = (FragmentActivity) (lifecycleOwner4 instanceof FragmentActivity ? lifecycleOwner4 : null);
                if (fragmentActivity2 != null) {
                    objCreateFailure2 = ViewModelProviders.of(fragmentActivity2, c0brw2).get(strC2, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure2 = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.hor.HorizonView", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        C1662030tF8 c1662030tF8 = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure2) ? null : objCreateFailure2));
        this.A = c1662030tF8 == null ? new C1662030tF8() : c1662030tF8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.wjc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.id.root_view_pager)");
        HorizonViewPager horizonViewPager2 = (HorizonViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.viewPager = horizonViewPager2;
        if (this.D.LIZIZ().LJJIIJ) {
            horizonPagerAdapter = new HorizonBreakUpPagerAdapter(horizonViewPager2, this.D);
        } else {
            HorizonParams horizonParams2 = this.D;
            horizonParams2.LIZIZ();
            horizonPagerAdapter = new HorizonPagerAdapter(horizonViewPager2, horizonParams2, null, horizonParams2.LIZIZ().LJJIJ.LIZ);
        }
        this.adapter = horizonPagerAdapter;
        this.B = new InterfaceC1661020tDV() { // from class: X.0tCP
            @Override // X.InterfaceC1661020tDV
            public final /* synthetic */ void LJLILLLLZI(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                commonHorizonView.LJIJ(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                commonHorizonView.LJIJJ(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                commonHorizonView.LJIJI(i, f, i2);
            }
        };
    }

    @Override // com.bytedance.android.horizon.api.IHorizonView
    public void setCurrentPosition(final int i, final boolean z, long j) {
        C1660720tD1 c1660720tD1 = this.d;
        c1660720tD1.LIZJ = z;
        c1660720tD1.LIZLLL.LIZLLL = z;
        if (j > 0) {
            TimonTransmit.android_view_View_postDelayed(this.viewPager, new Runnable() { // from class: X.0t8K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILL().LJJIIJZLJL(i, z);
                }
            }, j);
        } else {
            this.viewPager.LJJIIJZLJL(i, z);
        }
    }

    public void LJIJI(int i, float f, int i2) {
        if (getClipCount() > 0) {
            i %= getClipCount();
        }
        LJIILIIL().onPageScrolled(i, f, i2);
        Iterator<ViewPager.OnPageChangeListener> it = this.f5534m.iterator();
        while (it.hasNext()) {
            it.next().onPageScrolled(i, f, i2);
        }
    }

    @Override // com.bytedance.android.horizon.progress.IProgressCallback
    public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
        Iterator<IProgressCallback> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().onProgressChanged(i, f, f2, j, z, j2);
        }
    }
}
